package vn.iotstar.dto;
import lombok.Data;

@Data
public class ProductInput {
    private String title;
    private Integer quantity;
    private String description;
    private Double price;
    private String images;
    private Long categoryId;
}