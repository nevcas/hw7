import java.util.Scanner;

public class LineItemApp {
    public static void main(String[] args) {
        System.out.println("Welcome to the Line Item Calculator");
        System.out.println();

        Scanner sc = new Scanner(System.in);
        String choice = "y";

        while (choice.equalsIgnoreCase("y")) {
            System.out.print("Enter product code: ");
            String productCode = sc.nextLine();

            System.out.print("Enter quantity: ");
            int quantity = Integer.parseInt(sc.nextLine());

            Product product = ProductDB.getProduct(productCode);
            LineItem lineItem = new LineItem(product, quantity);

            System.out.println("\nLINE ITEM");
            System.out.println("Code: " + product.getCode());
            System.out.println("Description: " + product.getDescription());
            System.out.println("Price: " + product.getPriceFormatted());
            System.out.println("Quantity: " + lineItem.getQuantity());
            System.out.println("Total: " + lineItem.getTotalFormatted() + "\n");

            System.out.print("Continue? (y/n): ");
            choice = sc.nextLine();
            System.out.println();
        }
        sc.close();
    }
}