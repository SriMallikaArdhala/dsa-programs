import java.util.Scanner;

class Product {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter product id");
        int productId = scanner.nextInt();
        System.out.println("Enter product name");
        scanner.next();
        String productName = scanner.nextLine();
        System.out.println("Enter product quantity ");
        int product_quantity = scanner.nextInt();
        System.out.println("Enter product discount");
        double product_discount = scanner.nextDouble();
        System.out.println("Enter product availability: ");
        boolean product_available = scanner.nextBoolean();
        System.out.println("Enter product price");
        double product_price = scanner.nextDouble();
        System.out.println("Enter product code");
        long product_code = scanner.nextLong();
        System.out.println("Enter product company Code:");
        scanner.next();
        String product_companycode = scanner.nextLine();
        System.out.println("Enter product description:");
        scanner.next();
        String product_description = scanner.nextLine();
        System.out.println("Enter product rating:");
        short product_rating = scanner.nextShort();

        System.out.println(productId + "\n" + productName + "\n" + product_quantity + "\n" + product_price + "\n"
                + product_discount + "\n" + product_code + "\n" + product_available + "\n" + product_companycode + "\n"
                + product_description);

        double finalPrice = product_price - product_discount;
        System.out.println("Product Final price: " + finalPrice);

    }
}