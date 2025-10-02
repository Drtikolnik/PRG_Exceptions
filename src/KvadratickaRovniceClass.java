import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class KvadratickaRovniceClass {
    Scanner sc = new Scanner(System.in);

    private double axx = 0;
    private double bx = 0;
    private double c = 0;
    private double D = 0;
    private double x1 = 0;
    private double x2 = 0;
    private double vysledek = 0;
    ArrayList x12 = new ArrayList();

    public KvadratickaRovniceClass() {
        System.out.println("ZADEJ ČÍSLO ax ***pwosím bez x jinak se to wozbije D:       dekwujuu :3");
        this.axx = sc.nextDouble();
        sc.nextLine();

        System.out.println("ZADEJ ČÍSLO bx ***pwosím bez x jinak se to wozbije D:       dekwujuu :3");
        this.bx = sc.nextDouble();
        sc.nextLine();

        System.out.println("ZADEJ ČÍSLO c :3");
        this.c = sc.nextDouble();
    }


//-----



    public double vypoctiPokudLinearni() throws Vyjimky{
        if (axx == 0) {
            if ((bx == 0) && (c == 0)) {
                throw new Vyjimky("Vše je rovno nule - Výsledek je nekonečno");
            } else if (bx == 0) {
                throw new Vyjimky("axx a bx jsou rovny nule - Rovnice nemá řešení");
            } else {
                vysledek = (bx * (-1) / c);
            }
        }
        return vysledek;
    }

    public void vypisVysledekLinearni() throws Vyjimky{
        System.out.println("Tato rovnice je lineární, výsledek je: " + vysledek);
    }



//-----



    public double vypoctiD() throws Vyjimky{
        D = ((bx * bx) - (4 * axx * c));
        if(D < 0){
            throw new Vyjimky("D je záporný - rovince nemá řešení");
        }
        return D;
    }

    public ArrayList vypoctiX(){
        x1 = (-bx + Math.sqrt(D)) / (2 * axx);
        x2 = (-bx - Math.sqrt(D)) / (2 * axx);
        x12.add(x1);
        x12.add(x2);
        return x12;
    }


    public void vypisX12() {
        System.out.println("x1 = " +x12.get(0));
        System.out.println("x2 = " +x12.get(1));

    }



//-----



    public void vyres_cheat() throws Vyjimky{
        if (axx == 0) {
            if ((bx == 0) && (c == 0)) {
                throw new Vyjimky("Vše je rovno nule - Výsledek je nekonečno");
            } else if (bx == 0) {
                throw new Vyjimky("axx a bx jsou rovny nule - Rovnice nemá řešení");
            } else {
                double vysledek = (bx * (-1) / c);
                System.out.println("Výsledek je: " + vysledek);
            }
        }

        else {
            D = ((bx * bx) - (4 * axx * c));
            if (D < 0) {
                throw new Vyjimky("D je záporný - rovince nemá řešení");
            } else {
                x1 = (-bx + Math.sqrt(D)) / (2 * axx);
                x2 = (-bx - Math.sqrt(D)) / (2 * axx);

                System.out.println("x1 = " + x1);
                System.out.println("x2 = " + x2);
            }
        }

    }










}
