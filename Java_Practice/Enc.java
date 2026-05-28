class Demo {
    private int age = 23;
    private String name = "Govardhan";

    public int getage() {
        return age;
    }

    public String getname() {
        return name;
    }

    public void setname(String n) {
        name = n;
    }

    public void setage(int a) {
        age = a;
    }
}

public class Enc {
    public static void main(String args[]) {
        Demo obj = new Demo();

        // Before update
        System.out.println(obj.getname() + ":" + obj.getage());

        // Update values
        obj.setname("Babu");
        obj.setage(25);

        // After update
        System.out.println(obj.getname() + ":" + obj.getage());
    }
}