package kz.renata.exam.Service;

import kz.renata.exam.Dto.ItemDto;

import java.util.List;

public interface ItemService {
    List<ItemDto> getAll();
    ItemDto getById(Long itemId);
    ItemDto addItem(ItemDto itemDto);
    ItemDto updateItem(Long itemId, ItemDto itemDto);
    boolean deleteItem(Long itemId);
}
