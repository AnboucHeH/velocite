package velocite;

import java.time.*;
import java.util.*;

/* Classe manuelle. Creee une seule fois par le generateur, puis modifiee par vous. */
public class VeloElectrique extends VeloElectriqueBase {

    @Override
    protected boolean peutEtreDeverrouille(Usager usager) {
        return super.peutEtreDeverrouille(usager) && getNiveauBatterie() >= 20;
    }
}
