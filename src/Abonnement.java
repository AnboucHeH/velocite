package velocite;

import java.time.*;
import java.util.*;

/* Classe manuelle. Creee une seule fois par le generateur, puis modifiee par vous. */
public class Abonnement extends AbonnementBase {

    @Override
    public boolean estValide(LocalDate date) {
        return !date.isBefore(getDebut()) && !date.isAfter(getFin());
    }
}
