import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        ProductManagement pm = new ProductManagement();

        List<Product> products = new ArrayList<>();
        products.add(new Product(3, "Laptop", 1200.0));
        products.add(new Product(1, "Souris", 25.0));
        products.add(new Product(2, "Clavier", 75.0));
        products.add(new Product(4, "Ecran", 350.0));

        System.out.println("=== displayProducts ===");
        pm.displayProducts(products, p -> System.out.println(p));

        System.out.println("\n=== displayProductsByFilter (prix > 100) ===");
        pm.displayProductsByFilter(products, p -> p.getPrix() > 100, p -> System.out.println(p));

        System.out.println("\n=== returnProductsNames ===");
        String noms = pm.returnProductsNames(products, p -> p.getNom());
        System.out.println(noms);

        System.out.println("\n=== createProduct ===");
        Product newProduct = pm.createProduct(() -> new Product(5, "Webcam", 60.0));
        System.out.println(newProduct);

        System.out.println("\n=== sortProductsById ===");
        List<Product> sorted = pm.sortProductsById(products, Comparator.comparingInt(p -> p.getId()));
        sorted.forEach(p -> System.out.println(p));

        System.out.println("\n=== convertToStream ===");
        pm.convertToStream(products)
                .map(p -> p.getNom())
                .forEach(System.out::println);
    }
}