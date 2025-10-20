package Models;

import java.util.List;

public class Dish {
    private String Name ;
    private  double Price;
    private int Id;

    public String  getName()
    {
        return Name;
    }
    public void setName(String Name)
    {
        this.Name = Name;
    }

    public double getPrice() {
        return Price;
    }

    public void setPrice(double price) {
        Price = price;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }


    public List<Dish> getDishes()
    {
         return List.of();
    }
}
