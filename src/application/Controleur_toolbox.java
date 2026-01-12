package application;

import java.io.IOException;
import java.util.Optional;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Controleur_toolbox {
	
	private GestionJeu jeu;
	private GestionOptions options;
	
	@FXML private HBox toolbarPrincipale;
	@FXML private VBox introVbox;
	
	public Controleur_toolbox(GestionJeu jeu, GestionOptions options) {
		this.jeu = jeu;
		this.options = options;
	}
	
	@FXML
	public void boutonJouer(ActionEvent event) throws IOException {
		Button boutonUtilise = (Button) event.getSource();
		
		Dialog<ButtonType> dialog = new Dialog<>();
		dialog.initOwner((Stage) boutonUtilise.getScene().getWindow());
		dialog.setTitle("CHOIX DES PARAMETRE"); 
		FXMLLoader loader = new FXMLLoader(getClass().getResource("nom.fxml"));
			 
		Controleur_nom cont_BoiteDlg = new Controleur_nom(jeu,dialog, options);
		loader.setController(cont_BoiteDlg);
		GridPane grille = loader.load();
		
		// Options Visuel
		if (options.isSombre() && !grille.getStylesheets().contains(getClass().getResource("modeSombre.css").toString()))
			grille.getStylesheets().add(getClass().getResource("modeSombre.css").toString());
		else if (!options.isSombre() && grille.getStylesheets().contains(getClass().getResource("modeSombre.css").toString()))
			grille.getStylesheets().remove(getClass().getResource("modeSombre.css").toString());

		dialog.getDialogPane().setContent(grille);

		Optional<ButtonType> result = dialog.showAndWait();
		     
		if (result.isPresent() && result.get() == ButtonType.OK) {
			FXMLLoader loaderJeu = new FXMLLoader(getClass().getResource("Jeu.fxml"));
			Controleur_jeu controleur = new Controleur_jeu(jeu, options);
			loaderJeu.setController(controleur);
			BorderPane grilleJeu = loaderJeu.load();			
				
			Scene scene = new Scene(grilleJeu);
			
			// Options Visuel
			
			Node node = grilleJeu;
			
			if (options.isSombre()) {
				if (!node.getScene().getStylesheets().contains(getClass().getResource("modeSombre.css").toString()))
					node.getScene().getStylesheets().add(getClass().getResource("modeSombre.css").toString());
				
				if (node.getScene().getStylesheets().contains(getClass().getResource("application.css").toString()))
					node.getScene().getStylesheets().remove(getClass().getResource("application.css").toString());
			}
			else{
				if (node.getScene().getStylesheets().contains(getClass().getResource("modeSombre.css").toString()))
					node.getScene().getStylesheets().remove(getClass().getResource("modeSombre.css").toString());
				
				if (!node.getScene().getStylesheets().contains(getClass().getResource("application.css").toString()))
					node.getScene().getStylesheets().add(getClass().getResource("application.css").toString());
			}
			
			Stage stage = (Stage) boutonUtilise.getScene().getWindow();
			stage.setScene(scene);
		}
		else if(result.isPresent() && result.get() == ButtonType.CLOSE) {
			Stage stage = (Stage) boutonUtilise.getScene().getWindow();
			stage.close();
		}
	}
	
	@FXML
	public void boutonOptions() throws IOException {
		Dialog<ButtonType> dialog = new Dialog<>();
		dialog.setTitle("Parametrage du jeu");
		FXMLLoader loader = new FXMLLoader(getClass().getResource("options.fxml"));
		
		Controleur_options cont_Options = new Controleur_options(jeu, options);
		loader.setController(cont_Options);
		
		VBox grille = loader.load();
		dialog.getDialogPane().setContent(grille);
		
		Node node;
		
		node = grille;
		
		if (options.isSombre()) {
			if (!node.getScene().getStylesheets().contains(getClass().getResource("modeSombre.css").toString()))
				node.getScene().getStylesheets().add(getClass().getResource("modeSombre.css").toString());
			
			if (node.getScene().getStylesheets().contains(getClass().getResource("application.css").toString()))
				node.getScene().getStylesheets().remove(getClass().getResource("application.css").toString());
		}
		else{
			if (node.getScene().getStylesheets().contains(getClass().getResource("modeSombre.css").toString()))
				node.getScene().getStylesheets().remove(getClass().getResource("modeSombre.css").toString());
			
			if (!node.getScene().getStylesheets().contains(getClass().getResource("application.css").toString()))
				node.getScene().getStylesheets().add(getClass().getResource("application.css").toString());
		}
		ButtonType buttonTypeOk = new ButtonType("Ok", ButtonData.OK_DONE);
		ButtonType buttonTypeAnnuler = new ButtonType("Annuler", ButtonData.CANCEL_CLOSE);
	
		dialog.getDialogPane().getButtonTypes().addAll(buttonTypeOk, buttonTypeAnnuler);
		
		Optional<ButtonType> result = dialog.showAndWait();
		
		if (result.isPresent() && result.get() == buttonTypeOk) {
			cont_Options.valeurValider();

			if (toolbarPrincipale != null)
				node = toolbarPrincipale;
			else
				node = introVbox;
			
			if (options.isSombre()) {
				if (!node.getScene().getStylesheets().contains(getClass().getResource("modeSombre.css").toString()))
					node.getScene().getStylesheets().add(getClass().getResource("modeSombre.css").toString());
				
				if (node.getScene().getStylesheets().contains(getClass().getResource("application.css").toString()))
					node.getScene().getStylesheets().remove(getClass().getResource("application.css").toString());
			}
			else{
				if (node.getScene().getStylesheets().contains(getClass().getResource("modeSombre.css").toString()))
					node.getScene().getStylesheets().remove(getClass().getResource("modeSombre.css").toString());
				
				if (!node.getScene().getStylesheets().contains(getClass().getResource("application.css").toString()))
					node.getScene().getStylesheets().add(getClass().getResource("application.css").toString());
			}
			
		}
		
	}
	
	@FXML
	public void boutonAide() throws IOException {
		aide_jeu aide = new aide_jeu();
		aide.afficherAlerte();
	}
	
	@FXML
	public void boutonQuitter(ActionEvent event) {
		Button buttonSource = (Button) event.getSource();
		Stage stage = (Stage) buttonSource.getScene().getWindow();
		stage.close();
	}
}
