package vn.iotstar.dto;
import java.util.List;
import lombok.*;
import vn.iotstar.entity.Product;

@Data @AllArgsConstructor @NoArgsConstructor
public class ProductPage {
    private List<Product> content;
    private int totalPages;
    private long totalElements;
    private int number;
    private int size;
}