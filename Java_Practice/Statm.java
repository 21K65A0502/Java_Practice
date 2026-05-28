class Demo {
    static String name;   // Made static
    int price;
    String brand;

    // Constructor
    public Demo() {
        brand = " ";
        price = 2584;
        System.out.println("In constructor");
    }

    // Static block
    static {
        name = "Mobile";
        System.out.println("In static block");
    }

    public void show() {
        System.out.println(brand + " : " + price + " : " + name);
    }

    public static String getName() {
        return name;
    }

    public static void setName(String name) {
        Demo.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }
}

public class Statm {
    public static void main(String[] args) {
        Demo d = new Demo();

        d.name = "Vardhan";  // static variable (shared)
        d.price = 200;
        d.brand = "Mobile";

        d.show();
    }
}