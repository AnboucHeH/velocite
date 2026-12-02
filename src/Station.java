package velocite;

import java.time.*;
import java.util.*;

public class Station {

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

    public int bornesLibres() {
        int n = 0;
        for (Borne b : bornes) {
            if (b.estLibre()) {
                n++;
            }
        }
        return n;
    }

    private Borne trouverBorne(int numero) {
        for (Borne b : getBornes()) {
            if (b.getNumero() == numero) return b;
        }
        throw new IllegalArgumentException("Borne inconnue : " + numero);
    }

    public Location louer(Usager usager, int numeroBorne) {
        Borne borne = trouverBorne(numeroBorne);
        Velo velo = borne.getVelo();
        velo.deverrouiller(usager);
        borne.setVelo(null);
        Location location = new Location();
        location.setUsager(usager);
        location.setVelo(velo);
        location.setDepart(this);
        location.setDebut(LocalDateTime.now());
        usager.getLocations().add(location);
        return location;
    }

    public void restituer(Location location, int numeroBorne) {
        Borne borne = trouverBorne(numeroBorne);
        location.getVelo().restituer(borne);
        location.setFin(LocalDateTime.now());
        location.setArrivee(this);
        location.setCout(location.calculerCout());
    }

}
