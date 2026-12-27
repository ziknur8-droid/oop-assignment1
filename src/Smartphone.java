public class Smartphone {
    private static int nextId = 1;
    private final int id;

    private String model;
    private double price;
    private int stock;
    private boolean available;

    public Smartphone(String model, double price, int stock)
    {
        this.id=nextId++;
        setModel(model);
        setPrice(price);
        setStock(stock);
        this.available=this.stock>0;
    }
    public Smartphone(String model, double price) {this(model, price, 1);}
    public int getId(){return id;}
    public String getModel() {return model;}
    public double getPrice(){return price;}
    public int getStock(){return stock;}
    public boolean isAvailable(){return available;}

    public void setModel(String model)
    {
        if (model == null || model.trim().isEmpty())
        {
            throw new IllegalArgumentException("Name of model not must be empty");

        }
        this.model=model.trim();
    }
    public void setPrice(double price)
    {
        if (price <=0)
        {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.price=price;
    }
    public void setStock(int stock)
    {
        if (stock <0)
        {
            throw new IllegalArgumentException("Stock can not be negative");
        }
        this.stock=stock;
        this.available = this.stock >0;
    }

    public void applyDiscount(double percent) {
        if (percent<0 || percent> 90)
        {
            throw new IllegalArgumentException("Discount percent must be between 0 and 90");
        }
        this.price=this.price*(1.0 - percent / 100.0);
    }
    public boolean sellOne() {
        if (stock == 0)
        {
            return false;
        }
        setStock(stock - 1);
        return true;
    }
    public void restock (int amount)
        {
            if (amount <= 0) {
                throw new IllegalArgumentException("Restock amount must be positive");
            }
        stock += amount;
        available = true;
        }
    @Override
    public String toString() {
        return "Smartphone{id=" + id +
                ", model='" + model + '\'' +
                ", price=" + price +
                ", stock=" + stock +
                ", available=" + available +
                '}';
    }
}
