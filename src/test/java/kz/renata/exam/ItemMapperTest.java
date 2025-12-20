package kz.renata.exam;

import jakarta.transaction.Transactional;
import kz.renata.exam.Dto.ItemDto;
import kz.renata.exam.Mapper.ItemMapper;
import kz.renata.exam.Models.Category;
import kz.renata.exam.Models.Item;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@Transactional
@SpringBootTest
public class ItemMapperTest {
    @Autowired
    private ItemMapper itemMapper;

    @Test
    void convertEntityToDtoTest(){
        Category category = new Category(1L, "Electronics");

        Item entityItem = new Item(1L, "smartphone", 400000.0f, category, null);

        ItemDto dtoItem = itemMapper.toDto(entityItem);

        Assertions.assertNotNull(dtoItem);

        Assertions.assertNotNull(dtoItem.getItemId());
        Assertions.assertNotNull(dtoItem.getItemName());
        Assertions.assertNotNull(dtoItem.getItemPrice());
        Assertions.assertNotNull(dtoItem.getCategoryName());

        Assertions.assertEquals(entityItem.getItemId(), dtoItem.getItemId());
        Assertions.assertEquals(entityItem.getItemName(), dtoItem.getItemName());
        Assertions.assertEquals(entityItem.getItemPrice(), dtoItem.getItemPrice());
        Assertions.assertEquals(entityItem.getCategory().getCategoryName(), dtoItem.getCategoryName());

    }

    @Test
    void convertDtoToEntityTest(){
        ItemDto dtoItem = ItemDto.builder()
                .itemId(1L)
                .itemName("smartphone")
                .itemPrice(400000.0f)
                .categoryName("Electronics")
                .build();

        Item entityItem = itemMapper.toEntity(dtoItem);

        Assertions.assertNotNull(entityItem);
        Assertions.assertNotNull(entityItem.getItemName());
        Assertions.assertNotNull(entityItem.getItemPrice());

        Assertions.assertNull(entityItem.getCategory());
        Assertions.assertNull(entityItem.getItemId());

        Assertions.assertEquals(dtoItem.getItemName(), entityItem.getItemName());
        Assertions.assertEquals(dtoItem.getItemPrice(), entityItem.getItemPrice());
    }

    @Test
    void convertEntityListToDtoListTest() {
        Category category = new Category(1L, "Electronics");
        List<Item> entityList = new ArrayList<>();
        entityList.add(new Item(1L, "smartphone", 400000.0f, category, null));
        entityList.add(new Item(2L, "laptop", 650000.0f, category, null));
        entityList.add(new Item(3L, "tv", 800000.0f, category, null));

        List<ItemDto> dtoList = itemMapper.toDtoList(entityList);

        Assertions.assertNotNull(dtoList);

        Assertions.assertNotEquals(0, dtoList.size());

        Assertions.assertEquals(entityList.size(), dtoList.size());

        for (int i = 0; i < entityList.size(); i++) {

            Item entityItem = entityList.get(i);
            ItemDto dtoItem = itemMapper.toDto(entityItem);

            Assertions.assertNotNull(dtoItem);

            Assertions.assertNotNull(dtoItem.getItemId());
            Assertions.assertNotNull(dtoItem.getItemName());
            Assertions.assertNotNull(dtoItem.getItemPrice());
            Assertions.assertNotNull(dtoItem.getCategoryName());

            Assertions.assertEquals(entityItem.getItemId(), dtoItem.getItemId());
            Assertions.assertEquals(entityItem.getItemName(), dtoItem.getItemName());
            Assertions.assertEquals(entityItem.getItemPrice(), dtoItem.getItemPrice());
            Assertions.assertEquals(entityItem.getCategory().getCategoryName(), dtoItem.getCategoryName());

        }
    }
}

