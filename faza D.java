Faza 4 – Krahasimi i double me epsilon (≈ 25 min)

import java.util.Scanner;

public class DoubleCompare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Shkruaj tarifa teorike: ");
        double tarifaTeorike = sc.nextDouble();

        System.out.print("Shkruaj tarifa të llogaritur: ");
        double tarifaLlogaritur = sc.nextDouble();

        final double EPS = 0.0001;

        boolean baraziSakte = tarifaTeorike == tarifaLlogaritur;

        boolean baraziPerafert = Math.abs(tarifaTeorike - tarifaLlogaritur) < EPS;

        System.out.println("Barazi e saktë (==): " + baraziSakte);
        System.out.println("Barazi e përafërt (epsilon): " + baraziPerafert);

        System.out.println("\nPse? Sepse krahasimi me == nuk funksionon mirë me numra me presje dhjetore.");
        System.out.println("Përdorimi i EPS lejon tolerancë për gabime të vogla numerike.");
    }
}