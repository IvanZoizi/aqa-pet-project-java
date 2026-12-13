package api.models.products;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@AllArgsConstructor
@Builder
public class CreatedProduct {
    private Integer id;
    private String title;
    private Double price;
    private String description;
    private String category;
    private String image;
}
