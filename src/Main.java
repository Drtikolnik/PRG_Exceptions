import java.util.InputMismatchException;
import java.util.*;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        int velikost = 0;

        for (;;){
            try {
                System.out.println("ZADEJ VELIKOST POLE");
                velikost = sc.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.err.println("CHYBA! INPUT NENÍ ČÍSLO! - " + e.getMessage());
            } catch (Exception e) {
                System.err.println("CHYBA! - " + e.getMessage());
            }
            sc.nextLine();
        }

//-----
        int[] cisla = new int[velikost];
        for (int i = 0; i < velikost; i++) {
            cisla[i] = i+1;
        }

//-----
        int jakyIndex = 0;
        for (;;){
            try {
                System.out.println("KOLIKÁTÉ ČÍSLO CHCEŠ ZOBRAZIT?");
                jakyIndex = sc.nextInt();
                System.out.println(cisla[jakyIndex-1]);
                break;
            } catch (ArrayIndexOutOfBoundsException e) {
                System.err.println("CHYBA! ČÍSLO JE MIMO POLE! - " + e.getMessage());
            } catch (InputMismatchException e) {
                System.err.println("CHYBA! INPUT NENÍ ČÍSLO! - " + e.getMessage());
            } catch (Exception e) {
                System.err.println("CHYBA! - " + e.getMessage());
            }
            sc.nextLine();
        }











    }
}