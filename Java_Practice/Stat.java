class Demo{
    static String name;
    int age;
    String brand;

    public void show()
    {
        System.out.println(name+":"+age+":"+brand);
    }
}
public class Stat {
    public static void main(String[] args) {
        Demo obj=new Demo();
        
        obj.age=23;
        obj.brand="Puma";
        obj.name="Govardhan";
        obj.show();
    }
}
