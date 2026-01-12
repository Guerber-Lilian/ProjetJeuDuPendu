package application;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;

public class Controleur_fenetre_fin {
	private GestionJeu jeu;
	private GestionOptions options;
	
	@FXML ImageView image;
	@FXML Label textFin;
	@FXML Label motFin;
	@FXML BorderPane pane;
	public Controleur_fenetre_fin(GestionJeu jeu, GestionOptions options) {
		this.jeu = jeu;
		this.options = options;
	}
	@FXML private void initialize() throws IOException{
		if(jeu.MaxErreursDepasse()) {
			textFin.setText("Perdu :  C'est domage," + jeu.getNomJoueur() +" ! Vous avez perdu, mais ce n'est pas défaite, c'est qu'un échauffement ! Maintenant, tu sais quoi faire faire pour gagner ! Retente ta chance en cliquant sur le bouton \"Jouer\". Allez, on y retourne ! ");
			Image imageDéfaite = new Image(getClass().getResource("/images/imageDéfaite.png").toExternalForm());
			image.setImage(imageDéfaite);
		}
		else {
			textFin.setText("Gagner : Bravo," +jeu.getNomJoueur()+ " ! vous avez déjoué le pendu avec brio! Pret a relever un nouveau défi et prouver que ce n'était pas un coup de chance? Rejouez en cliquant sur le bouton \"Jouer\" et testez vos limites!");
			Image imageVictoire = new Image(getClass().getResource("/images/imageVictoire.png").toExternalForm());
			image.setImage(imageVictoire);
		}
		motFin.setText(jeu.getMotMystere());
		
		FXMLLoader loadertoolbar = new FXMLLoader(getClass().getResource("toolbox.fxml"));
		Controleur_toolbox controleurToolbox = new Controleur_toolbox(jeu, options);
		loadertoolbar.setController(controleurToolbox);
		HBox toolbar = loadertoolbar.load();
		
		pane.setTop(toolbar);
		
	}
	
}
