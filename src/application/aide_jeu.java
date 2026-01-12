
package application;

import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.ButtonType;

import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class aide_jeu {

    public void afficherAlerte() {
     
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("AIDE");
        alert.setHeaderText("RÈGLES DU JEU DU PENDU");

      
        VBox content = new VBox(10);
        Text texteRegles = new Text("Zone Règles");
        Text texteRegle = new Text("Objectif du jeu :\r\n"
        		+ "Deviner un mot mystère en proposant des lettres, une par une.\r\n"
        		+ "\r\n"
        		+ "Déroulement :\r\n"
        		+ "\r\n"
        		+ ". À chaque tour, tu proposes une lettre.\r\n"
        		+ "\r\n"
        		+ ". Si la lettre est dans le mot, elle est révélée à sa position.\r\n"
        		+ "\r\n"
        		+ ". Si la lettre est absente, une partie du pendu est dessinée.\r\n"
        		+ "\r\n"
        		+ ". Nombre d’erreurs autorisées :\r\n"
        		+ "\r\n"
        		+ ". Le joueur peut faire jusqu’à 6 erreurs maximum.\r\n"
        		+ "\r\n"
        		+ ". Après la 6e erreur, le pendu est complet et la partie est perdue.\r\n"
        		+ "\r\n"
        		+ " - Fin de partie :\r\n"
        		+ "\r\n"
        		+ ". Victoire : toutes les lettres du mot sont trouvées.\r\n"
        		+ "\r\n"
        		+ ". Défaite : le pendu est entièrement dessiné avant d’avoir deviné le mot.\r\n"
        		+ "\r\n"
        		+ "");
        
        Text numeroUrgence = new Text("Numéro d'urgence : 06 36 65 65 65");
        content.getChildren().addAll(texteRegles,texteRegle, numeroUrgence);


        alert.getDialogPane().setContent(content);

    
        alert.getButtonTypes().setAll(ButtonType.OK, ButtonType.CANCEL);

    
        Optional<ButtonType> reponse = alert.showAndWait();
        if (reponse.isPresent() && reponse.get() == ButtonType.OK) {
            System.out.println("Bouton OK choisi");
        } else {
            System.out.println("Bouton ANNULER choisi");
        }
    }
}
