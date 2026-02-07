package tp_gen;

public class Produit {
    private long id;
    private String nom;
    private String marque;
    private double prix;
    private String description;
    private int nombreEnStock;

    public Produit(long id, String nom, String marque, double prix, String description, int nombreEnStock) {
        this.id = id;
        this.nom = nom;
        this.marque = marque;
        this.prix = prix;
        this.description = description;
        this.nombreEnStock = nombreEnStock;
    }

    // Getters
    public long getId() { return id; }
    
    @Override
    public String toString() {
        return "ID: " + id + " | Nom: " + nom + " | Marque: " + marque + 
               " | Prix: " + prix + " | Stock: " + nombreEnStock;
    }
}
