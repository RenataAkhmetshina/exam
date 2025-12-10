package kz.renata.exam.Service.Impl;

import kz.renata.exam.Dto.ItemDto;
import kz.renata.exam.Mapper.ItemMapper;
import kz.renata.exam.Models.Category;
import kz.renata.exam.Models.Customer;
import kz.renata.exam.Models.Item;
import kz.renata.exam.Repository.CategoryRepository;
import kz.renata.exam.Repository.CustomerRepository;
import kz.renata.exam.Repository.ItemRepository;
import kz.renata.exam.Service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {
    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;
    private final CategoryRepository categoryRepository;
    private final CustomerRepository customerRepository;

    public List<ItemDto> getAll(){
        List<Item> itemEntityList = itemRepository.findAll();
        return itemMapper.toDtoList(itemEntityList);
    };

    public ItemDto getById(Long itemId){
        Item itemEntity = itemRepository.findById(itemId).orElseThrow();
        return itemMapper.toDto(itemEntity);
    };

    public ItemDto addItem(ItemDto itemDto){
        Item itemEntity = itemMapper.toEntity(itemDto);

        Category category = categoryRepository.findByCategoryName(itemDto.getCategoryName()).orElseThrow();
        itemEntity.setCategory(category);

        Item savedItem = itemRepository.save(itemEntity);

        return itemMapper.toDto(savedItem);
    }



    public ItemDto updateItem(Long itemId, ItemDto itemDto){
        Item updatedItem = itemRepository.findById(itemId).orElseThrow();

        updatedItem.setItemName(itemDto.getItemName());
        updatedItem.setItemPrice(itemDto.getItemPrice());

        Category category = categoryRepository.findByCategoryName(itemDto.getCategoryName()).orElseThrow();

        updatedItem.setCategory(category);
        Item savedItem = itemRepository.save(updatedItem);

        return itemMapper.toDto(savedItem);
    }


    public boolean deleteItem(Long itemId){
        Item item = itemRepository.findById(itemId).orElseThrow();

        if(item.getCustomers() != null) {
            for(Customer customer : item.getCustomers()) {
                customer.getCart().remove(item);
                customerRepository.save(customer);
            }
        }

        itemRepository.deleteById(itemId);
        return true;
    };
}
