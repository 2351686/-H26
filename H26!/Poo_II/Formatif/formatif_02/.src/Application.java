package formatif01.fomatif01Etu;

import formatif01.fomatif01Etu.animaux.Crocodile;

public class Application {
    static void main() {
        Crocodile crocodile = new Crocodile();
        System.out.println(crocodile);

        Crocodile crocodile1 = new Crocodile(50, 4.5);
        System.out.println(crocodile1);

        // erreurs normalement
        Crocodile crocodile2 = new Crocodile(-1, 10);
        System.out.println(crocodile2);

        Crocodile crocodile3 = new Crocodile(12, 100);
        System.out.println(crocodile3);
    }

    }

