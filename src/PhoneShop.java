public class PhoneShop {
    private Smartphone[] items;
    private int count;

    public PhoneShop(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must br positive");
        }
        this.items = new Smartphone[capacity];
        this.count = 0;
    }
    public void add(Smartphone item) {
        if (item == null)
        {
            throw new IllegalArgumentException("Smartphone must not be null");
        }
        if (count >= items.length) {
            throw new IllegalStateException("PhoneShop is full");
        }
        items[count] = item;
        count++;
    }
    public Smartphone findById(int id) {
        for (int i = 0; i< count; i++) {
            if (items[i].getId() == id) {
                return items[i];
            }
        }
        return null;
    }
    public boolean removeById(int id) {
        for (int i=0; i< count; i++) {
            if (items[i].getId() == id) {
                for (int j = i; j< count-1; j++) {
                    items[j] = items[j+1];
                }
                items[count- 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }
    public double averagePrice(){
        if(count==0){
            return 0.0;
        }
        double sum = 0.0;
        for (int i=0; i<count; i++){
            sum+=items[i].getPrice();
        }
        return sum/ count;
    }
    public int countAvailable() {
        int availableCount = 0;
        for (int i = 0; i < count; i++) {
            if (items[i].isAvailable()) {
                availableCount++;
            }
        }
        return availableCount;
    }

    public void printAll() {
        if (count == 0) {
            System.out.println("No smartphones.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(items[i]);
        }
    }

    public int getCount() {
        return count;
    }

}
