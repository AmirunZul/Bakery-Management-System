import java.text.DecimalFormat;

public class BakeryItem 
{
    DecimalFormat df = new DecimalFormat ("#.00"); // printing in 2.d.p
    private String name;
    private double price;
    private int quantity;
    

    public BakeryItem(String name, double price, int quantity) 
    {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Get and Set Methods
    public String getName() 
    {
        return name;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public double getPrice() 
    {
        return price;
    }

    public void setPrice(double price) 
    {
        this.price = price;
    }

    public int getQuantity() 
    {
        return quantity;
    }

    public void setQuantity(int quantity) 
    {
        this.quantity = quantity;
    }

    
    public String toString() //toString method
    {
        return "BakeryItem{" +"name='" + name + '\'' +", price=RM" + df.format(price) + ", quantity=" + quantity +'}';
    }
    
} // end of public class BakeryItem
