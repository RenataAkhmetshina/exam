package kz.renata.exam.Mapper;

import kz.renata.exam.Dto.ItemDto;
import kz.renata.exam.Models.Item;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ItemMapper {

    @Mapping(source = "category.categoryName", target = "categoryName")
    ItemDto toDto(Item item);

    @Mapping(target = "itemId", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "customers", ignore = true)
    Item toEntity(ItemDto itemDto);

    List<ItemDto> toDtoList(List<Item> itemEntityList);

}
