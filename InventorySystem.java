import java.util.HashMap;
import java.util.Scanner;

class Product{
         int id;
         String name;
         int quantity;

    Product(int id, String name, int quantity) 
    {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    public String toString() 
    {

        return "ID: " + id + " | Name: " + name + " | Quantity: " + quantity;
    }
    }

    public class InventorySystem
{
   
        
    static HashMap<Integer, Product> inven= new HashMap<>();
    static Scanner sc = new Scanner(System.in);


     public static void addProduct() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (inven.containsKey(id)) 
        {
            System.out.println("Product ID already exists!");
            return;
        }

        System.out.print("Enter a Product name:");
        String name=sc.nextLine();

        System.out.print("Enter a Quantity:");
        int quantity=sc.nextInt();

        Product p = new Product(id, name, quantity);
       inven.put(id, p);

        System.out.println("Product added successfully");

  }


   public static void updateQuantity() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (inven.containsKey(id)) {

            System.out.print("Enter new quantity: ");
            int quantity = sc.nextInt();

            inven.get(id).quantity = quantity;

            System.out.println("Quantity updated successfully");
        } 
        else {
            System.out.println("Product not found");
        }
    }


    public static void removeProduct()
    {
        System.out.println("Enter a Product id  to remove");
        int id=sc.nextInt();

        if(inven.remove(id)!=null)
        {
            System.out.println("product removed succesfully");
        }
        else
        {
            System.out.println("Product not found");
        }


    }

     public static void viewProducts() {

        if (inven.isEmpty()) {
            System.out.println("Inventory is empty!");
            return;
        }

        System.out.println("Inventory Products:");

        for (Product p : inven.values()) {
            System.out.println(p);
        }
    }
    

           public static void main(String[] args) {

        while(true)
        {


            System.out.println("\n===== Inventory Menu =====");
            System.out.println("1. Add Product");
            System.out.println("2. Update Quantity");
            System.out.println("3. Remove Product");
            System.out.println("4. View Products");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");

            int choice=sc.nextInt();
             
            switch (choice) {
                case 1:
                    addProduct();
                    break;

                case 2:
                    updateQuantity();
                    break;

                case 3:
                    removeProduct();
                    break;
                case 4: 
                    viewProducts();
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }

            

        }
}
}