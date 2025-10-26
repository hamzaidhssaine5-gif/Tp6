package com.example.tp;

public class Forme {
    protected String couleur;

    public Forme(String couleur) {
        this.couleur = couleur;
    }

    public void dessiner() {
        System.out.println("Dessiner une forme de couleur " + couleur);
    }

    // Méthode aire générique (0 pour Forme)
    public double aire() {
        return 0;
    }
}
