package SeanceTest;

import dao.seance.SeanceDAO;
import dao.seance.SeanceDAOImpl;
import model.Seance;
import org.junit.jupiter.api.Test;
import service.SeanceService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class seanceTest {

    private final SeanceService repository = new SeanceService();

    @Test
    public void testGetAllSeances() {

        assertDoesNotThrow(() -> {
            LocalDateTime seances = repository.Recuperer_all_seance().get(1).getDateSeance();

            assertNotNull(seances);
            System.out.println(seances);
        });
    }
}
