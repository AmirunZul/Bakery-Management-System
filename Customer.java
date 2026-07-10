import java.util.ArrayList;
import java.util.List;

public class Customer 
{
    private String name;
    private String contact;
    private List<Order> orderHistory = new ArrayList<>(); //orderHistory is a list of Order and it is initialized as an empty ArrayList.

    public Customer(String name, String contact) 
    {
        this.name = name;
        this.contact = contact;
    }

    public void addOrder(Order order) 
    {
        orderHistory.add(order);
    }

    public List<Order> getOrderHistory() 
    {
        return orderHistory;
    }

    public String getName() 
    {
        return name;
    }

    public String getContact() 
    {
        return contact;
    }


    public String toString() 
    {
        return "Customer{" +"name='" + name + '\'' +", contact='" + contact + '\'' +", orderHistory=" + orderHistory +'}';
    }
    
} // end of public class Customer
