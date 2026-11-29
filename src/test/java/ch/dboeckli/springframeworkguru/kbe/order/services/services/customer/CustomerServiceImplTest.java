package ch.dboeckli.springframeworkguru.kbe.order.services.services.customer;

import ch.dboeckli.springframeworkguru.kbe.order.services.domain.Customer;
import ch.dboeckli.springframeworkguru.kbe.order.services.repositories.CustomerRepository;
import ch.dboeckli.springframeworkguru.kbe.order.services.web.mappers.CustomerMapper;
import ch.guru.springframework.kbe.lib.dto.CustomerDto;
import ch.guru.springframework.kbe.lib.dto.CustomerPagedList;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class CustomerServiceImplTest {

    @Mock
    CustomerRepository customerRepository;

    @Mock
    CustomerMapper customerMapper;

    @InjectMocks
    CustomerServiceImpl customerService;

    @Test
    void listCustomers() {
        Customer customer = Customer.builder().id(UUID.randomUUID()).customerName("Test").build();
        CustomerDto dto = CustomerDto.builder().id(customer.getId()).customerName("Test").build();
        Page<Customer> page = new PageImpl<>(List.of(customer), PageRequest.of(0, 25), 1);

        given(customerRepository.findAll(any(Pageable.class))).willReturn(page);
        given(customerMapper.customerToDto(customer)).willReturn(dto);

        CustomerPagedList result = customerService.listCustomers(PageRequest.of(0, 25));

        assertThat(result.getContent()).containsExactly(dto);
        assertThat(result.getTotalElements()).isEqualTo(1);
        assertThat(result.getPageable().getPageNumber()).isZero();
        assertThat(result.getPageable().getPageSize()).isEqualTo(25);
    }

}
