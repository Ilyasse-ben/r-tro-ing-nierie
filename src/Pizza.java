import java.util.*;

public abstract class Pizza {
    String nom;
    Sauce sauce;
    Legume legume[];
    Fromage fromage;
    Poivrons poivrons;
    Moules moules;

    public abstract void preparer();

    public void cuire() {
        System.out.println("Cuisson 25 minutes à 180°");
    }

    public void couper() {
        System.out.println("Découpage en parts triangulaires");
    }

    public void emballer() {
        System.out.println("Emballage dans une boite officielle");
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public String toString() {
        // code qui affiche la pizza
        return "Pizza: " + nom;
    }
}
