package TarifTest;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class Selection_Tarif {
    @Test
    public void testerSelectionTarif() throws Exception {
        CountDownLatch Lancement = new CountDownLatch(1);

        Platform.startup(() -> {
            try {
                FXMLLoader loade = new FXMLLoader(getClass().getResource("/view/tarif/Select_Tarif.fxml"));
                Parent root = loade.load();

                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.setTitle("CINETRACK");

                stage.show();
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                Lancement.countDown();
            }
        });

        assertTrue(
                Lancement.await(10, TimeUnit.SECONDS),
                "Le démarrage de JavaFX a échoué"
        );

        // Laisser la fenêtre ouverte pour le test visuel
        Thread.sleep(300000);

        Platform.exit();
    }
}
