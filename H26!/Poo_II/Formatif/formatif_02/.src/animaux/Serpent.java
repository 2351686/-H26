package formatif01.fomatif01Etu.animaux;

import java.util.Arrays;
import java.util.Objects;

public class Serpent {
    //constantes

    private static final double EPSILON = 0.0000001;
    private static final int TAILLE_DENT_MAX = 10;
    private static final int TAILLE_DENT_MIN = 1;

    public static final double LONGUEUR_DEFAUT = 1;
    public static final double LONGUEUR_MIN = 0.5;
    public static final double LONGUEUR_MAX = 10;

    public static final String ESPECE_DEFAUT = "crocodile";
    public static final double TAILLE_DEFAUT = 1.01;
    public static final double TAILLE_MIN = 0.999;
    public static final double TAILLE_MAX = 5.00001;
    public static final int NOMBRE_REPAS_DEFAUT = 0;
    public static final double SEUIL_DE_VICTOIRE = 19.999999;
    private static final double FACTEUR_GAIN_TAILLE = 0.3;

    //attributs

    private double longueur;
    private String espece;
    private double taille;
    private int nombreDeRepas;
    private long identifiant = 0;
    private static long dernierCrocodile = 0;
    private int[] dents;

    //les mutateurs


    public void setLongueur(double longueur) {
        assert validerLongueur(longueur) : "La longueur doit être entre 0.5 et 10 m";
        this.longueur = longueur;
    }

    public void setEspece(String espece) {
        this.espece = espece;
    }

    public void setTaille(double taille) {
        this.taille = taille;
    }


//les accesseurs

    public double getLongueur() {
        return longueur;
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
    public Serpent() {
        this(LONGUEUR_DEFAUT, TAILLE_DEFAUT);
        espece = ESPECE_DEFAUT;
        nombreDeRepas = NOMBRE_REPAS_DEFAUT;
    }

    // constructeur avec parametres

    public Serpent(double longueur, double ptaille) {
        assert validerLongueur(longueur) : "Veuillez mettre une valeur valide";
        this.longueur = longueur;
        assert valideTaille(ptaille) : "Veuillez mettre une taille valide ";
        this.taille = ptaille;
        this.espece = ESPECE_DEFAUT;
        this.nombreDeRepas = NOMBRE_REPAS_DEFAUT;
        identifiant = dernierCrocodile++;
    }

    //Methode toString
    @Override
    public String toString() {
        return "Crocodile{" +
                "longueur=" + longueur +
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
        Serpent serpent = (Serpent) o;
        return Double.compare(longueur, serpent.longueur) == 0 && Double.compare(taille, serpent.taille) == 0 && nombreDeRepas == serpent.nombreDeRepas && identifiant == serpent.identifiant && Objects.equals(espece, serpent.espece) && Objects.deepEquals(dents, serpent.dents);
    }

    @Override
    public int hashCode() {
        return Objects.hash(longueur, espece, taille, nombreDeRepas, identifiant, Arrays.hashCode(dents));
    }

    // methodes de validation

    public static boolean valideTaille(double ptaille) {
        return ptaille >= TAILLE_MIN && ptaille <= TAILLE_MAX;
    }

    public static boolean validerLongueur(double longueur) {
        return longueur >= LONGUEUR_MIN && longueur <= LONGUEUR_MAX;
    }


    public static void reinitialiseCompteur() {
        dernierCrocodile = 0;
    }


}
