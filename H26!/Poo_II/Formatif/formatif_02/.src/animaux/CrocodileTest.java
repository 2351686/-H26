package formatif01.fomatif01Etu.animaux;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CrocodileTest {

	@BeforeEach
	public void resetCompteurCrocodile(){
		Crocodile.reinitialiseCompteur();
	}

	@Test
	public void testDefaultConstructor() {
		Crocodile croc = new Crocodile();
		assertEquals(croc.ESPECE_DEFAUT, croc.getEspece());
		assertEquals(croc.NBRE_DENTS_DEFAUT, croc.getNombreDeDents());
		assertEquals(croc.TAILLE_DEFAUT, croc.getTaille());
	}



	@Test
	public void testConstructorAvecParametres() {
		// si le test ne passe pas il y aura des erreurs qui seront attrapées
		// par Junit
		Crocodile croc = new Crocodile(1, 1.1);
		Crocodile croc2 = new Crocodile(199,  4.99);
	}

	@Test
	public void testConstructorAvecParametres0Dents() {
		// si le test ne passe pas il y aura des erreurs qui seront attrapées
		// par Junit
		try {
			Crocodile croc = new Crocodile(0, 1.1);
			fail();
		} catch (AssertionError e) {
			System.out.println(e.getMessage());
		}

	}

	@Test
	public void testConstructorAvecParametres200Dents() {
		// si le test ne passe pas il y aura des erreurs qui seront attrapées
		// par Junit
		try {
			Crocodile croc = new Crocodile(200,  1.1);
			fail();
		} catch (AssertionError e) {
			System.out.println(e.getMessage());
		}
	}

	@Test
	public void testConstructorAvecParametresNonNull() {
		// si le test ne passe pas il y aura des erreurs qui seront attrapées
		// par Junit
		try {
			Crocodile croc = new Crocodile(50,  1.1);
			fail();
		} catch (AssertionError e) {
			System.out.println(e.getMessage());
		}

	}

	@Test
	public void testConstructorAvecParametresTropPetit() {
		// si le test ne passe pas il y aura des erreurs qui seront attrapées
		// par Junit
		try {
			Crocodile croc = new Crocodile(50,  0.99);
			fail();
		} catch (AssertionError e) {
			System.out.println(e.getMessage());
		}

	}

	@Test
	public void testConstructorAvecParametresTropGrand() {
		// si le test ne passe pas il y aura des erreurs qui seront attrapées
		// par Junit
		try {
			Crocodile croc = new Crocodile(250, 4.5);
			fail();
		} catch (AssertionError e) {
			System.out.println(e.getMessage());
		}

	}

	@Test
	public void toStringTest() {
		Crocodile croc = new Crocodile();

		assertEquals("Crocodile{nombreDeDents=100, espece=crocodile, taille=1.01, nombreDeRepas=0, crocodile_0}",croc.toString());
	}




}
