import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.Scanner; 

public class BakeryManagementSystem 
{
    private List<BakeryItem> inventory = new ArrayList<>(); // inventory is a list of BakeryItem objects and it is initialized as an empty ArrayList.
    private List<Order> orders = new ArrayList<>(); //  orders is a list of Order objects and it is initializd as an empty ArrayList.
    private List<Customer> customers = new ArrayList<>(); // customers is a list of Customer and it is initialized as an emtpy ArrayList.

    public BakeryManagementSystem() 
    {
        initializeInventory();
    }

    private void initializeInventory() 
    {
        inventory.add(new BakeryItem("Croissant", 2.50, 10));
        inventory.add(new BakeryItem("Cupcakes", 3.00, 10));
        inventory.add(new BakeryItem("Chocolate Chip Cookies", 1.50, 10));
        inventory.add(new BakeryItem("Scones", 2.75, 10));
    }

    
    public void addItem(BakeryItem item) 
    {
        inventory.add(item);
    }

    public void updateItem(String name, double price, int quantity) 
    {
        for (BakeryItem item : inventory) 
        {
            if (item.getName().equalsIgnoreCase(name)) 
            {
                item.setPrice(price);
                item.setQuantity(quantity);
                return;
            } // end of if statement
        } // end of for loop
    } // end of public void updateItem

    public void removeItem(String name) //Removing items using Iterator Method.
    {
        Iterator<BakeryItem> iterator = inventory.iterator();
        while (iterator.hasNext()) 
        {
            BakeryItem item = iterator.next();
            if (item.getName().equalsIgnoreCase(name)) 
            {
                iterator.remove();
            }
        }
    }

    public void placeOrder(Order order) 
    {
        for (BakeryItem orderItem : order.getItems()) 
        {
            for (BakeryItem inventoryItem : inventory) 
            {
                if (inventoryItem.getName().equalsIgnoreCase(orderItem.getName())) 
                {
                    int newQuantity = inventoryItem.getQuantity() - orderItem.getQuantity();
                    if (newQuantity >= 0) 
                    {
                        inventoryItem.setQuantity(newQuantity);
                    } 
                    else 
                    {
                        System.out.println("Not enough stock for " + orderItem.getName());
                    }
                    break;
                }
            }
        }
        orders.add(order);
    }

    public void updateOrderStatus(int orderId, String status) 
    {
        if (orderId >= 0 && orderId < orders.size()) //
        {
            orders.get(orderId).setStatus(status);
        } 
        else 
        {
            System.out.println("Invalid order ID.");
        }
    }

    public void printInventory() 
    {
        for (BakeryItem item : inventory) 
        {
            System.out.println(item);
        }
    }

    public void printOrders() 
    {
        for (int i = 0; i < orders.size(); i++) 
        {
            System.out.println("Order ID: " + i + " - " + orders.get(i));
        }
    }

    public void printCustomers() 
    {
        for (Customer customer : customers) 
        {
            System.out.println(customer);
        }
    }

    public void addCustomer(Customer customer) 
    {
        customers.add(customer);
    }

    public static void main(String[] args) //main
    {
        BakeryManagementSystem system = new BakeryManagementSystem();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1. Add Bakery Item");
            System.out.println("2. Update Bakery Item");
            System.out.println("3. Remove Bakery Item");
            System.out.println("4. Add Customer");
            System.out.println("5. Place Order");
            System.out.println("6. Print Inventory");
            System.out.println("7. Print Orders");
            System.out.println("8. Print Customers");
            System.out.println("9. Update Order Status");
            System.out.println("10. Generate Reports");
            System.out.println("11. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();  // goes on to a new line after input

            switch (choice) { // switch case for choices
                case 1:
                    System.out.print("Enter item name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter item price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter item quantity: ");
                    int quantity = sc.nextInt();
                    system.addItem(new BakeryItem(name, price, quantity));
                    break;
                case 2:
                    System.out.print("Enter item name to update: ");
                    name = sc.nextLine();
                    System.out.print("Enter new price: ");
                    price = sc.nextDouble();
                    System.out.print("Enter new quantity: ");
                    quantity = sc.nextInt();
                    system.updateItem(name, price, quantity);
                    break;
                case 3:
                    System.out.print("Enter item name to remove: ");
                    name = sc.nextLine();
                    system.removeItem(name);
                    break;
                case 4:
                    System.out.print("Enter customer name: ");
                    String customerName = sc.nextLine();
                    System.out.print("Enter customer contact: ");
                    String contact = sc.nextLine();
                    system.addCustomer(new Customer(customerName, contact));
                    break;
                case 5:
                    Order order = new Order();
                    System.out.print("Is this a take-away order? (yes/no): ");
                    String takeAwayResponse = sc.nextLine();
                    if (takeAwayResponse.equalsIgnoreCase("yes")) 
                    {
                        order.setTakeAway(true);
                    } 
                    else 
                    {
                        order.setTakeAway(false);
                    }
                    while (true) 
                    {
                        System.out.print("Enter item name to add to order (or type 'done' to finish): ");
                        String orderItemName = sc.nextLine();
                        if (orderItemName.equalsIgnoreCase("done")) 
                        {
                            break;
                        }
                        System.out.print("Enter quantity: ");
                        int orderItemQuantity = sc.nextInt();
                        sc.nextLine();  // makes a new line for the input
                        for (BakeryItem item : system.inventory) 
                        {
                            if (item.getName().equalsIgnoreCase(orderItemName)) 
                            {
                                BakeryItem orderItem = new BakeryItem(item.getName(), item.getPrice(), orderItemQuantity);
                                order.addItem(orderItem);
                                break;
                            }
                        }
                    }
                    system.placeOrder(order);
                    break;
                case 6:
                    system.printInventory();
                    break;
                case 7:
                    system.printOrders();
                    break;
                case 8:
                    system.printCustomers();
                    break;
                case 9:
                    System.out.print("Enter order ID to update status: ");
                    int orderId = sc.nextInt();
                    sc.nextLine();  // makes a new line after input
                    System.out.print("Enter new status (Pending, In Progress, Completed): ");
                    String status = sc.nextLine();
                    system.updateOrderStatus(orderId, status);
                    break;
                case 10:
                    System.out.println("Generating reports...");
                    ReportGenerator.generateSalesReport(system.orders);
                    ReportGenerator.generateInventoryReport(system.inventory);
                    ReportGenerator.generateCustomerReport(system.customers);
                    break;
                case 11:
                    System.exit(0); //terminates the program
            } // end of switch case
        } // end of while statement
    } // end of main
} // end of public class BakeryManagementSystem


/* REFERENCES LIST */

/*****************************
*    Title: Iterator Method
*    Author: w3schools
*    Date: n.d.
*    Availability: https://www.w3schools.com/java/java_iterator.asp
*
*****************************/

/*****************************
*    Title: equalsIgnoreCase Method
*    Author: w3schools
*    Date: n.d.
*    Availability: https://www.w3schools.com/java/ref_string_equalsignorecase.asp
*
*****************************/



