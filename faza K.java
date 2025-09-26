Faza 5 – Mini-aplikacioni “Tarifa mujore” (≈ 40 min)

import java.util.Scanner;

public class MonthlyFare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Shkruaj numrin e ditëve të punës: ");
        int ditePune = sc.nextInt();

        System.out.print("Shkruaj çmimin ditor: ");
        double cmimDitor = sc.nextDouble();

        System.out.print("A është nxënës? (true/false): ");
        boolean eshteNxenes = sc.nextBoolean();

        System.out.print("Shkruaj distancën në km: ");
        int distanceKm = sc.nextInt();

        double tarifaBaze = ditePune * cmimDitor;
        System.out.println("Tarifa bazë: " + tarifaBaze);

        double pasZbritjesNxenes = eshteNxenes ? tarifaBaze * 0.9 : tarifaBaze;
        System.out.println("Pas zbritjes nxënësi (nëse aplikohet): " + pasZbritjesNxenes);

        double pasShtesesDistance = (distanceKm > 10) ? pasZbritjesNxenes * 1.05 : pasZbritjesNxenes;
        System.out.println("Pas shtesës distancë (" + distanceKm + " km): " + pasShtesesDistance);

        double pasKuponit = (ditePune >= 22 && !eshteNxenes) ? pasShtesesDistance - 200 : pasShtesesDistance;
        if (pasKuponit < 0) pasKuponit = 0;
        System.out.println("Pas kuponit besnikëri: " + Math.round(pasKuponit));

        int totaliLek = (int) Math.round(pasKuponit);
        System.out.println("Totali (lek): " + totaliLek);
    }
}