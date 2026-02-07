package formatif01.fomatif01Etu.animaux;

import java.util.Arrays;
import java.util.Objects;

public class Crocodile {
    //constantes

    private static final double EPSILON = 0.0000001;
    private static final int TAILLE_DENT_MAX = 10;
    private static final int TAILLE_DENT_MIN = 1;
    public static final int NBRE_DENTS_DEFAUT = 100;
    public static final int NBRE_DENTS_MIN = 0;
    public static final int NBRE_DENTS_MAX = 200;
    public static final String ESPECE_DEFAUT = "crocodile";
    public static final double TAILLE_DEFAUT = 1.01;
    public static final double TAILLE_MIN = 0.999;
    public static final double TAILLE_MAX = 5.00001;
    public static final int NOMBRE_REPAS_DEFAUT = 0;
    public static final double SEUIL_DE_VICTOIRE = 19.999999;
    private static final double FACTEUR_GAIN_TAILLE = 0.3;

    //attributs

    private int nombreDeDents;
    private String espece;
    private double taille;
    private int nombreDeRepas;
    private long identifiant = 0;
    private static long dernierCrocodile = 0;
    private int[] dents;

    //les mutateurs

    public void setNombreDeDents(int nombreDeDents) {
        assert valideNombreDents(nombreDeDents) : "nombre de dents doit être entre 0 et 100" + nombreDeDents;
        this.nombreDeDents = nombreDeDents;
    }

    public void setEspece(String espece) {
        this.espece = espece;
    }

    public void setTaille(double taille) {
        this.taille = taille;
    }


//les accesseurs


    public int getNombreDeDents() {
        return nombreDeDents;
    }

    public String getEspece() {
        return espece;
    }

    public double getTaille() {
        return taille;
    }

    public long getIdentifiant() {
        return identifiant;
    }


    // constructeur sans parametres
    public Crocodile() {
        this(NBRE_DENTS_DEFAUT, TAILLE_DEFAUT);
        espece = ESPECE_DEFAUT;
        nombreDeRepas = NOMBRE_REPAS_DEFAUT;
    }

    // constructeur avec parametres

    public Crocodile(int nombreDeDents, double ptaille) {
        assert valideNombreDents(nombreDeDents) : "nombre de dents doit être entre 0 et 100 : " + nombreDeDents;
        this.nombreDeDents = nombreDeDents;
        assert valideTaille(ptaille) : "Taille invalide";
        this.taille = ptaille;
        this.espece = ESPECE_DEFAUT;
        this.nombreDeRepas = NOMBRE_REPAS_DEFAUT;
        identifiant = dernierCrocodile++;
    }

    //Methode toString
    @Override
    public String toString() {
        return "Crocodile{" +
                "nombreDeDents=" + nombreDeDents +
                ", espece=" + espece +
                ", taille=" + taille +
                ", nombreDeRepas=" + nombreDeRepas +
                ", crocodile_" + identifiant +
                '}';
    }

    // methode equals
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Crocodile crocodile = (Crocodile) o;
        return nombreDeDents == crocodile.nombreDeDents && Double.compare(taille, crocodile.taille) == 0 && nombreDeRepas == crocodile.nombreDeRepas && identifiant == crocodile.identifiant && dernierCrocodile == crocodile.dernierCrocodile && Objects.equals(espece, crocodile.espece) && Objects.deepEquals(dents, crocodile.dents);
    }

    // methodes de validation

    public static boolean valideTaille(double ptaille) {
        return ptaille >= TAILLE_MIN && ptaille <= TAILLE_MAX;
    }

    public static boolean valideNombreDents(int nombreDeDents) {
        return nombreDeDents >= NBRE_DENTS_MIN && nombreDeDents <= NBRE_DENTS_MAX;
    }


    public static void reinitialiseCompteur() {
        dernierCrocodile = 0;
    }


}
