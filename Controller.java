package application;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.io.*;

public class Controller {

    @FXML
    private TextField loginField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    @FXML
    private void verifierLogin() {

        String login = loginField.getText();
        String password = passwordField.getText();

        boolean trouve = false;

        try {
            BufferedReader fichier = new BufferedReader(
                    new FileReader("C:\\fichiers\\in.txt"));

            String ligne;

            while ((ligne = fichier.readLine()) != null) {
                String[] parts = ligne.split("/");

                if (parts.length == 2) {
                    if (login.equals(parts[0]) && password.equals(parts[1])) {
                        trouve = true;
                        break;
                    }
                }
            }

            fichier.close();

            if (trouve) {
                messageLabel.setText("Authentification réussi");
            } else {
                messageLabel.setText("PB Authentification");
            }

        } catch (IOException e) {
            messageLabel.setText("Erreur fichier !");
        }
    }
}