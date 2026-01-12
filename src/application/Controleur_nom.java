package application;

import java.io.IOException;

import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Controleur_nom {
	private GestionJeu jeu;
	private GestionOptions options;
	private Dialog<ButtonType> dialog;
	
	@FXML private TextField pseudo;
public Controleur_nom(GestionJeu jeu,  Dialog<ButtonType> dialog, GestionOptions options){
	this.jeu=jeu;
	this.dialog=dialog;
	this.options = options;
}
@FXML private void initialize(){	
	pseudo.setText("Anonyme");
	jeu.setNomJoueur("Anonyme");
	pseudo.addEventFilter(KeyEvent.KEY_TYPED, new EventHandler<KeyEvent>() {

		@Override
		public void handle(KeyEvent arg0) {
			if(arg0.getCharacter().equals(" "))
				arg0.consume();
		}
	});
	
}

public void valeurValider() throws IOException
{ 
	if(!pseudo.getText().isEmpty()) {
		jeu.setNomJoueur(pseudo.getText());
	}
	jeu.InitialiserPartie();
	dialog.setResult(ButtonType.OK);
    dialog.close();
}
public void ValeurBoiteAnnuler()
{ 
dialog.setResult(ButtonType.CLOSE);
}
}