package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import entities.enums.OrderStatus;

public class OrderMain {
    public static void main(String[] args) throws ParseException {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.println("\nEnter cliente data: ");

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.next();

        System.out.print("Birth date (DD/MM/YYYY): ");
        Date birthDate = sdf.parse(sc.next());

        System.out.println("\nEnter order data: ");

        System.out.print("Status: ");
        String statusName = sc.next();

        Client client = new Client(name, email, birthDate);
        Order order = new Order(sdf.parse("25/03/2026 16:40:44"), OrderStatus.valueOf(statusName), client);

        System.out.print("\nHow many items to this order? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Enter #" + (i + 1) + " item data: ");

            System.out.print("Product name: ");
            String productName = sc.next();

            System.out.print("Product price: ");
            double productPrice = sc.nextDouble();

            System.out.print("Quantity: ");
            int quantity = sc.nextInt();
            Product products = new Product(productName, productPrice);
            OrderItem orderItem = new OrderItem(quantity, productPrice, products);

            order.addItens(orderItem);
        }

        System.out.println("\nORDER SUMMARY:");
		System.out.println(order);

        System.out.println();
        sc.close();

    }
}
