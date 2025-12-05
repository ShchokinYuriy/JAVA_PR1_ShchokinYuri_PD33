import java.util.ArrayList;
import java.util.List;

public class ProductSearch {

    public static List<Product> search(List<Product> products, String keyword) {
        List<Product> results = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();

        for (Product p : products) {
            if (p.getName().toLowerCase().contains(lowerKeyword)
                    || p.getCategory().getName().toLowerCase().contains(lowerKeyword)) {
                results.add(p);
            }
        }
        return results;
    }
}
