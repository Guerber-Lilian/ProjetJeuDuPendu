package application;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.scene.control.ToggleGroup;

public class Controleur_options {
	
	private GestionJeu jeu;
	private GestionOptions options;
	
	@FXML private RadioButton r1;
	@FXML private RadioButton r2;
	
	@FXML private Label previsualisation;
	@FXML private Label sliderValeur;
	@FXML private Slider slider;
	@FXML private ChoiceBox<String> coupeChoix;
	@FXML private CheckBox sombre;
	
	private String[] coupes = {"Chauve", "Chignon"};
		
	
	public Controleur_options(GestionJeu jeu, GestionOptions options) {
		this.jeu = jeu;
		this.options = options;
	}
	
	private void modifPositionLabel() {
		double pourcentage = (slider.getValue() - slider.getMin()) / (slider.getMax() - slider.getMin());
		double posLabel = (slider.getWidth()-12) * pourcentage;
		
		sliderValeur.setTranslateX(posLabel - sliderValeur.getWidth()/2 + 12);
	}

	@FXML private void initialize() {
		
		coupeChoix.getItems().addAll(coupes);

		final ToggleGroup group = new ToggleGroup();
		
		r1.setToggleGroup(group);
		r2.setToggleGroup(group);		
		
		slider.valueProperty().addListener((obs, oldVal, newVal) -> {
			sliderValeur.setText(String.format("%.0f", newVal.doubleValue()));
			
			previsualisation.setStyle("-fx-font-size: " + newVal.doubleValue() + "px;");
			
			Platform.runLater(this::modifPositionLabel);
		});
		
		
		
		// Reset les variables temporaire
		options.setNbrVieTemp(jeu.getNbMaxErreurs()+1);
		options.setCoupeTemp(options.getCoupe());
		options.setSombreTemp(options.isSombre());
		options.setPoliceTemp(options.getPolice());
		
		// Set les options déja implémenté
		r1.setSelected(jeu.getNbMaxErreurs()+1 != 6);
		r2.setSelected(jeu.getNbMaxErreurs()+1 == 6);
		
		sombre.setSelected(options.isSombre());	
		
		slider.setValue(options.getPolice());
		modifPositionLabel();
		
		if (options.getCoupe() == 0)
			coupeChoix.setValue("Chauve");
		else
			coupeChoix.setValue("Chignon");
		
	}
	
	@FXML
	public void toggleModeSombre() {
		if (sombre.isSelected()) 
			sombre.getScene().getStylesheets().add(getClass().getResource("modeSombre.css").toString());
		else
			sombre.getScene().getStylesheets().remove(getClass().getResource("modeSombre.css").toString());
		
		options.setSombreTemp(sombre.isSelected());
	}
	
	@FXML
	public void setNombreVie(ActionEvent event) {
		RadioButton bouton = (RadioButton) event.getSource();
		if (bouton == r1)
			options.setNbrVieTemp(1);
		else
			options.setNbrVieTemp(6);
	}
	
	
	public void valeurValider() {
		jeu.setNbMaxErreurs(options.getNbrVieTemp()-1);
		options.setCoupe(options.getCoupeTemp());
		if (coupeChoix.getValue() == "Chauve")
			options.setCoupe(0);
		else
			options.setCoupe(1);
		options.setSombre(options.isSombreTemp());
		options.setpolice((int)slider.getValue());
	}
	
	public void HandleReset() {
		r1.setSelected(false);
		r2.setSelected(true);
		options.setNbrVieTemp(6);
		
		coupeChoix.setValue("Chauve");
		
		sombre.setSelected(false);
		if (options.isSombreTemp())
			toggleModeSombre();
		
		slider.setValue(12);
	}
	
}
