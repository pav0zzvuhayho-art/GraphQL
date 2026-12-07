package vn.iotstar.dto;
import java.util.List;
import lombok.*;
import vn.iotstar.entity.Category;

@Data @AllArgsConstructor @NoArgsConstructor
public class CategoryPage {
    private List<Category> content;
    private int totalPages;
    private long totalElements;
    private int number;
    private int size;
}