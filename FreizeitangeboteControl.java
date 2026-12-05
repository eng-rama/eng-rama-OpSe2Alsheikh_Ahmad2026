package gui.guiFreizeitangebote;

import business.SportvereinModel;
import javafx.stage.Stage;
import ownUtil.Observer;

public class FreizeitangeboteControl implements Observer{	
	private FreizeitangeboteView
 		freizeitangeboteView;
	
	private SportvereinModel sportvereinModel;
	public FreizeitangeboteControl(Stage primaryStage){
 		this.sportvereinModel = sportvereinModel.getInstance();		
		this.freizeitangeboteView 
		 	= new FreizeitangeboteView(this, primaryStage,
			sportvereinModel);
		sportvereinModel.addObserver(this);
	}
	public void zeigeSportvereineAn(){
    	if(sportvereinModel.getSportverein() != null){
    		freizeitangeboteView.zeigeTextAn(sportvereinModel.getSportverein().gibSportvereinZurueck(' '));
    	}
    	else{
    		freizeitangeboteView.zeigeInformationsfensterAn("Bisher wurde keine Sportverein aufgenommen!");
    	}
    } 
	@Override
	public void update() {
		this.zeigeSportvereineAn();
		
	}
}
