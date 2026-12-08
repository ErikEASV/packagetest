package packageA;

// for at vi kan bruge KlasseB er vi nødt til at importere den, da den findes i en anden package.
import packageB.KlasseB;

public class KlasseA {
    // setB bruges kun indenfor packageA, derfor kan vi klare os uden "public"
    public void setB(KlasseB o) {
        System.out.println("Objekt af KLasseA");
        o.setB(5, this);
    }
}
