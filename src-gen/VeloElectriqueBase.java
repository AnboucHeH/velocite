package velocite;

import java.time.*;
import java.util.*;

public abstract class VeloElectriqueBase extends Velo {

    private int niveauBatterie;
    public int getNiveauBatterie() { return niveauBatterie; }
    public void setNiveauBatterie(int niveauBatterie) { this.niveauBatterie = niveauBatterie; }

}
