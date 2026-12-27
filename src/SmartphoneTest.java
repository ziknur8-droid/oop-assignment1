public class SmartphoneTest {
    public static void main(String[]args){
        Smartphone ph1 = new Smartphone("iPhone 15", 400000, 4);
        check("price is saved", ph1.getPrice()== 400000);

        ph1.applyDiscount(25);
        check("25% discount works", ph1.getPrice()==300000);
        check("sellOne reduces stock", ph1.sellOne() && ph1.getStock() == 3);

        Smartphone ph2 = new Smartphone("Samsung Galaxy S24", 350000, 0);
        check("stock 0 is not available", !ph2.isAvailable());

        PhoneShop shop = new PhoneShop(2);
        check("empty shop average is 0", shop.averagePrice() == 0);

        shop.add(ph1);
        shop.add(ph2);
        try {
            shop.add(ph1);
            check("full shop is rejected", false);
        } catch (IllegalStateException error) {
            check("full shop is rejected", true);
        }

        try {
            new Smartphone("Vivo 5", -10, 1);
            check("negative price is rejected", false);
        } catch (IllegalArgumentException error) {
            check("negative price is rejected", true);
        }
        try {
            ph1.applyDiscount(120);
            check("120% discount is rejected", false);
        } catch (IllegalArgumentException error) {
            check("120% discount is rejected", true);
        }
    }
    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: ":"FAIL: ") + name);
    }
}
