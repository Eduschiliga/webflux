package br.com.eduardo.webflux.config;

import io.netty.channel.ChannelOption;
import io.netty.handler.timeout.ReadTimeoutHandler;
import org.springframework.boot.ssl.SslBundles;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

@Configuration
public class WebClientConfig {

    @Bean("webClientBuilderWithCert")
    public WebClient.Builder webClientBuilder(SslBundles sslBundles) {
//        var sslBundle = sslBundles.getBundle("client-auth");

        Duration timeoutConexao = Duration.ofSeconds(10);
        Duration timeoutLeitura = Duration.ofSeconds(15);

        HttpClient httpClient = HttpClient.create()
//                .secure(sslContextSpec -> sslContextSpec.sslContext(sslBundle.createSslContext()))
                .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, (int) timeoutConexao.toMillis())
                .doOnConnected(connection ->
                        connection.addHandlerLast(new ReadTimeoutHandler(timeoutLeitura.toMillis(), TimeUnit.MILLISECONDS))
                );

        return WebClient.builder()
                .clientConnector(new ReactorClientHttpConnector(httpClient));
    }

    @Primary
    @Bean("webClientBuilderWithoutCert")
    public WebClient.Builder webClientBuilderWithoutCert() {
        Duration timeoutConexao = Duration.ofSeconds(10);
        Duration timeoutLeitura = Duration.ofSeconds(15);

        HttpClient httpClient = HttpClient.create()
                .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, (int) timeoutConexao.toMillis())
                .doOnConnected(connection ->
                        connection.addHandlerLast(new ReadTimeoutHandler(timeoutLeitura.toMillis(), TimeUnit.MILLISECONDS))
                );

        return WebClient.builder()
                .clientConnector(new ReactorClientHttpConnector(httpClient));
    }
}