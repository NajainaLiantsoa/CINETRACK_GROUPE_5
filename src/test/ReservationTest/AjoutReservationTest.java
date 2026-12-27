package ReservationTest;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AjoutReservationTest {

    @Test
    public void effectuer_reservation() throws Exception{
        CountDownLatch latch = new CountDownLatch(1);


        Platform.startup(() -> {

            try {
                FXMLLoader Loader = new FXMLLoader(getClass().getResource("/view/reservation/formulaire_reservation.fxml"));

                Parent root = Loader.load();
                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.setTitle("CINETRACK - Gestion des reservations");

                stage.show();

            } catch (IOException e) {
                throw new RuntimeException(e);
            } finally {
                latch.countDown();
            }
        });
        assertTrue(
                latch.await(10, TimeUnit.SECONDS),
                "Le démarrage de JavaFX a échoué"
        );

        // Laisser la fenêtre ouverte pour le test visuel
        Thread.sleep(300000);

        Platform.exit();
    }
}
