Faza 1 – Nxehu me operatorë aritmetikë (≈ 20 min)
public class OperatorWarmup {
    public static void main(String[] args) {
        
        int a = 17, b = 5, c = 2;
        System.out.println("a + b = " + (a + b));  
        System.out.println("a - b = " + (a - b));  
        System.out.println("a * b = " + (a * b));   
        System.out.println("a / b = " + (a / b));   
        System.out.println("a % b = " + (a % b)); 

        System.out.println("\nVlera fillestare e b: " + b); 
        System.out.println("b++ = " + (b++)); 
        System.out.println("Pas b++ → b = " + b);
        System.out.println("++b = " + (++b)); 
        System.out.println("Pas ++b → b = " + b); 
        System.out.println("--b = " + (--b)); 
        System.out.println("Pas --b → b = " + b);

        b = 5; 
        int r = b++ * c;
        System.out.println("\nShembull me b++:");
        System.out.println("para: b = 5, r = " + r); 
        System.out.println("pas: b = " + b);

        b = 5; 
        r = ++b * c; 
        System.out.println("\nShembull me ++b:");
        System.out.println("para: b = 5, r = " + r); 
        System.out.println("pas: b = " + b); 
    }
}
