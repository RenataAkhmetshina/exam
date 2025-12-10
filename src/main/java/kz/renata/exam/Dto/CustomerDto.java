package kz.renata.exam.Dto;

import lombok.Data;

import java.util.List;

@Data
public class CustomerDto {
    private Long customerId;
    private String customerName;
    private String customerEmail;
    private List<Long> cart;
}
