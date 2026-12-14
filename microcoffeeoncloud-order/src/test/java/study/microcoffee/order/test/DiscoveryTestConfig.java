package study.microcoffee.order.test;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Test configuration class for stubbed Discovery functionality.
 */
@TestConfiguration
public class DiscoveryTestConfig {

    @Bean
    public RestClient.Builder discoveryRestClientBuilder() {
        return RestClient.builder();
    }

    @Bean
    public WebClient discoveryWebClient() {
        return WebClient.create();
    }
}
