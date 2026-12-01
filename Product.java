public class Product
{
    private String name;
    private Integer price;

public Product(String name, Integer price) // created a constructor // basically the class 
{
    this.name = name; // these are the atributes 
    this.price = price; //   name is the parameter passed an dnow belonsg to this.anme that belongs to the product
}

public String getname()

{
    return name;
}
public Integer getprice()
{
    return price;
}
}