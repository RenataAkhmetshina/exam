package kz.renata.exam.Dto;

import lombok.Data;

@Data
public class ItemDto {
    private Long itemId;
    private String itemName;
    private float itemPrice;
    private String categoryName;
}
