class Music{
    public void PlayMusic()
    {
        System.out.println("Play Music....");
    }
    public String Amount(int cost)
    {
        if(cost >=10)
            return "Pen";
        else
            return "Nothing";
    }
}

public class DemoO{
    public static void main(String args[])
    {
        Music m=new Music();
        m.PlayMusic();
        String str= m.Amount(2);
        System.out.println(str);
    }
}