class Student {
    int age;
    Student (int a)
    {
        age=a;
    }
    void display()
    {
        System.out.println(age);
    }
}
public class Cons{
    public static void main(String[] args) {
        Student obj=new Student(23);
        obj.display();
    }
}
