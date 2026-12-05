package main;

import gui.guiFreizeitangebote.FreizeitangeboteControl;
import gui.guiSportverein.SportvereinControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new SportvereinControl(primaryStage);
		Stage stage=new Stage();
		new FreizeitangeboteControl(stage);
	}	
	
	public static void main(String[] args){
		launch(args);
	}
}
