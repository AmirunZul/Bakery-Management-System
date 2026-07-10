import java.util.List;

public class ReportGenerator 
{

    public static void generateSalesReport(List<Order> orders) 
    {
        System.out.println("Sales Report:");
        for (Order order : orders) 
        {
            System.out.println(order);
        }
    }

    public static void generateInventoryReport(List<BakeryItem> inventory) 
    {
        System.out.println("Inventory Report:");
        for (BakeryItem item : inventory) 
        {
            System.out.println(item);
        }
    }

    public static void generateCustomerReport(List<Customer> customers) 
    {
        System.out.println("Customer Report:");
        for (Customer customer : customers) 
        {
            System.out.println(customer);
        }
    } // end of public static void generateCustomerReport
} // end of public class ReportGenerator
