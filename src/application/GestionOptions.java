package application;

import javafx.beans.property.IntegerProperty;

public class GestionOptions {
	
	// Coupe de cheveux de personnage
	private int coupe = 0;
	
	// Mode Sombre
	private boolean sombre = false;
	
	// Taille police
	private int police = 12;
	
	private int nbrVieTemp;
	private int coupeTemp;
	private boolean sombreTemp;
	private int policeTemp;
	
	// Getters
	public int getCoupe() { return coupe;}
	
	public boolean isSombre() { return sombre;}
	
	public int getPolice() { return police;}
	
	//Setters
	
	public void setCoupe(int i) { coupe = i;}
	
	public void setSombre(boolean i) { sombre = i;}
	
	public void setpolice(int i ) { police = i; }

	public int getPoliceTemp() {
		return policeTemp;
	}

	public void setPoliceTemp(int policeTemp) {
		this.policeTemp = policeTemp;
	}

	public boolean isSombreTemp() {
		return sombreTemp;
	}

	public void setSombreTemp(boolean sombreTemp) {
		this.sombreTemp = sombreTemp;
	}

	public int getCoupeTemp() {
		return coupeTemp;
	}

	public void setCoupeTemp(int coupeTemp) {
		this.coupeTemp = coupeTemp;
	}

	public int getNbrVieTemp() {
		return nbrVieTemp;
	}

	public void setNbrVieTemp(int nbrVieTemp) {
		this.nbrVieTemp = nbrVieTemp;
	}
}
