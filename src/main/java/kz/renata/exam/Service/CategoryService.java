package kz.renata.exam.Service;

import kz.renata.exam.Dto.CategoryDto;

import java.util.List;

public interface CategoryService {
    List<CategoryDto> getAll();
    CategoryDto getById(Long categoryId);
    CategoryDto addCategory(CategoryDto categoryDto);
    CategoryDto updateCategory(Long categoryId, CategoryDto categoryDto);
    boolean deleteCategory(Long categoryId);
}
