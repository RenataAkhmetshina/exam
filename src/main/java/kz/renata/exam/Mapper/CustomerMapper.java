package kz.renata.exam.Mapper;

import kz.renata.exam.Dto.CustomerDto;
import kz.renata.exam.Models.Customer;
import kz.renata.exam.Models.Item;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    CustomerDto toDto(Customer customer);

    @Mapping(target = "cart", ignore = true)
    Customer toEntity(CustomerDto dto);

    default Long map(Item item) {
        return item != null ? item.getItemId() : null;
    }

    List<CustomerDto> toDtoList(List<Customer> customerEntityList);
}
