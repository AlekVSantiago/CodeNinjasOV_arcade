import java.lang.reflect.Array;
import java.util.ArrayList;

public class Model {
    /*---------------------
        Fields
        all of the lists and such
     -------------------------*/

    //The entire Library of games inside of the program
    private ArrayList<CreateGame> library;

    // ArrayList of games separated by categories
    private ArrayList<CreateGame> questGames;
    private ArrayList<CreateGame> freestyleGames;
    private ArrayList<CreateGame> gbsGames;
    private ArrayList<CreateGame> senseiGames;
    
    //ArrayList of the current games that are within view of the user
    private ArrayList<CreateGame> displayGames;

     //Enum of the theme
    private Theme theme;
    
    int column;

    /*---------------------
        Constructor
     -------------------------*/
    Model(ArrayList<CreateGame> library,
          ArrayList<CreateGame> questGames,
          ArrayList<CreateGame> freestyleGames,
          ArrayList<CreateGame> gbsGames,
          ArrayList<CreateGame> senseiGames,
          Theme theme,
	  int col){

        this.library = library;
        this.questGames = questGames;
        this.freestyleGames = freestyleGames;
        this.gbsGames = gbsGames;
        this.senseiGames = senseiGames;
        this.displayGames = questGame;
        this.theme = theme;
	this.column = col;
    }

    /*---------------------
        Setters and Getters
     -------------------------*/
    public Theme getTheme() { //Get Theme
        return theme;
    }

    public void setTheme(Theme theme) { //Set Theme
        this.theme = theme;
    }

    public ArrayList<CreateGame> getLibrary() { //Get Library
        return library;
    }

    public void setLibrary(ArrayList<CreateGame> library) { //Set Library
        this.library = library;
    }

    public ArrayList<CreateGame> getQuestGames() { //Get Quest Games
        return questGames;
    }

    public void setQuestGames(ArrayList<CreateGame> questGames) { //Set Quest Games 
        this.questGames = questGames;
    }
    public ArrayList<CreateGame> getFreestyleGames(){
        return this.freestyleGames;
    }
    public void setFreestyleGames(ArrayList<CreateGame> freestyleGames){ //Set SandBox Games
        this.freestyleGames = freestyleGames;
    }

    public ArrayList<CreateGame> getGbsGames() { //getGBS
        return gbsGames;
    }

    public void setGbsGames(ArrayList<CreateGame> gbsGames) { //setGBS
        this.gbsGames = gbsGames;
    }

    public ArrayList<CreateGame> getSenseiGames() { //Get Sensei Games
        return this.senseiGames;
    }

    public void setSenseiGames(ArrayList<CreateGame> senseiGames) { //Set Sensei Games
        this.senseiGames = senseiGames;
    }

    public ArrayList<CreateGame> getDisplayGames() { //Get Display Games
        return displayGames;
    }

    public void setDisplayGames(ArrayList<CreateGame> displayGames) { //Set DisplayGames
        this.displayGames = displayGames;
    }
    public int getCol(){ //Get the column number
	    return this.column;
    }
    public void setCol(int col){ //Set the column number
	    this.column = col;
    }


}

