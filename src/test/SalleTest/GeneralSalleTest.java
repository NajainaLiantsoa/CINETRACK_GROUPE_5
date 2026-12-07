package SalleTest;

import dao.Salle.SalleDAO;
import dao.Salle.SalleDAOImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GeneralSalleTest {

    private final SalleDAO repository = new SalleDAOImpl();

    @Test
    public void verifySalleById(){
        String nom_salle = repository.getSalleById(7).getNomSalle();

        assertEquals("Voltaire",nom_salle);
    }
}
