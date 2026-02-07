package formatif01.fomatif01Etu.milieu;


import formatif01.fomatif01Etu.animaux.Crocodile;

import java.util.ArrayList;

public class RiviereCrocodile {

    public final static int NOMBRE_CROCODILE_MIN = 2;
    public final static int NOMBRE_CROCODILE_MAX = 10;


    // private Crocodile[] crocodiles;
    private ArrayList<Crocodile> crocodiles;


    public  RiviereCrocodile(int nombreCrocodiles) {
        assert nombreCrocodiles >= NOMBRE_CROCODILE_MIN : "Nombre inférieur à " + NOMBRE_CROCODILE_MIN;
        assert nombreCrocodiles <= NOMBRE_CROCODILE_MAX : "Nombre supérieur à " + NOMBRE_CROCODILE_MAX;

        // crocodiles = new Crocodile[NOMBRE_CROCODILE_MAX ];
        crocodiles = new ArrayList<>();
        for (int i = 0; i < nombreCrocodiles; i++) {
            double taille = Crocodile.TAILLE_MIN + Math.random() * (Crocodile.TAILLE_MAX - Crocodile.TAILLE_MIN);
            int nombreDents = (int) (Crocodile.NBRE_DENTS_MIN +
                    Math.random() * (Crocodile.NBRE_DENTS_MAX - Crocodile.NBRE_DENTS_MIN));
            //crocodiles[i]=new Crocodile(nombreDents, taille);
            crocodiles.add(new Crocodile(nombreDents, taille));
        }
    }

    public void effaceCrocodile(Crocodile crocodileAEffacer) {
        crocodiles.remove(crocodileAEffacer);
    }

    /**
     * Confronte 2 crocodiles choisi aléatorement ensembles. Le perdant est
     * retiré de la rivière.
     */
    public void combat(int premierCrocodile, int secondCrocodile) {
        assert premierCrocodile > 0 : "premier crocodile index négatif";
        assert premierCrocodile < crocodiles.size() : "premier crocodile hors du tableau";
        assert secondCrocodile > 0 : "second crocodile index négatif";
        assert secondCrocodile < crocodiles.size() : "second crocodile hors du tableau";
        assert premierCrocodile != secondCrocodile : "Crocodiles identiques";

        Crocodile premier = crocodiles.get(premierCrocodile);
        Crocodile second = crocodiles.get(secondCrocodile);


        //On retire le crocodile qui a perdu. Il ne doit plus servir car il a été mangé.


    }

    /**
     * Fait combattre 2 crocodiles choisit au hasard.
     */
    public void combattre(int secondCrocodile) {
        //On sélectionne 2 crocodile et on les fait combattre
        int nombreCrocodiles = crocodiles.size();
        assert nombreCrocodiles > 1 : "un seul crocodile";

        int premierCrocodile = (int) (Math.random() * nombreCrocodiles);
        secondCrocodile = premierCrocodile;
        while (secondCrocodile == premierCrocodile) {
            secondCrocodile = (int) (Math.random() * nombreCrocodiles);
        }
        combat(premierCrocodile, secondCrocodile);
    }

    public ArrayList<Crocodile> getCrocodiles() {
        return crocodiles;
    }
}
