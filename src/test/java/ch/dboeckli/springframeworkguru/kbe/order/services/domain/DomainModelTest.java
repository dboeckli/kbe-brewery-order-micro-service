package ch.dboeckli.springframeworkguru.kbe.order.services.domain;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class DomainModelTest {

    @Test
    void beerOrderIsNewWhenIdIsNull() {
        assertThat(BeerOrder.builder().build().isNew()).isTrue();
        assertThat(BeerOrder.builder().id(UUID.randomUUID()).build().isNew()).isFalse();
    }

    @Test
    void beerOrderLineIsNewWhenIdIsNull() {
        assertThat(BeerOrderLine.builder().build().isNew()).isTrue();
        assertThat(BeerOrderLine.builder().id(UUID.randomUUID()).build().isNew()).isFalse();
    }

}
