package velocite;

import java.time.*;
import java.util.*;

/* Classe manuelle. Creee une seule fois par le generateur, puis modifiee par vous. */
public class Velo extends VeloBase {

    @Override
    protected boolean peutEtreDeverrouille(Usager usager) {
        return usager.peutLouer();
    }

    @Override
    protected boolean borneLibre(Borne borne) {
        return borne.estLibre();
    }

    @Override
    protected void garer(Borne borne) {
        borne.setVelo(this);
    }
}
