package kz.renata.exam;

import kz.renata.exam.Dto.CustomerDto;
import kz.renata.exam.Mapper.CustomerMapper;
import kz.renata.exam.Models.Category;
import kz.renata.exam.Models.Customer;
import kz.renata.exam.Models.Item;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class CustomerMapperTest {
    @Autowired
    private CustomerMapper customerMapper;

    @Test
    void convertEntityToDtoTest() {
        List<Item> cart = new ArrayList<>();
        Category category = new Category(1L, "Electronics");

        cart.add(new Item(1L, "laptop", 650000.0f, category, null));
        cart.add(new Item(2L, "smartphone", 399999.0f, category, null));
        cart.add(new Item(3L, "tv", 800000.0f, category, null));

        Customer customerEntity = new Customer(1L, "Renata", "renata@gmail.com", cart);

        CustomerDto customerDto = customerMapper.toDto(customerEntity);

        Assertions.assertNotNull(customerDto);

        Assertions.assertNotNull(customerDto.getCustomerId());
        Assertions.assertNotNull(customerDto.getCustomerName());
        Assertions.assertNotNull(customerDto.getCustomerEmail());
        Assertions.assertNotNull(customerDto.getCart());

        Assertions.assertEquals(customerEntity.getCustomerId(), customerDto.getCustomerId());
        Assertions.assertEquals(customerEntity.getCustomerName(), customerDto.getCustomerName());
        Assertions.assertEquals(customerEntity.getCustomerEmail(), customerDto.getCustomerEmail());

        Assertions.assertEquals(customerEntity.getCart().size(), customerDto.getCart().size());

        List<Long> expectedIds = customerEntity.getCart().stream()
                .map(Item::getItemId)
                .toList();
        Assertions.assertEquals(expectedIds, customerDto.getCart());
    }

    @Test
    void convertDtoToEntityTest() {
        List<Long> cart = List.of(1L, 2L, 3L);

        CustomerDto customerDto = CustomerDto.builder()
                .customerId(1L)
                .customerName("Renata")
                .customerEmail("renata@gmail.com")
                .cart(cart)
                .build();

        Customer customerEntity = customerMapper.toEntity(customerDto);

        Assertions.assertNotNull(customerEntity);

        Assertions.assertNotNull(customerEntity.getCustomerId());
        Assertions.assertNotNull(customerEntity.getCustomerName());
        Assertions.assertNotNull(customerEntity.getCustomerEmail());

        Assertions.assertEquals(customerDto.getCustomerId(), customerEntity.getCustomerId());
        Assertions.assertEquals(customerDto.getCustomerName(), customerEntity.getCustomerName());
        Assertions.assertEquals(customerDto.getCustomerEmail(), customerEntity.getCustomerEmail());

        Assertions.assertNull(customerEntity.getCart());
    }
    @Test
    void convertEntityListToDtoListTest(){
        List<Item> cart = new ArrayList<>();
        Category category = new Category(1L, "Electronics");

        cart.add(new Item(1L, "laptop", 650000.0f, category, null));
        cart.add(new Item(2L, "smartphone", 399999.0f, category, null));
        cart.add(new Item(3L, "tv", 800000.0f, category, null));

        List<Customer> entityList = new ArrayList<>();
        entityList.add(new Customer(1L, "Renata", "renata@gmail.com", cart));
        entityList.add(new Customer(2L, "Elina", "elina@gmail.com", cart));
        entityList.add(new Customer(3L, "Semyon", "semyon@gmail.com", cart));

        List<CustomerDto> dtoList = customerMapper.toDtoList(entityList);

        Assertions.assertNotNull(dtoList.size());

        Assertions.assertNotEquals(0, dtoList);

        Assertions.assertEquals(entityList.size(), dtoList.size());

        for(int i = 0; i < entityList.size(); i++){
            Customer customerEntity = entityList.get(i);

            CustomerDto customerDto = customerMapper.toDto(customerEntity);

            Assertions.assertNotNull(customerDto);

            Assertions.assertNotNull(customerDto.getCustomerId());
            Assertions.assertNotNull(customerDto.getCustomerName());
            Assertions.assertNotNull(customerDto.getCustomerEmail());
            Assertions.assertNotNull(customerDto.getCart());

            Assertions.assertEquals(customerEntity.getCustomerId(), customerDto.getCustomerId());
            Assertions.assertEquals(customerEntity.getCustomerName(), customerDto.getCustomerName());
            Assertions.assertEquals(customerEntity.getCustomerEmail(), customerDto.getCustomerEmail());

            Assertions.assertEquals(customerEntity.getCart().size(), customerDto.getCart().size());

            List<Long> expectedIds = customerEntity.getCart().stream()
                    .map(Item::getItemId)
                    .toList();
            Assertions.assertEquals(expectedIds, customerDto.getCart());
        }

    }

}
