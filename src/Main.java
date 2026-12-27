public class Main {
    public static void main(String[] args){
        PhoneShop shop =new PhoneShop(5);
        Smartphone p1= new Smartphone("iPhone 17", 500000.0, 3);
        Smartphone p2= new Smartphone("iPhone 11", 350000.0);

        shop.add(p1);
        shop.add(p2);

        System.out.println("All phones in shop:");
        shop.printAll();

        p1.applyDiscount(10);
        System.out.println("After 10% discount on p1: " + p1);

        System.out.println("Sold p2: "+ p2.sellOne());
        System.out.println("Available phones count: " + shop.countAvailable());
        System.out.println("Average price: " + shop.averagePrice());
        System.out.println("Find ID " + p1.getId() + ": " + shop.findById(p1.getId()));
        System.out.println("Removed ID " + p2.getId() + ": " + shop.removeById(p2.getId()));
        System.out.println("Phones after removing:");
        shop.printAll();

        p1.restock(2);
        p1.setModel("iPhone 17 Pro");
        p1.setPrice(550000.0);
        p1.setStock(4);
        System.out.println("Updated: " + p1.getModel() + ", price " + p1.getPrice()
                + ", stock " + p1.getStock() + ", available " + p1.isAvailable());
        System.out.println("Phones in shop: " + shop.getCount());

        try {
            new Smartphone("", -500.0, 2);
        } catch (IllegalArgumentException error) {
            System.out.println("Rejected: " + error.getMessage());
        }
    }
}
