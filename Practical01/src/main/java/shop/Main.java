package shop;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Category electronics = new Category(1, "Електроніка");
        Category smartphones = new Category(2, "Смартфони");
        Category accessories = new Category(3, "Аксесуари");

        List<Product> catalog = new ArrayList<>();
        catalog.add(new Product(1, "Ноутбук", 19999.99,
                "Ноутбук для роботи та ігор", electronics));
        catalog.add(new Product(2, "Смартфон", 12999.50,
                "Смартфон з великим екраном", smartphones));
        catalog.add(new Product(3, "Навушники", 2499.00,
                "Бездротові навушники", accessories));

        Cart cart = new Cart();
        List<Order> orders = new ArrayList<>();

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== Інтернет-магазин ===");
                System.out.println("1 - Переглянути список товарів");
                System.out.println("2 - Додати товар до кошика");
                System.out.println("3 - Переглянути кошик");
                System.out.println("4 - Зробити замовлення");
                System.out.println("5 - Видалити товар з кошика");
                System.out.println("6 - Історія замовлень");
                System.out.println("7 - Пошук товарів");
                System.out.println("0 - Вийти");
                System.out.print("Ваш вибір: ");

                if (!scanner.hasNextLine()) {
                    return;
                }
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1":
                        for (Product product : catalog) {
                            System.out.println(product);
                        }
                        break;
                    case "2":
                        System.out.print("Введіть ID товару: ");
                        if (!scanner.hasNextLine()) return;
                        Product selected = findProduct(catalog, scanner.nextLine().trim());
                        if (selected == null) {
                            System.out.println("Товар не знайдено.");
                        } else {
                            cart.addProduct(selected);
                            System.out.println("Товар додано до кошика.");
                        }
                        break;
                    case "3":
                        System.out.println(cart);
                        break;
                    case "4":
                        if (cart.getProducts().isEmpty()) {
                            System.out.println("Кошик порожній. Додайте товари.");
                        } else {
                            Order order = new Order(cart);
                            orders.add(order);
                            System.out.println("Замовлення оформлено!");
                            System.out.println(order);
                            cart.clear();
                        }
                        break;
                    case "5":
                        System.out.println(cart);
                        if (cart.getProducts().isEmpty()) break;
                        System.out.print("Введіть ID товару для видалення: ");
                        if (!scanner.hasNextLine()) return;
                        Product removed = findProduct(cart.getProducts(), scanner.nextLine().trim());
                        if (removed != null && cart.removeProduct(removed)) {
                            System.out.println("Товар видалено з кошика.");
                        } else {
                            System.out.println("Товару немає у кошику.");
                        }
                        break;
                    case "6":
                        if (orders.isEmpty()) {
                            System.out.println("Історія замовлень порожня.");
                        } else {
                            for (int i = 0; i < orders.size(); i++) {
                                System.out.println("\nЗамовлення №" + (i + 1));
                                System.out.println(orders.get(i));
                            }
                        }
                        break;
                    case "7":
                        System.out.print("Введіть назву або категорію: ");
                        if (!scanner.hasNextLine()) return;
                        String query = scanner.nextLine().trim().toLowerCase(Locale.ROOT);
                        if (query.isEmpty()) {
                            System.out.println("Введіть непорожній запит.");
                            break;
                        }
                        boolean found = false;
                        for (Product product : catalog) {
                            if (product.getName().toLowerCase(Locale.ROOT).contains(query)
                                    || product.getCategory().getName().toLowerCase(Locale.ROOT).contains(query)) {
                                System.out.println(product);
                                found = true;
                            }
                        }
                        if (!found) System.out.println("Товари не знайдено.");
                        break;
                    case "0":
                        System.out.println("Дякуємо за використання магазину!");
                        return;
                    default:
                        System.out.println("Невідома опція. Спробуйте ще раз.");
                }
            }
        }
    }

    private static Product findProduct(List<Product> products, String id) {
        for (Product product : products) {
            if (String.valueOf(product.getId()).equals(id)) {
                return product;
            }
        }
        return null;
    }
}
