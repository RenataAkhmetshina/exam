package kz.renata.exam.Mapper;

import kz.renata.exam.Dto.CategoryDto;
import kz.renata.exam.Models.Category;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel="spring")
public interface CategoryMapper {
    CategoryDto toDto(Category categoryEntity);
    Category toEntity(CategoryDto categoryDto);
    List<CategoryDto> toDtoList(List<Category> categoryEntityList);
    List<Category> toEntityList(List<CategoryDto> categoryDtoList);
}
