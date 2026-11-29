package ch.dboeckli.springframeworkguru.kbe.order.services.web.controllers;

import ch.dboeckli.springframeworkguru.kbe.order.services.services.customer.CustomerService;
import ch.guru.springframework.kbe.lib.dto.CustomerPagedList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class CustomerControllerTest {

    private static final String CUSTOMERS_URI = "/api/v1/customers/";

    @Mock
    CustomerService customerService;

    @InjectMocks
    CustomerController customerController;

    MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(customerController).build();
    }

    @Test
    void listCustomersUsesDefaults() throws Exception {
        given(customerService.listCustomers(any(Pageable.class))).willReturn(new CustomerPagedList(List.of()));

        mockMvc.perform(get(CUSTOMERS_URI)).andExpect(status().isOk());

        ArgumentCaptor<Pageable> captor = ArgumentCaptor.forClass(Pageable.class);
        then(customerService).should().listCustomers(captor.capture());
        assertThat(captor.getValue().getPageNumber()).isZero();
        assertThat(captor.getValue().getPageSize()).isEqualTo(25);
    }

    @Test
    void listCustomersUsesProvidedPageable() throws Exception {
        given(customerService.listCustomers(any(Pageable.class))).willReturn(new CustomerPagedList(List.of()));

        mockMvc.perform(get(CUSTOMERS_URI).param("pageNumber", "2").param("pageSize", "5")).andExpect(status().isOk());

        ArgumentCaptor<Pageable> captor = ArgumentCaptor.forClass(Pageable.class);
        then(customerService).should().listCustomers(captor.capture());
        assertThat(captor.getValue()).isEqualTo(PageRequest.of(2, 5));
    }

    @Test
    void listCustomersFallsBackForNegativeValues() throws Exception {
        given(customerService.listCustomers(any(Pageable.class))).willReturn(new CustomerPagedList(List.of()));

        mockMvc.perform(get(CUSTOMERS_URI).param("pageNumber", "-1").param("pageSize", "0")).andExpect(status().isOk());

        ArgumentCaptor<Pageable> captor = ArgumentCaptor.forClass(Pageable.class);
        then(customerService).should().listCustomers(captor.capture());
        assertThat(captor.getValue()).isEqualTo(PageRequest.of(0, 25));
    }

}
