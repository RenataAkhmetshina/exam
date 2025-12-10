package kz.renata.exam.Service;

import kz.renata.exam.Dto.CustomerDto;

import java.util.List;

public interface CustomerService {
    List<CustomerDto> getAll();
    CustomerDto getById(Long customerId);
    CustomerDto addCustomer(CustomerDto customerDto);
    CustomerDto updateCustomer(Long customerId ,CustomerDto customerDto);
    boolean deleteCustomer(Long customerId);
}
