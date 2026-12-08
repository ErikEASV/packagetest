package packageB;
import packageA.KlasseA;
public class KlasseB {
    // brug af "private" har ingen indflydelse på packages, da de kun tillader adgang på klasseniveau.
    private int b;

    // setB-metoden skal kunne tilgås fra packageA, derfor er "public" nødvendig.
    public void setB(int bb, KlasseA objA) {
        System.out.println("Objekt af klasseB");
        b = bb;
        objA.setB(this);
    }
}
