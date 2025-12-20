package kz.renata.exam;

import kz.renata.exam.Dto.CategoryDto;
import kz.renata.exam.Mapper.CategoryMapper;
import kz.renata.exam.Models.Category;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class CategoryMapperTest {
    @Autowired
    private CategoryMapper categoryMapper;

    @Test
    void convertEntityToDtoTest (){
        Category categoryEntity = new Category(1L, "Electronics");

        CategoryDto categoryDto = categoryMapper.toDto(categoryEntity);

        Assertions.assertNotNull(categoryDto);

        Assertions.assertNotNull(categoryDto.getCategoryId());
        Assertions.assertNotNull(categoryDto.getCategoryName());

        Assertions.assertEquals(categoryEntity.getCategoryId(), categoryDto.getCategoryId());
        Assertions.assertEquals(categoryEntity.getCategoryName(), categoryDto.getCategoryName());

    }

    @Test
    void convertDtoToEntityTest(){
        CategoryDto categoryDto = CategoryDto.builder().categoryId(1L).categoryName("Electronics").build();

        Category categoryEntity = categoryMapper.toEntity(categoryDto);

        Assertions.assertNotNull(categoryEntity);

        Assertions.assertNotNull(categoryEntity.getCategoryId());
        Assertions.assertNotNull(categoryEntity.getCategoryName());

        Assertions.assertEquals(categoryDto.getCategoryId(), categoryEntity.getCategoryId());
        Assertions.assertEquals(categoryDto.getCategoryName(), categoryEntity.getCategoryName());

    }

    @Test
    void convertEntityListToDtoList(){
        List<Category> entityList = new ArrayList<>();
        entityList.add(new Category(1L, "Elcetronics"));
        entityList.add(new Category(2L, "Furniture"));
        entityList.add(new Category(3L, "Clothes"));

        List<CategoryDto> dtoList = categoryMapper.toDtoList(entityList);

        Assertions.assertNotNull(dtoList);

        Assertions.assertNotEquals(0, dtoList.size());

        Assertions.assertEquals(entityList.size(), dtoList.size());

        for(int i = 0; i < entityList.size(); i++){

            Category categoryEntity = entityList.get(i);
            CategoryDto categoryDto = categoryMapper.toDto(categoryEntity);

            Assertions.assertNotNull(categoryDto);

            Assertions.assertNotNull(categoryDto.getCategoryId());
            Assertions.assertNotNull(categoryDto.getCategoryName());

            Assertions.assertEquals(categoryEntity.getCategoryId(), categoryDto.getCategoryId());
            Assertions.assertEquals(categoryEntity.getCategoryName(), categoryDto.getCategoryName());

        }

    }
}

