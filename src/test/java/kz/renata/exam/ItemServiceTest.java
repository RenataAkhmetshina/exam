package kz.renata.exam;

import jakarta.transaction.Transactional;
import kz.renata.exam.Dto.CategoryDto;
import kz.renata.exam.Dto.ItemDto;
import kz.renata.exam.Service.CategoryService;
import kz.renata.exam.Service.ItemService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

@Transactional
@SpringBootTest
public class ItemServiceTest {
    @Autowired
    private ItemService itemService;

    @Autowired
    private CategoryService categoryService;

    private CategoryDto testCategory;

    @Test
    void getAllTest() {
        CategoryDto category = CategoryDto.builder().categoryName("Test Category").build();

        testCategory = categoryService.addCategory(category);

        ItemDto testItem = ItemDto.builder()
                .itemName("Test Item")
                .itemPrice(100.0f)
                .categoryName(testCategory.getCategoryName())
                .build();
        itemService.addItem(testItem);

        List<ItemDto> itemDtoList = itemService.getAll();

        Assertions.assertNotNull(itemDtoList);
        Assertions.assertTrue(itemDtoList.size() > 0);

        for (ItemDto itemDto : itemDtoList) {
            Assertions.assertNotNull(itemDto.getItemId());
            Assertions.assertNotNull(itemDto.getItemName());
            Assertions.assertNotNull(itemDto.getItemPrice());
            Assertions.assertNotNull(itemDto.getCategoryName());
        }
    }

    @Test
    void addItemTest() {
        ItemDto itemDto = ItemDto.builder()
                .itemName("laptop")
                .itemPrice(650000.0f)
                .categoryName("Electronics")
                .build();

        ItemDto createdItem = itemService.addItem(itemDto);

        Assertions.assertNotNull(createdItem);
        Assertions.assertNotNull(createdItem.getItemId());
        Assertions.assertEquals(itemDto.getItemName(), createdItem.getItemName());
        Assertions.assertEquals(itemDto.getItemPrice(), createdItem.getItemPrice());
        Assertions.assertEquals(itemDto.getCategoryName(), createdItem.getCategoryName());

        ItemDto savedItem = itemService.getById(createdItem.getItemId());
        Assertions.assertEquals(createdItem.getItemId(), savedItem.getItemId());
    }

    @Test
    void getByIdTest() {
        CategoryDto category = CategoryDto.builder().categoryName("Test Category").build();

        testCategory = categoryService.addCategory(category);

        ItemDto newItem = ItemDto.builder()
                .itemName("mouse")
                .itemPrice(5000.0f)
                .categoryName(testCategory.getCategoryName())
                .build();
        ItemDto created = itemService.addItem(newItem);

        ItemDto itemDto = itemService.getById(created.getItemId());

        Assertions.assertNotNull(itemDto);
        Assertions.assertEquals(created.getItemId(), itemDto.getItemId());
        Assertions.assertEquals("mouse", itemDto.getItemName());

        Assertions.assertThrows(NoSuchElementException.class, () -> {
            itemService.getById(-1L);
        });
    }

    @Test
    void updateItemTest() {
        Random random = new Random();

        int randomIndex = random.nextInt(itemService.getAll().size());

        Long someIndex = itemService.getAll().get(randomIndex).getItemId();

        ItemDto item = ItemDto
                .builder()
                .itemId(someIndex)
                .itemName("laptop")
                .itemPrice(650000.0f)
                .categoryName("Electronics")
                .build();

        ItemDto updated = itemService.updateItem(item.getItemId(), item);

        Assertions.assertNotNull(updated);

        Assertions.assertNotNull(updated.getItemId());
        Assertions.assertNotNull(updated.getItemName());
        Assertions.assertNotNull(updated.getItemPrice());
        Assertions.assertNotNull(updated.getCategoryName());

        ItemDto changedItem = itemService.getById(item.getItemId());

        Assertions.assertNotNull(changedItem);

        Assertions.assertNotNull(changedItem.getItemId());
        Assertions.assertNotNull(changedItem.getItemName());
        Assertions.assertNotNull(changedItem.getItemPrice());

        Assertions.assertEquals(updated.getItemId(), changedItem.getItemId());
        Assertions.assertEquals(updated.getItemName(), changedItem.getItemName());
        Assertions.assertEquals(updated.getItemPrice(), changedItem.getItemPrice());
        Assertions.assertEquals(updated.getCategoryName(), changedItem.getCategoryName());
    }

    @Test
    void deleteItemTest() {
        Random random = new Random();
        List<ItemDto> allItems = itemService.getAll();
        int randomIndex = random.nextInt(allItems.size());
        Long someIndex = allItems.get(randomIndex).getItemId();

        Assertions.assertTrue(itemService.deleteItem(someIndex));

        Assertions.assertThrows(NoSuchElementException.class, () -> {
            itemService.getById(someIndex);
        });
    }
}