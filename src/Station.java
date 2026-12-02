package velocite;

import java.time.*;
import java.util.*;

/* Classe manuelle. Creee une seule fois par le generateur, puis modifiee par vous. */
public class Station extends StationBase {

    @Override
    public int bornesLibres() {
        int n = 0;
        for (Borne b : getBornes()) {
            if (b.estLibre()) {
                n++;
            }
        }
        return n;
    }

    private Borne trouverBorne(int numero) {
        for (Borne b : getBornes()) {
            if (b.getNumero() == numero) return b;
        }
        throw new IllegalArgumentException("Borne inconnue : " + numero);
    }

    @Override
    public Location louer(Usager usager, int numeroBorne) {
        Borne borne = trouverBorne(numeroBorne);
        Velo velo = borne.getVelo();
        velo.deverrouiller(usager);
        borne.setVelo(null);
        Location location = new Location();
        location.setUsager(usager);
        location.setVelo(velo);
        location.setDepart(this);
        location.setDebut(LocalDateTime.now());
        usager.getLocations().add(location);
        return location;
    }

    @Override
    public void restituer(Location location, int numeroBorne) {
        Borne borne = trouverBorne(numeroBorne);
        location.getVelo().restituer(borne);
        location.setFin(LocalDateTime.now());
        location.setArrivee(this);
        location.setCout(location.calculerCout());
    }
}
