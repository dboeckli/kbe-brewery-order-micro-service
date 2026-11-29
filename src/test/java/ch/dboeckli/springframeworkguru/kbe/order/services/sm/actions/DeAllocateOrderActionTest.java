package ch.dboeckli.springframeworkguru.kbe.order.services.sm.actions;

import ch.dboeckli.springframeworkguru.kbe.order.services.domain.BeerOrder;
import ch.dboeckli.springframeworkguru.kbe.order.services.domain.BeerOrderEventEnum;
import ch.dboeckli.springframeworkguru.kbe.order.services.domain.BeerOrderStatusEnum;
import ch.dboeckli.springframeworkguru.kbe.order.services.services.beerorder.BeerOrderManagerImpl;
import ch.dboeckli.springframeworkguru.kbe.order.services.web.mappers.BeerOrderMapper;
import ch.guru.springframework.kbe.lib.dto.BeerOrderDto;
import ch.guru.springframework.kbe.lib.events.DeAllocateOrderRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.statemachine.ExtendedState;
import org.springframework.statemachine.StateContext;
import org.springframework.statemachine.StateMachine;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
class DeAllocateOrderActionTest {

    @Mock
    JmsTemplate jmsTemplate;

    @Mock
    BeerOrderMapper beerOrderMapper;

    @InjectMocks
    DeAllocateOrderAction deAllocateOrderAction;

    @Test
    void executeSendsDeAllocateRequest() {
        UUID orderId = UUID.randomUUID();
        BeerOrder beerOrder = BeerOrder.builder().id(orderId).build();
        BeerOrderDto beerOrderDto = BeerOrderDto.builder().id(orderId).build();

        StateContext<BeerOrderStatusEnum, BeerOrderEventEnum> context = mock(StateContext.class);
        StateMachine<BeerOrderStatusEnum, BeerOrderEventEnum> stateMachine = mock(StateMachine.class);
        ExtendedState extendedState = mock(ExtendedState.class);

        given(context.getStateMachine()).willReturn(stateMachine);
        given(stateMachine.getExtendedState()).willReturn(extendedState);
        given(extendedState.get(BeerOrderManagerImpl.ORDER_OBJECT_HEADER, BeerOrder.class)).willReturn(beerOrder);
        given(beerOrderMapper.beerOrderToDto(beerOrder)).willReturn(beerOrderDto);

        deAllocateOrderAction.deAllocateOrderQueue = "deallocate-order";

        deAllocateOrderAction.execute(context);

        ArgumentCaptor<DeAllocateOrderRequest> captor = ArgumentCaptor.forClass(DeAllocateOrderRequest.class);
        then(jmsTemplate).should().convertAndSend(eq("deallocate-order"), captor.capture());
        assertThat(captor.getValue().getBeerOrder()).isEqualTo(beerOrderDto);
    }

}
