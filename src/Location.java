package velocite;

import java.time.*;
import java.util.*;

/* Classe manuelle. Creee une seule fois par le generateur, puis modifiee par vous. */
public class Location extends LocationBase {

    @Override
    public int dureeMinutes() {
        return (int) Duration.between(getDebut(), getFin()).toMinutes();
    }

    @Override
    public double calculerCout() {
        int tranches = (dureeMinutes() + 29) / 30;
        double cout = tranches;
        if (getUsager().getAbonnement().getType() != TypeAbonnement.OCCASIONNEL && tranches > 0) {
            cout = cout - 1;
        }
        if (getVelo() instanceof VeloElectrique) {
            cout = cout + 0.5 * tranches;
        }
        return cout;
    }
}
