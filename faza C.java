Faza 3 – Precedenca & kllapat (≈ 25 min)

public class PrecedenceDemo {
    public static void main(String[] args) {
        
        int r1 = 10 + 2 * 5 - 6 / 3;
      
        System.out.println("r1 = " + r1); // 18

        int r2 = ((10 + 2) * (5 - 6)) / 3;
        System.out.println("r2 = " + r2); // -4
        int x = 3;
        int y = x++ + ++x;

        System.out.println("x = " + x); // 5
        System.out.println("y = " + y); // 8

        int ndarjeInt = 5 / 2;    
        double ndarjeDouble = 5 / 2.0; 
        System.out.println("5 / 2 (int) = " + ndarjeInt);
        System.out.println("5 / 2.0 (double) = " + ndarjeDouble);
    }
}