package velocite;

import java.time.*;
import java.util.*;

public abstract class UsagerBase {

    private String identifiant;
    public String getIdentifiant() { return identifiant; }
    public void setIdentifiant(String identifiant) { this.identifiant = identifiant; }

    private String nom;
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    private String email;
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    private Abonnement abonnement;  // 0..1
    public Abonnement getAbonnement() { return abonnement; }
    public void setAbonnement(Abonnement abonnement) { this.abonnement = abonnement; }

    private final List<Location> locations = new ArrayList<>();  // 0..*
    public List<Location> getLocations() { return locations; }

    public abstract boolean peutLouer();
    public abstract boolean aLocationEnCours();
}
