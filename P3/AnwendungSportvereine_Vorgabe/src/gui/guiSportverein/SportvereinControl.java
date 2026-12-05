package gui.guiSportverein;


import business.Sportverein;
import business.SportvereinModel;
import javafx.stage.Stage;
import ownUtil.Observer;

public class SportvereinControl implements Observer{
	
	private SportvereinView sportvereinView;
	private SportvereinModel sportvereinModel= SportvereinModel.getInstance();
	
	
	public SportvereinControl(Stage primaryStage) {
		
		this.sportvereinView = new SportvereinView(primaryStage, this, sportvereinModel);
		sportvereinModel.addObserver(this);
	}

	public void nehmeSportvereinAuf(String name, String ort, int anzahlMitglieder,
	       	int anzahlEhemaligerMitglieder, String[] sportarten){
    	try{ 
    		sportvereinModel.setSportverein(new Sportverein(name, ort, anzahlMitglieder, anzahlEhemaligerMitglieder, sportarten));
    		
       	}
       	catch(Exception exc){
       		sportvereinView.zeigeFehlermeldungsfensterAn(exc.getMessage());
     	}
    }
   
    public void zeigeSportvereineAn(){
    	if(sportvereinModel.getSportverein() != null){
    		sportvereinView.zeigeTextAn(sportvereinModel.getSportverein().gibSportvereinZurueck(' '));
    	}
    	else{
    		sportvereinView.zeigeInformationsfensterAn("Bisher wurde keine Sportverein aufgenommen!");
    	}
    }    
		  
    public void leseAusDatei(String typ){
    	try {
      		
      			sportvereinModel.leseAusDatei(typ);
      			sportvereinView.zeigeInformationsfensterAn(
      	  	   			"Der Sportverein wurde gelesen!");
		}
		catch(Exception exc){
			sportvereinView.zeigeFehlermeldungsfensterAn(
				"Unbekannter Fehler beim Lesen!");
		}
	}
		
	public void schreibeSportvereineInCsvDatei() {
		try {
			sportvereinModel.schreibeSportvereineInCsvDatei();
			sportvereinView.zeigeInformationsfensterAn(
	   			"Die Sportvereine wurden gespeichert!");
		}	
		
		catch(Exception exc){
			sportvereinView.zeigeFehlermeldungsfensterAn(
				"Unbekannter Fehler beim Speichern!");
		}
	}

	@Override
	public void update() {
		this.zeigeSportvereineAn();
	}

	
}
