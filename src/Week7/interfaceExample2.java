package Week7;

interface Payment{
    void Pay();
}

class UPI implements Payment{
    @Override
    public void Pay() {
        System.out.println("UPI payment");
    }
}

class Cash implements Payment{
    @Override
    public void Pay() {
        System.out.println("Cash payment");
    }
}

public class interfaceExample2 {
    public static void main(String[] args) {
        Payment obj1 = new UPI();
        Payment obj2 = new Cash();

        obj1.Pay();
        obj2.Pay();
    }
}
