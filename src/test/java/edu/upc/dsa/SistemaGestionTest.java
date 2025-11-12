package edu.upc.dsa;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.List;


public class SistemaGestionTest {
        SistemaManager bibliotecaManager;

        @Before
        public void setUp() {
            this.bibliotecaManager = SistemaManagerImpl.getInstance();
            this.bibliotecaManager.clear();


            Lector lector1 = new Lector("Lector 1", "Arnau", "Munte Masdeu", "49534006X", "10/10/10", "Sant Feliu de Llobregat", "Comte Vilardaga");
            Lector lector2 = new Lector("Lector 2", "Pep", "Colominas Pujal", "12345678X", "10/10/10", "Barcelona", "Avinguda Meridiana 133");
            Llibre llibre1 = new Llibre("Llibre 1", "12312312", "El Capital", "Planeta", 1902, 1, "Karl Marx", "Politica i Filosofia");
            Llibre llibre2 = new Llibre("Llibre 2", "12312441", "La noia de tren", "Banal", 1988, 5, "Maria Teresa de Calcuta", "Fantasia i Ficció");
            Llibre llibre3 = new Llibre("B3", "ISBN003", "1984", "Bimbo", 1999, 1, "George Orwell", "Ficció i FIlosofia");
            Llibre llibre4 = new Llibre("B1", "ISBN001", "El Quixot", "Planeta", 2000, 1, "Cervantes", "Novel·la");
            Llibre llibre5 = new Llibre("B4", "ISBN004", "Harry Potter", "Salamandra", 2001, 1, "J.K. Rowling", "Magia i Fantasia");

            bibliotecaManager.afegirLector(lector1);
            bibliotecaManager.afegirLector(lector2);
            bibliotecaManager.emmagatzemarLlibre(llibre1);
            bibliotecaManager.emmagatzemarLlibre(llibre2);
            bibliotecaManager.emmagatzemarLlibre(llibre3);
            bibliotecaManager.emmagatzemarLlibre(llibre4);
            bibliotecaManager.emmagatzemarLlibre(llibre5);

            bibliotecaManager.catalogarLlibre();
            bibliotecaManager.catalogarLlibre();
            bibliotecaManager.catalogarLlibre();
            bibliotecaManager.catalogarLlibre();
            bibliotecaManager.catalogarLlibre();

            bibliotecaManager.prestarLlibre("1", lector1.getIdLector(), llibre1.getIsbn());
            bibliotecaManager.prestarLlibre("2", lector2.getIdLector(), llibre3.getIsbn());
            bibliotecaManager.prestarLlibre("3", lector1.getIdLector(), llibre2.getIsbn());
            bibliotecaManager.prestarLlibre("4", lector2.getIdLector(), llibre4.getIsbn());
        }

        @After
        public void tearDown() {
            this.bibliotecaManager.clear();
        }

        @Test
        public void testAfegirLector() {
            Lector lector = new Lector("Lector 3", "Joan", "Martingala", "af4774B", "20/20/20", "Barcelona", "Avinguda Joansan 133");
            bibliotecaManager.afegirLector(lector);

            Lector l = ((SistemaManagerImpl) bibliotecaManager).getLectors().get("Lector 3");
            Assert.assertNotNull(l);
            Assert.assertEquals("Joan", l.getNom());
            Assert.assertEquals("Martingala", l.getCognoms());
        }

        @Test
        public void testEmmagatzemarLlibre() {
            int midaInicial = ((SistemaManagerImpl) bibliotecaManager).getMagatzem().size();
            Llibre nou = new Llibre("B5", "ISBN005", "El Senyor dels Anells", "Minotauro",
                    1954, 1, "J.R.R. Tolkien", "Fantasia");
            bibliotecaManager.emmagatzemarLlibre(nou);
            int midaFinal = ((SistemaManagerImpl) bibliotecaManager).getMagatzem().size();
            Assert.assertEquals(midaInicial + 1, midaFinal);
        }

        @Test
        public void testCatalogarLlibre() {
            int midaInicialMagatzem = ((SistemaManagerImpl) bibliotecaManager).getMagatzem().size();
            Assert.assertTrue(midaInicialMagatzem >= 0);

            Llibre llibreCatalogat = ((SistemaManagerImpl) bibliotecaManager).getLlibresCatalogats().values().iterator().next();
            Assert.assertNotNull(llibreCatalogat);
        }


        @Test
        public void testPrestarLlibre() {
            Lector lector = ((SistemaManagerImpl) bibliotecaManager).getLectors().get("Lector 1");
            bibliotecaManager.prestarLlibre("P1", lector.getIdLector(), "ISBN004");
            List<Prestec> prestecs = ((SistemaManagerImpl) bibliotecaManager).getPrestecs();
            Assert.assertTrue(prestecs.size() >= 5);
            Prestec prestatNou = null;
            for (Prestec p : prestecs) {
                if (p.getIdPrestec().equals("P1")) {
                    prestatNou = p;
                    break;
                }
            }

            Assert.assertNotNull("No s'ha trobat el préstec P1", prestatNou);
            Assert.assertEquals(lector.getIdLector(), prestatNou.getIdLector());
            Assert.assertEquals("ISBN004", prestatNou.getIsbnLlibre());
            Assert.assertEquals("En tràmit".toLowerCase(), prestatNou.getEstat().toLowerCase());

        }
        @Test
        public void testConsultarPrestecsLector() {
            Lector lector = ((SistemaManagerImpl) bibliotecaManager).getLectors().get("Lector 1");
            bibliotecaManager.prestarLlibre("P2", lector.getIdLector(), "ISBN004");

            List<Prestec> llista = bibliotecaManager.consultarPrestecsLector(lector.getIdLector());

            Assert.assertNotNull(llista);
            Assert.assertFalse(llista.isEmpty());

            boolean trobat = false;
            for (Prestec p : llista) {
                if (p.getIsbnLlibre().equals("ISBN004")) {
                    trobat = true;
                    break;
                }
            }

            Assert.assertTrue("El préstec ISBN004 hauria d'estar a la llista", trobat);
        }
    }
