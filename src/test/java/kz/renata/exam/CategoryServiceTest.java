package kz.renata.exam;

import jakarta.transaction.Transactional;
import kz.renata.exam.Dto.CategoryDto;
import kz.renata.exam.Service.CategoryService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

@SpringBootTest
@Transactional
public class CategoryServiceTest {
    @Autowired
    private CategoryService categoryService;

    @Test
    void getAllTest() {
        CategoryDto testCategory = CategoryDto.builder().categoryName("Test category").build();

        categoryService.addCategory(testCategory);

        List<CategoryDto> categoryDtoList = categoryService.getAll();

        Assertions.assertNotNull(categoryDtoList);
        Assertions.assertTrue(categoryDtoList.size() > 0);

        for (CategoryDto categoryDto : categoryDtoList) {
            Assertions.assertNotNull(categoryDto.getCategoryId());
            Assertions.assertNotNull(categoryDto.getCategoryName());
        }
    }

    @Test
    void getByIdTest() {
        CategoryDto newCategory = CategoryDto.builder().categoryName("Test Category").build();

        CategoryDto created = categoryService.addCategory(newCategory);

        CategoryDto categoryDto = categoryService.getById(created.getCategoryId());

        Assertions.assertNotNull(categoryDto);
        Assertions.assertEquals(created.getCategoryId(), categoryDto.getCategoryId());
        Assertions.assertEquals("Test Category", categoryDto.getCategoryName());

        Assertions.assertThrows(NoSuchElementException.class, () -> {
            categoryService.getById(-1L);
        });
    }

    @Test
    void addCategoryTest() {
        CategoryDto categoryDto = CategoryDto.builder().categoryName("Electronics").build();

        CategoryDto createdCategory = categoryService.addCategory(categoryDto);

        Assertions.assertNotNull(createdCategory);
        Assertions.assertNotNull(createdCategory.getCategoryId());
        Assertions.assertEquals("Electronics", createdCategory.getCategoryName());
    }

    @Test
    void updateCategoryTest() {
        Random random = new Random();
        List<CategoryDto> allCategories = categoryService.getAll();
        int randomIndex = random.nextInt(allCategories.size());
        Long someId = allCategories.get(randomIndex).getCategoryId();

        CategoryDto category = CategoryDto.builder()
                .categoryId(someId)
                .categoryName("Electronics")
                .build();

        CategoryDto updated = categoryService.updateCategory(category.getCategoryId(), category);

        Assertions.assertNotNull(updated);
        Assertions.assertNotNull(updated.getCategoryId());
        Assertions.assertNotNull(updated.getCategoryName());

        CategoryDto changedCategory = categoryService.getById(category.getCategoryId());

        Assertions.assertNotNull(changedCategory);
        Assertions.assertEquals(updated.getCategoryId(), changedCategory.getCategoryId());
        Assertions.assertEquals(updated.getCategoryName(), changedCategory.getCategoryName());
    }

    @Test
    void deleteCategoryTest() {
        Random random = new Random();
        List<CategoryDto> allCategories = categoryService.getAll();
        int randomIndex = random.nextInt(allCategories.size());
        Long someId = allCategories.get(randomIndex).getCategoryId();

        Assertions.assertTrue(categoryService.deleteCategory(someId));

        Assertions.assertThrows(NoSuchElementException.class, () -> {
            categoryService.getById(someId);
        });
    }
}
