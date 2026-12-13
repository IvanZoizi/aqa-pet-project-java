package api.models.carts;

import api.models.products.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Cart {
    private Integer id;
    private Integer userId;
    private String date;
    private List<ProductCart> products;
    private Integer __v;
}