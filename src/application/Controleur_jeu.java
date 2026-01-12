package application;

import java.io.IOException;
import java.util.Vector;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.value.ChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.ToolBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class Controleur_jeu {
	private GestionJeu jeu;
	private GestionOptions options;
	
	@FXML private Label consigne;
	@FXML private Label mot;
	@FXML private Label vie;
	@FXML private Label pseudo;
	@FXML private ToolBar toolbox; 
	@FXML private ImageView image;
	
	@FXML private GridPane pane;
	
	private Image[] imagesChauve = {
			new Image(getClass().getResource("/images/tete.jpg").toExternalForm()),
			new Image(getClass().getResource("/images/corps.jpg").toExternalForm()),
			new Image(getClass().getResource("/images/maind.jpg").toExternalForm()),
			new Image(getClass().getResource("/images/maing.jpg").toExternalForm()),
			new Image(getClass().getResource("/images/piedd.jpg").toExternalForm()),
			new Image(getClass().getResource("/images/penduChauve.png").toExternalForm())
	};
	
	private Image[] imagesChignon = {
			new Image(getClass().getResource("/images/tetef.jpg").toExternalForm()),
			new Image(getClass().getResource("/images/corpsf.jpg").toExternalForm()),
			new Image(getClass().getResource("/images/maindf.jpg").toExternalForm()),
			new Image(getClass().getResource("/images/maingf.jpg").toExternalForm()),
			new Image(getClass().getResource("/images/pieddf.jpg").toExternalForm()),
			new Image(getClass().getResource("/images/penduf.jpg").toExternalForm())
	};

	
	private StringBuilder motEnConstruction;
	public Controleur_jeu(GestionJeu jeu, GestionOptions options) {
		this.jeu=jeu;
		this.options = options;
	}
	@FXML private void initialize() throws IOException{	
		//pseudo
		pseudo.setText("Nom : "+jeu.getNomJoueur());
		consigne.setText(jeu.getNomJoueur()+", Saisissez une lettre de l'alphabet sur votre clavier, ou sur une lettre si dessous avec le clic gauche de votre souris");
		
		//Nbr vie
		int nbrVieMax = jeu.getNbMaxErreurs()+1;
		vie.setText(""+nbrVieMax+ "/" + nbrVieMax + " Vies");
		motEnConstruction = new StringBuilder(genererTiret(jeu.getMotMystere()));
		mot.setText(motEnConstruction.toString());
		
		//Image
		construirePendu();
		
		//toolbar
		FXMLLoader loadertoolbar = new FXMLLoader(getClass().getResource("toolbox.fxml"));
		Controleur_toolbox controleurToolbox = new Controleur_toolbox(jeu, options);
		loadertoolbar.setController(controleurToolbox);
		HBox toolbar = loadertoolbar.load();
		BorderPane root = (BorderPane) pseudo.getParent().getParent();
		root.setTop(toolbar);

	}
	public String genererTiret(String mot) {
		return "_".repeat(mot.length());
	}
	
	public void appuyerBouton(ActionEvent event) throws IOException {
		Button bouton = (Button)event.getTarget();
		String reponse = bouton.getText();
		Vector<Integer> pos; 
		jeu.MemoriserLettreChoisie(reponse.charAt(0));
		pos = new Vector<Integer>();
		 if (jeu.ChercherLettreDansMot(reponse.charAt(0), pos) == 0)
         {	//la lettre n'est pas dans le mot, une erreur de plus
              jeu.MAJNbErreurs();
              updateNbVie();
              bouton.setDisable(true);
        	  bouton.setStyle("-fx-background-color: lightcoral; -fx-text-fill: black;");
              if (jeu.MaxErreursDepasse()){
            	  setupFin();
              }
              else
              	//System.out.println("Nb d'erreurs: " + jeu.getNbErreurs());
            	  construirePendu();
         }
         else
         {	//la lettre est dans le mot � toutes les positions indiqu�es dans pos
      	   	if (jeu.ToutTrouve())
      	   		  setupFin();
            else {
            	  updateMot(pos,reponse.charAt(0));
            	  bouton.setDisable(true);
            	  bouton.setStyle("-fx-background-color: lightgreen; -fx-text-fill: black;");
            }
         }
	}
	
	
	private void construirePendu() {
		if (options.getCoupe() == 0)
			image.setImage(imagesChauve[jeu.getNbErreurs()]);
		if (options.getCoupe() == 1)
			image.setImage(imagesChignon[jeu.getNbErreurs()]);
	}
	
	public void updateMot(Vector<Integer>pos,char reponse) {
		for(int emplacement : pos) {
			motEnConstruction.setCharAt(emplacement, reponse);
		}
		mot.setText(motEnConstruction.toString());
	}
	
	public void updateNbVie() throws IOException {
		int nbVie = jeu.getNbMaxErreurs();
		nbVie=nbVie-jeu.getNbErreurs()+1;
		int nbrVieMax = jeu.getNbMaxErreurs()+1;
		
		vie.setText(""+nbVie + "/" + nbrVieMax +" Vies");
		
		if (nbVie < 0) {
			setupFin();
		}
	}
	
	private void setupFin() throws IOException {
		FXMLLoader loaderFin = new FXMLLoader(getClass().getResource("VueFin.fxml"));
		Controleur_fenetre_fin controleurFin = new Controleur_fenetre_fin(jeu, options);
		loaderFin.setController(controleurFin);
		
		BorderPane grilleFin = loaderFin.load();		
		Scene scene = new Scene(grilleFin);
		Node node = grilleFin;
		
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
		
		Stage stage = (Stage) consigne.getScene().getWindow();
		stage.setScene(scene);

	}
}
