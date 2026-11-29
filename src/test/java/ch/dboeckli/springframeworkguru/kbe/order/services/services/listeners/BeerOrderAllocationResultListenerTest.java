package ch.dboeckli.springframeworkguru.kbe.order.services.services.listeners;

import ch.dboeckli.springframeworkguru.kbe.order.services.services.beerorder.BeerOrderManager;
import ch.guru.springframework.kbe.lib.dto.BeerOrderDto;
import ch.guru.springframework.kbe.lib.events.AllocateBeerOrderResult;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.verifyNoMoreInteractions;

@ExtendWith(MockitoExtension.class)
class BeerOrderAllocationResultListenerTest {

    @Mock
    BeerOrderManager beerOrderManager;

    @InjectMocks
    BeerOrderAllocationResultListener listener;

    private final BeerOrderDto beerOrderDto = BeerOrderDto.builder().build();

    @Test
    void allocationPassed() {
        listener.listen(result(false, false));

        then(beerOrderManager).should().beerOrderAllocationPassed(beerOrderDto);
        verifyNoMoreInteractions(beerOrderManager);
    }

    @Test
    void pendingInventory() {
        listener.listen(result(false, true));

        then(beerOrderManager).should().beerOrderAllocationPendingInventory(beerOrderDto);
        verifyNoMoreInteractions(beerOrderManager);
    }

    @Test
    void allocationFailed() {
        listener.listen(result(true, false));

        then(beerOrderManager).should().beerOrderAllocationFailed(beerOrderDto);
        verifyNoMoreInteractions(beerOrderManager);
    }

    private AllocateBeerOrderResult result(boolean allocationError, boolean pendingInventory) {
        return AllocateBeerOrderResult.builder()
            .beerOrderDto(beerOrderDto)
            .allocationError(allocationError)
            .pendingInventory(pendingInventory)
            .build();
    }

}
