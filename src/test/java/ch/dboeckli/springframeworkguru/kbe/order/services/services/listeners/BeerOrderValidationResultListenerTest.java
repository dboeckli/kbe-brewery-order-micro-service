package ch.dboeckli.springframeworkguru.kbe.order.services.services.listeners;

import ch.dboeckli.springframeworkguru.kbe.order.services.services.beerorder.BeerOrderManager;
import ch.guru.springframework.kbe.lib.events.BeerOrderValidationResult;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.verifyNoMoreInteractions;

@ExtendWith(MockitoExtension.class)
class BeerOrderValidationResultListenerTest {

    private static final UUID ORDER_ID = UUID.randomUUID();

    @Mock
    BeerOrderManager beerOrderManager;

    @InjectMocks
    BeerOrderValidationResultListener listener;

    @Test
    void validOrder() {
        listener.listen(result(true));

        then(beerOrderManager).should().beerOrderPassedValidation(ORDER_ID);
        verifyNoMoreInteractions(beerOrderManager);
    }

    @Test
    void invalidOrder() {
        listener.listen(result(false));

        then(beerOrderManager).should().beerOrderFailedValidation(ORDER_ID);
        verifyNoMoreInteractions(beerOrderManager);
    }

    private BeerOrderValidationResult result(boolean isValid) {
        return BeerOrderValidationResult.builder().beerOrderId(ORDER_ID).isValid(isValid).build();
    }

}
