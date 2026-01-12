package application;
	
import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;


public class Main extends Application {
	private static GestionJeu jeu;
	private static GestionOptions options;
	
	public void init() throws IOException {
		 jeu = new GestionJeu(Jeu.class.getResource("Dictionnaires/Dico.txt").getFile());
		 options = new GestionOptions();
	}
	@Override
	public void start(Stage primaryStage) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("scene_intro.fxml"));
		    BorderPane root = loader.load();
		    
		    FXMLLoader loaderToolbar = new FXMLLoader(getClass().getResource("toolDebut.FXML"));
		    Controleur_toolbox controleurTool = new Controleur_toolbox(jeu, options);
		    loaderToolbar.setController(controleurTool);
		    VBox toolbar = loaderToolbar.load();

		    root.setCenter(toolbar);
		    
			Scene scene = new Scene(root);
			scene.getStylesheets().add(getClass().getResource("application.css").toString());
			
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
