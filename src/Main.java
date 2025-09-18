import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        System.out.println("ZADEJ VELIKOST POLE");
        int velikost = sc.nextInt();
        sc.nextLine();

        int[] cisla = new int[velikost];

        for (int i = 0; i < velikost; i++) {
            cisla[i] = i+1;
        }



        try {
            System.out.println("KOLIKÁTÉ ČÍSLO CHCEŠ ZOBRAZIT?");
            int jakyIndex = sc.nextInt();
            sc.nextLine();

            System.out.println(cisla[jakyIndex-1]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("Zadané číslo je mimo pole");
        } catch (Exception e) {
            System.out.println("CHYBA! ");
            e.getMessage();
        }

    }
}