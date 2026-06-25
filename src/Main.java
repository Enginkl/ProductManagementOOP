import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in).useLocale(Locale.US);

        String operationTypes = "Choose Product Type:\n"
                + "1. Electronic Product\n"
                + "2. Clothing Product"
                + "\nPress Q to Exit";

        while(true){
            System.out.println("-----------------------");
            System.out.println(operationTypes);
            System.out.println("-----------------------");
            System.out.print("Enter your choice: ");
            char choice = scanner.next().charAt(0);
            scanner.nextLine();

            if(choice == 'q' || choice == 'Q'){
                System.out.println("Logging out...");
                return;
            }
            else if(choice == '1'){
                System.out.print("Enter Product Id: ");
                String productId = scanner.nextLine();

                System.out.print("Enter Product Name: ");
                String productName = scanner.nextLine();

                System.out.print("Enter selling price: ");
                double sellingPrice = scanner.nextDouble();

                System.out.print("Enter the cost of the product: ");
                double cost = scanner.nextDouble();
                scanner.nextLine();

                System.out.print("Enter the product's brand name: ");
                String brand = scanner.nextLine();

                System.out.print("Enter the product's warranty period (months): ");
                int warrantyMonths = scanner.nextInt();
                scanner.nextLine();

                ElectronicProduct electronicProduct =new ElectronicProduct(productId,productName,sellingPrice,cost,brand,warrantyMonths);

                String operations = "Select the operation you wish to perform:\n"
                        + "1. Show Product information\n"
                        + "2. Calculate Profit of the " + productName + "\n"
                        + "3. Apply Discount to " + productName
                        + "\nPress M to Return to Menu";

                while(true){
                    System.out.println("-----------------------");
                    System.out.println(operations);
                    System.out.println("-----------------------");
                    System.out.print("Enter your choice: ");
                    char choice2 = scanner.next().charAt(0);

                    if(choice2 == 'M' || choice2 == 'm'){
                        System.out.println("Returning to Menu...");
                        break;
                    }
                    else if(choice2 == '1'){
                        electronicProduct.showProductInfo();
                    }
                    else if(choice2 == '2'){
                        System.out.println("Profit generated from the product: " + electronicProduct.calculateProfit() + " %");
                    }
                    else if(choice2 == '3'){
                        System.out.print("Enter the discount percentage: ");
                        int percentage = scanner.nextInt();
                        scanner.nextLine();
                        electronicProduct.applyDiscount(percentage);
                        System.out.println("A " + percentage + "% discount applied. Discounted price of the product: " + electronicProduct.getSalePrice() + " TL");
                    }
                }
            }
            else if(choice == '2'){
                System.out.print("Enter Product Id: ");
                String productId = scanner.nextLine();

                System.out.print("Enter Product Name: ");
                String productName = scanner.nextLine();

                System.out.print("Enter selling price: ");
                double sellingPrice = scanner.nextDouble();

                System.out.print("Enter the cost of the product: ");
                double cost = scanner.nextDouble();
                scanner.nextLine();

                System.out.print("Enter the product's size: ");
                String size = scanner.nextLine();

                System.out.println("Enter the type of fabric: ");
                String fabricType = scanner.nextLine();

                ClothingProduct clothingProduct = new ClothingProduct(productId,productName,sellingPrice,cost,fabricType,size);

                String operations = "Select the operation you wish to perform:\n"
                        + "1. Show Product information\n"
                        + "2. Calculate Profit of the " + productName + "\n"
                        + "3. Apply Discount to " + productName + "\n"
                        + "Press M to Return to Menu";

                while(true){
                    System.out.println("-----------------------");
                    System.out.println(operations);
                    System.out.println("-----------------------");
                    System.out.print("Enter your choice: ");
                    char choice2 = scanner.next().charAt(0);

                    if(choice2 == 'M' || choice2 == 'm'){
                        System.out.println("Returning to Menu...");
                        break;
                    }
                    else if(choice2 == '1'){
                        clothingProduct.showProductInfo();
                    }
                    else if(choice2 == '2'){
                        System.out.println("Profit generated from the product: " + clothingProduct.calculateProfit() + " %");
                    }
                    else if(choice2 == '3'){
                        System.out.print("Enter the discount percentage: ");
                        int percentage = scanner.nextInt();
                        scanner.nextLine();
                        clothingProduct.applyDiscount(percentage);
                        System.out.println("A " + percentage + "% discount applied. Discounted price of the product: " + clothingProduct.getSalePrice() + " TL");
                    }
                }
            }
            else{
                System.out.println("Invalid choice...");
            }
        }
    }
}
