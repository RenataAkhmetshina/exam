package kz.renata.exam;

import jakarta.transaction.Transactional;
import kz.renata.exam.Dto.CustomerDto;
import kz.renata.exam.Service.CustomerService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

@Transactional
@SpringBootTest
public class CustomerServiceTest {
    @Autowired
    private CustomerService customerService;

    @Test
    void getAllTest() {
        List<CustomerDto> customerDtoList = customerService.getAll();

        Assertions.assertNotNull(customerDtoList);
        Assertions.assertNotEquals(0, customerDtoList.size());

        for (int i = 0; i < customerDtoList.size(); i++) {
            CustomerDto customerDto = customerDtoList.get(i);

            Assertions.assertNotNull(customerDto.getCustomerId());
            Assertions.assertNotNull(customerDto.getCustomerName());
            Assertions.assertNotNull(customerDto.getCustomerEmail());
            Assertions.assertNotNull(customerDto.getCart());
        }
    }

    @Test
    void addCustomerTest() {
        CustomerDto customerDto = CustomerDto.builder()
                .customerName("Test Customer")
                .customerEmail("test@gmail.com")
                .cart(Arrays.asList(1L))
                .build();

        CustomerDto createdCustomer = customerService.addCustomer(customerDto);

        Assertions.assertNotNull(createdCustomer);
        Assertions.assertNotNull(createdCustomer.getCustomerId());
        Assertions.assertNotNull(createdCustomer.getCustomerName());
        Assertions.assertNotNull(createdCustomer.getCustomerEmail());
        Assertions.assertNotNull(createdCustomer.getCart());

        Assertions.assertEquals(customerDto.getCustomerName(), createdCustomer.getCustomerName());
        Assertions.assertEquals(customerDto.getCustomerEmail(), createdCustomer.getCustomerEmail());

        Assertions.assertEquals(customerDto.getCart().size(), createdCustomer.getCart().size());

        CustomerDto savedCustomer = customerService.getById(createdCustomer.getCustomerId());
        Assertions.assertNotNull(savedCustomer);
        Assertions.assertEquals(createdCustomer.getCart().size(), savedCustomer.getCart().size());
    }

    @Test
    void getByIdTest() {
        CustomerDto customerDto = CustomerDto.builder()
                .customerName("Test Customer")
                .customerEmail("test@gmail.com")
                .cart(Arrays.asList(1L))
                .build();

        customerService.addCustomer(customerDto);

        Random random = new Random();
        List<CustomerDto> allCustomers = customerService.getAll();
        int randomIndex = random.nextInt(allCustomers.size());
        Long someId = allCustomers.get(randomIndex).getCustomerId();

        CustomerDto customer = customerService.getById(someId);

        Assertions.assertNotNull(customer);
        Assertions.assertNotNull(customer.getCustomerId());
        Assertions.assertNotNull(customer.getCustomerName());
        Assertions.assertNotNull(customer.getCustomerEmail());
        Assertions.assertNotNull(customer.getCart());


        Assertions.assertThrows(NoSuchElementException.class, () -> {
            customerService.getById(-1L);
        });
    }

    @Test
    void updateCustomerTest() {
        CustomerDto customerDto = CustomerDto.builder()
                .customerName("Test Customer")
                .customerEmail("test@gmail.com")
                .cart(Arrays.asList(1L))
                .build();

        customerService.addCustomer(customerDto);

        Random random = new Random();
        List<CustomerDto> allCustomers = customerService.getAll();


        int randomIndex = random.nextInt(allCustomers.size());
        Long someId = allCustomers.get(randomIndex).getCustomerId();

        CustomerDto customer = CustomerDto.builder()
                .customerId(someId)
                .customerName("Updated Name")
                .customerEmail("updated.email@example.com")
                .cart(Arrays.asList(1L))
                .build();

        CustomerDto updated = customerService.updateCustomer(customer.getCustomerId(), customer);

        Assertions.assertNotNull(updated);
        Assertions.assertNotNull(updated.getCustomerId());
        Assertions.assertNotNull(updated.getCustomerName());
        Assertions.assertNotNull(updated.getCustomerEmail());
        Assertions.assertNotNull(updated.getCart());

        CustomerDto changedCustomer = customerService.getById(customer.getCustomerId());

        Assertions.assertNotNull(changedCustomer);
        Assertions.assertEquals(updated.getCustomerId(), changedCustomer.getCustomerId());
        Assertions.assertEquals(updated.getCustomerName(), changedCustomer.getCustomerName());
        Assertions.assertEquals(updated.getCustomerEmail(), changedCustomer.getCustomerEmail());
        Assertions.assertEquals(updated.getCart().size(), changedCustomer.getCart().size());
    }

    @Test
    void deleteCustomerTest() {
        CustomerDto customerDto = CustomerDto.builder()
                .customerName("Test Customer")
                .customerEmail("test@gmail.com")
                .cart(Arrays.asList(1L))
                .build();

        customerService.addCustomer(customerDto);

        Random random = new Random();
        List<CustomerDto> allCustomers = customerService.getAll();

        int randomIndex = random.nextInt(allCustomers.size());
        Long someId = allCustomers.get(randomIndex).getCustomerId();

        Assertions.assertTrue(customerService.deleteCustomer(someId));

        Assertions.assertThrows(NoSuchElementException.class, () -> {
            customerService.getById(someId);
        });
    }
}
