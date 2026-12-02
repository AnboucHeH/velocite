package velocite;

import java.time.*;
import java.util.*;

/* Classe manuelle. Creee une seule fois par le generateur, puis modifiee par vous. */
public class Usager extends UsagerBase {

    @Override
    public boolean peutLouer() {
        return getAbonnement() != null && getAbonnement().estValide(LocalDate.now()) && !aLocationEnCours();
    }

    @Override
    public boolean aLocationEnCours() {
        for (Location l : getLocations()) {
            if (l.getFin() == null) {
                return true;
            }
        }
        return false;
    }
}
