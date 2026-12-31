import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Model{
    private ArrayList<Game> library;
    private ArrayList<Game> displayed;
    private ArrayList<Game> adventure;
    private ArrayList<Game> sandbox;
    private ArrayList<Game> gbs;
    private ArrayList<Game> sensei;
    private int cursorIterator;
    private int tabIterator;

    private Zone zone;
    private Theme theme;

    Model() throws IOException {
        this.library = buildLibrary();
        this.adventure = filterByType(Type.ADVENTURE);
        this.sandbox = filterByType(Type.SANDBOX);
        this.gbs = filterByType(Type.GBS);
        this.sensei = filterByType(Type.SENSEI);
        this.cursorIterator = 0;
        this.zone = Zone.TABS;
    }

    private ArrayList<Game> buildLibrary() {
        ArrayList<Game> lib = new ArrayList<>();
        // Teaches Gson to read dates like "12-26-2026"
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("MM-dd-yyyy");
        JsonDeserializer<LocalDate> dateReader = (json, type, context) -> LocalDate.parse(json.getAsString(), dateFormat);
        Gson file = new GsonBuilder().registerTypeAdapter(LocalDate.class, dateReader).create();
        try{
            Reader reader = new FileReader("src/games.json");
            Game games[] = file.fromJson(reader, Game[].class);
            for(int i = 0; i < games.length; i++){
                lib.add(games[i]);
            }
        }catch (FileNotFoundException e){
            System.err.println("JSON FILE FOR STORING GAMES NOT FOUND!!");
            System.exit(1);
        }
        return lib;
    }
    private ArrayList<Game> filterByType(Type type) {
        ArrayList<Game> result = new ArrayList<Game>();
        if(this.library.isEmpty()){
            return result;
        }
        for(Game game : this.library){
            if(game.getGameType() == type){
                result.add(game);
            }
        }
        return result;
    }

    public ArrayList<Game> getDisplayed() {
        return displayed;
    }

    public void setDisplayed(ArrayList<Game> displayed) {
        this.displayed = displayed;
    }

    public ArrayList<Game> getLibrary(){
        return this.library;
    }
    public void setLibrary(ArrayList<Game> lib){
        this.library = lib;
    }

    public ArrayList<Game> getAdventure() {
        return adventure;
    }

    public void setAdventure(ArrayList<Game> adventure) {
        this.adventure = adventure;
    }

    public ArrayList<Game> getSandbox() {
        return sandbox;
    }

    public void setSandbox(ArrayList<Game> sandbox) {
        this.sandbox = sandbox;
    }

    public ArrayList<Game> getGbs() {
        return gbs;
    }

    public void setGbs(ArrayList<Game> gbs) {
        this.gbs = gbs;
    }

    public ArrayList<Game> getSensei() {
        return sensei;
    }

    public void setSensei(ArrayList<Game> sensei) {
        this.sensei = sensei;
    }

    public int getCursorIterator() {
        return cursorIterator;
    }

    public void setCursorIterator(int cursorIterator) {
        this.cursorIterator = cursorIterator;
    }

    public int getTabIterator() {
        return tabIterator;
    }

    public void setTabIterator(int tabIterator) {
        this.tabIterator = tabIterator;
    }

    public Zone getZone() {
        return zone;
    }

    public void setZone(Zone zone) {
        this.zone = zone;
    }

    public void setTab(int i){
        this.displayed = switch(i){
            case 0 -> adventure;
            case 1 -> sandbox;
            case 2 -> gbs;
            case 3 -> sensei;
            default -> adventure;
        };
        this.cursorIterator = 0;
        this.tabIterator = i;
    }


}