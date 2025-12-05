import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Category electronics = new Category(1, "Електроніка");
        Category smartphones = new Category(2, "Смартфони");
        Category accessories = new Category(3, "Аксесуари");

        Product product1 = new Product(1, "Ноутбук", 19999.99,
                "Високопродуктивний ноутбук для роботи та ігор", electronics);

        Product product2 = new Product(2, "Смартфон", 12999.50,
                "Смартфон з великим екраном…", smartphones);

        Product product3 = new Product(3, "Навушники", 2499.00,
                "Бездротові навушники з шумозаглушенням", accessories);

        List<Product> products = List.of(product1, product2, product3);

        Cart cart = new Cart();
        OrderHistory history = new OrderHistory();

        boolean running = true;

        while (running) {
            System.out.println("\nВиберіть опцію:");
            System.out.println("1 - Переглянути список товарів");
            System.out.println("2 - Додати товар до кошика");
            System.out.println("3 - Переглянути кошик");
            System.out.println("4 - Зробити замовлення");
            System.out.println("5 - Видалити товар з кошика");
            System.out.println("6 - Переглянути історію замовлень");
            System.out.println("7 - Пошук товарів за назвою або категорією");
            System.out.println("0 - Вийти");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Список товарів:");
                    products.forEach(System.out::println);
                    break;

                case 2:
                    System.out.println("Введіть ID товару для додавання до кошика:");
                    int id = scanner.nextInt();
                    System.out.println("Введіть кількість:");
                    int qty = scanner.nextInt();

                    Product selected = products.stream()
                            .filter(p -> p.getId() == id)
                            .findFirst()
                            .orElse(null);

                    if (selected != null) {
                        cart.addProduct(selected, qty);
                        System.out.println("Товар додано до кошика.");
                    } else {
                        System.out.println("Товар з таким ID не знайдено.");
                    }
                    break;

                case 3:
                    System.out.println(cart);
                    break;

                case 4:
                    int orderId = history.getOrders().size() + 1;
                    Order order = cart.checkout(orderId);
                    if (order != null) {
                        history.addOrder(order);
                        System.out.println("Замовлення оформлено:");
                        System.out.println(order);
                    } else {
                        System.out.println("Кошик порожній. Додайте товари перед оформленням замовлення.");
                    }
                    break;

                case 5:
                    System.out.println("Введіть ID товару для видалення з кошика:");
                    int removeId = scanner.nextInt();
                    cart.removeProduct(removeId);
                    System.out.println("Товар видалено (якщо він був у кошику).");
                    break;

                case 6:
                    if (history.getOrders().isEmpty()) {
                        System.out.println("Історія замовлень порожня.");
                    } else {
                        System.out.println("Історія замовлень:");
                        for (Order o : history.getOrders()) {
                            System.out.println(o);
                            System.out.println("---------------");
                        }
                    }
                    break;

                case 7:
                    scanner.nextLine();
                    System.out.println("Введіть ключове слово для пошуку (назва або категорія):");
                    String keyword = scanner.nextLine();

                    List<Product> found = ProductSearch.search(products, keyword);

                    if (found.isEmpty()) {
                        System.out.println("Товари за вашим запитом не знайдено.");
                    } else {
                        System.out.println("Знайдені товари:");
                        for (Product p : found) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 0:
                    System.out.println("Дякуємо, що використовували наш магазин!");
                    running = false;
                    break;

                default:
                    System.out.println("Невідома опція. Спробуйте ще раз.");
            }
        }

        scanner.close();
    }
}
