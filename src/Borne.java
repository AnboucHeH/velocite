package velocite;

import java.time.*;
import java.util.*;

/* Classe manuelle. Creee une seule fois par le generateur, puis modifiee par vous. */
public class Borne extends BorneBase {

    @Override
    public boolean estLibre() {
        return getVelo() == null;
    }
}
