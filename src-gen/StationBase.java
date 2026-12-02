package velocite;

import java.time.*;
import java.util.*;

public abstract class StationBase {

    private String nom;
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    private String adresse;
    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    private double latitude;
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    private double longitude;
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    private final List<Borne> bornes = new ArrayList<>();  // 1..40
    public List<Borne> getBornes() { return bornes; }

    public abstract int bornesLibres();
    public abstract Location louer(Usager usager, int numeroBorne);
    public abstract void restituer(Location location, int numeroBorne);
}
