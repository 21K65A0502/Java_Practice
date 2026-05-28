class Logical
{
    public static void main(String args[]){
        int a=10;
        byte b=12;

        //AND Operation    
        boolean result = a < b && b > a;
        System.out.println(result);

        //OR Operation
        boolean res= a < b || b > a || b == a;
        System.out.println(res);

        //NOT Operation
        boolean result1 = a < b;
        System.out.println(!result1);
    }
}