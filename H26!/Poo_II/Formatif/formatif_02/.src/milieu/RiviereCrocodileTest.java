package formatif01.fomatif01Etu.milieu;


import java.util.ArrayList;


import formatif01.fomatif01Etu.animaux.Crocodile;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class RiviereCrocodileTest {

    @Test
    public void ConstructorTest() {
        // Acteurs / Action
        RiviereCrocodile riv = new RiviereCrocodile(4);
        ArrayList<Crocodile> crocs = riv.getCrocodiles();

        // Assertions
        assertTrue(crocs.size() >= RiviereCrocodile.NOMBRE_CROCODILE_MIN);
        assertTrue(crocs.size() <= RiviereCrocodile.NOMBRE_CROCODILE_MAX);

        // les crocodiles doivent avoir été créés
        for (int i = 0; i < crocs.size(); i++) {
            assertNotNull(crocs.get(i));
        }

    }


    @Test
    public void combatTest() {
        // Programmez-la !
        fail();
    }
}
