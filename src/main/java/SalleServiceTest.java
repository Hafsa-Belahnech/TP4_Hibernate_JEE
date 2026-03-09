import entities.Salle;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import services.SalleService;

import java.util.List;

import static org.junit.Assert.*;

public class SalleServiceTest {

    private SalleService salleService;
    private Salle salle;

    @Before
    public void setUp() {
        salleService = new SalleService();
        salle = new Salle();
        salle.setCode("A20"); // Exemple de code pour la salle

        // Créer et persister la salle avant chaque test
        salleService.create(salle);
    }

    @After
    public void tearDown() {
        // Supprimer la salle après chaque test si elle existe
        Salle foundSalle = salleService.findById(salle.getId());
        if (foundSalle != null) {
            salleService.delete(foundSalle);
        }
    }

    @Test
    public void testCreate() {
        assertNotNull("Salle devrait être créee avec un ID", salle.getId());
    }

    @Test
    public void testFindById() {
        Salle foundSalle = salleService.findById(salle.getId());
        assertNotNull("Salle devrait être trouvée", foundSalle);
        assertEquals("Salle trouvée devrait être matchée", salle.getCode(), foundSalle.getCode());
    }

    @Test
    public void testUpdate() {
        salle.setCode("B20"); // Modifiez le code pour tester la mise à jour
        boolean result = salleService.update(salle);
        assertTrue("Salle devrait être mise à jour avec succès", result);

        Salle updatedSalle = salleService.findById(salle.getId());
        assertEquals("Salle mise à jour devrait être matchée", "B20", updatedSalle.getCode());
    }

    @Test
    public void testDelete() {
        boolean result = salleService.delete(salle);
        assertTrue("Salle devrait être supprimée avec succès", result);

        Salle foundSalle = salleService.findById(salle.getId());
        assertNull("Salle ne devra pas être trouvée après suppression", foundSalle);
    }

    @Test
    public void testFindAll() {
        List<Salle> salles = salleService.findAll();
        assertNotNull("Salles listne devra pas être nulle", salles);
        assertTrue("Salles list devrait contenir au moins une salle", salles.size() > 0);
    }
}
