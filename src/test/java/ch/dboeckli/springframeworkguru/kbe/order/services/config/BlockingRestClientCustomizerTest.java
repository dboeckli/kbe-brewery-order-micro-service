package ch.dboeckli.springframeworkguru.kbe.order.services.config;

import org.junit.jupiter.api.Test;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import static org.assertj.core.api.Assertions.assertThat;

class BlockingRestClientCustomizerTest {

    private final BlockingRestClientCustomizer customizer = new BlockingRestClientCustomizer();

    @Test
    void clientHttpRequestFactory() {
        assertThat(customizer.clientHttpRequestFactory()).isInstanceOf(HttpComponentsClientHttpRequestFactory.class);
    }

    @Test
    void customize() {
        RestClient.Builder builder = RestClient.builder();

        customizer.customize(builder);

        assertThat(builder.build()).isNotNull();
    }

}
