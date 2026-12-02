package velocite;

import static org.junit.jupiter.api.Assertions.*;
import java.time.*;
import org.junit.jupiter.api.Test;

class VeloElectriqueTest {
    @Test
    void batterieFaibleRefuse() {
        VeloElectrique v = new VeloElectrique();
        v.setNiveauBatterie(10);
        Station s = Fixtures.station(v);
        assertThrows(IllegalStateException.class, () -> s.louer(Fixtures.usagerValide(), 1));
        assertEquals(EtatVelo.DISPONIBLE, v.getEtat());
    }

    @Test
    void batterieSuffisanteAccepte() {
        VeloElectrique v = new VeloElectrique();
        v.setNiveauBatterie(80);
        Station s = Fixtures.station(v);
        s.louer(Fixtures.usagerValide(), 1);
        assertEquals(EtatVelo.LOUE, v.getEtat());
    }

    /** Bonus (R13), si la tarification a ete faite en seance 3. */
    @Test
    void bonusSupplementElectrique() {
        Location l = new Location();
        l.setUsager(Fixtures.usager(TypeAbonnement.MENSUEL, LocalDate.now().plusMonths(1)));
        l.setVelo(new VeloElectrique());
        LocalDateTime t0 = LocalDateTime.of(2026, 3, 1, 10, 0);
        l.setDebut(t0);
        l.setFin(t0.plusMinutes(45));
        assertEquals(2.0, l.calculerCout(), 1e-9);   // 1 tranche payante + 2 x 0,50
    }
}
