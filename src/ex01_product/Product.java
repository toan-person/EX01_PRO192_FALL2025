
package ex01_product;
public class Product {
        private String id;
    private String name;
    private double price;
    private double discount;

    public Product(String id, String name, double price, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }
    
    public double getFinalPrice(){
        return price -(price * discount/100);
    }
    
    public static void storeInfo(){
        System.out.println("Cua hang FunnyCode – FPT University");
    }
    public static void main(String[] args) {
    }
    
    public void displayInfo(){
        System.out.println("--Thong tin san pham--");
        System.out.println("Ma: " + id);
        System.out.println("Ten: " + name);
        System.out.printf("Giá gốc: %.0f%n", price);
        System.out.printf("Giảm giá: %.0f%%%n", discount);
        System.out.printf("Giá sau giảm: %.1f%n", getFinalPrice());
    }
}
