class Calc {
    public int add(int n1, int n2) {
        return n1 + n2;
    }

    public int sub(int n1, int n2) {
        return n1 - n2;
    }
}

class AdvCalc extends Calc {
    public int div(int n1, int n2) {
        return n1 / n2;
    }

    public int mul(int n1, int n2) {
        return n1 * n2;
    }
}

class ReaCalc extends AdvCalc {
    public double mod(int n1, int n2) {
        return n1 % n2;
    }

    public int cap(int n1, int n2) {
        return n1 ^ n2;  // XOR operation
    }
}

public class Inh {
    public static void main(String[] args) {
        ReaCalc obj = new ReaCalc();
        int r1 = obj.sub(3, 5);
        int r2 = obj.sub(3, 5);
        int r3 = obj.mul(4, 4);
        int r4 = obj.div(5, 3);
        double r5 = obj.mod(6, 2);  // fixed type
        int r6 = obj.cap(7, 1);

        double results[]={r1, r2, r3, r4, r5, r6};

        for(int i=0;i < results.length;i++)
        {
            System.out.println(results[i]);
        }
    }
}