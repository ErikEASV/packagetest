//
// Eksempel på brug af private, public og ingenting i forbindelse med pakker.


package packageA;

// Vi skal bruge KlasseB, der findes i en anden package.
import packageB.KlasseB;

public class Main {
    public static void main(String[] args) {

        System.out.println("Main i packageA");

        KlasseA objA = new KlasseA();
        KlasseB objB = new KlasseB();
        objA.setB(objB);
    }
}