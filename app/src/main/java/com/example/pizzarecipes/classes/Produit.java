package com.example.pizzarecipes.classes;

public class Produit {
    // Compteur automatique pour générer des IDs uniques
    private static long COMPTEUR_ID = 1;

    private long id;
    private String nom;
    private double prix;
    private int photoRes;
    private String duree;
    private String ingredients;
    private String description;
    private String etapes;

    // Constructeur vide
    public Produit() {
        this.id = COMPTEUR_ID++;
    }

    // Constructeur avec tous les champs
    public Produit(String nom, double prix, int photoRes, String duree,
                   String ingredients, String description, String etapes) {
        this.id = COMPTEUR_ID++;
        this.nom = nom;
        this.prix = prix;
        this.photoRes = photoRes;
        this.duree = duree;
        this.ingredients = ingredients;
        this.description = description;
        this.etapes = etapes;
    }

    // Retourne true si le prix dépasse 15€
    public boolean isPremium() {
        return this.prix > 15.0;
    }

    // Getters
    public long getId() { return id; }
    public String getNom() { return nom; }
    public double getPrix() { return prix; }
    public int getPhotoRes() { return photoRes; }
    public String getDuree() { return duree; }
    public String getIngredients() { return ingredients; }
    public String getDescription() { return description; }
    public String getEtapes() { return etapes; }

    // Setters
    public void setNom(String nom) { this.nom = nom; }
    public void setPrix(double prix) { this.prix = prix; }
    public void setPhotoRes(int photoRes) { this.photoRes = photoRes; }
    public void setDuree(String duree) { this.duree = duree; }
    public void setIngredients(String ingredients) { this.ingredients = ingredients; }
    public void setDescription(String description) { this.description = description; }
    public void setEtapes(String etapes) { this.etapes = etapes; }

    @Override
    public String toString() {
        return "[" + id + "] " + nom + " — " + prix + " € (" + duree + ")";
    }
}