import java.util.ArrayList;
import java.util.List;
import java.text.DecimalFormat;

public class Order 
{
    DecimalFormat df = new DecimalFormat ("#.00"); //DecimalFormat
    private List<BakeryItem> items = new ArrayList<>(); // items is a list of BakeryItem objects and it is initialized as an empty ArrayList.   
    private String status;
    private boolean isTakeAway;

    public Order() 
    {
        this.status = "Pending"; //will default it as Pending Order unless we Ugpdate Status.
    }

    public void addItem(BakeryItem item) 
    {
        items.add(item);
    }

    public double calculateTotal() 
    {
        double total = 0;
        for (BakeryItem item : items) 
        {
            total += item.getPrice() * item.getQuantity(); //calculating total
        }
        return total;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    public List<BakeryItem> getItems() 
    {
        return items;
    }

    public boolean isTakeAway() 
    {
        return isTakeAway;
    }

    public void setTakeAway(boolean takeAway) 
    {
        isTakeAway = takeAway;
    }


    public String toString() 
    {
        String orderDetails = "Order{status='" + status + "', takeAway=" + isTakeAway + ", items=[";
        for (BakeryItem item : items) 
        {
            orderDetails += "\n  " + item.getName() + ", quantity=" + item.getQuantity() + ", price=RM" + df.format(item.getPrice());
        }
        orderDetails += "\n], total=RM" + df.format(calculateTotal()) + "}";
        return orderDetails;
    }

    
} // end of public class Order

