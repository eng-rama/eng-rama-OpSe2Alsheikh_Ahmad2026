package business;


import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Vector;

import fileCreatorsAlsheikhAhmad.ConcreteCreatorAB;
import fileCreatorsAlsheikhAhmad.ReaderCreatorAlsheikhAhmad;
import fileCreatorsAlsheikhAhmad.ReaderProductAlsheikhAhmad;
import ownUtil.Observable;
import ownUtil.Observer;

public class SportvereinModel implements Observable {
	// speichert temporaer ein Objekt vom Typ Sportverein
    private Sportverein sportverein;
    private static SportvereinModel sportvereinModel;
    private Vector<Observer> observers=new Vector<Observer>();
    

	private SportvereinModel() {
	
	}
	
	public static SportvereinModel getInstance() {
		if (sportvereinModel==null) {
			sportvereinModel=new SportvereinModel();
		}
		return sportvereinModel;	}

	public Sportverein getSportverein() {
		return sportverein;
	}

	public void setSportverein(Sportverein sportverein) {
		this.sportverein = sportverein;
		notifyObservers();
	}
    
	public void leseAusDatei(String typ) throws IOException{
      		ReaderCreatorAlsheikhAhmad creator = new ConcreteCreatorAB();
      		ReaderProductAlsheikhAhmad product = creator.factoryMethod(typ);
      		String[] zeile = product.leseAusDatei();
      			this.sportverein = new Sportverein(zeile[0], 
      				zeile[1], 
      				Integer.parseInt(zeile[2]), 
      				Integer.parseInt(zeile[3]), 
      				zeile[4].split("_"));
      				product.schliesseDatei();
      				notifyObservers();
	}
		
	public void schreibeSportvereineInCsvDatei() throws IOException{
			BufferedWriter aus 
				= new BufferedWriter(new FileWriter("SportvereineAusgabe.csv", true));
			aus.write(sportverein.gibSportvereinZurueck(';'));
			aus.close();
	}

	@Override
	public void addObserver(Observer obs) {
		observers.addElement(obs);
		
	}

	@Override
	public void removeObserver(Observer obs) {
		observers.removeElement(obs);
	}

	@Override
	public void notifyObservers() {
		for (Observer observer : this.observers) {
			observer.update();
		}
		
	}
	
	
	
}
