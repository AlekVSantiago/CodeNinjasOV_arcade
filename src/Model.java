import com.google.gson.Gson;

import java.io.*;
import java.nio.file.Files;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;

public class Model{
    private ArrayList<Game> library;
    private ArrayList<Game> displayed;
    private ArrayList<Game> adventure;
    private ArrayList<Game> sandbox;
    private ArrayList<Game> gbs;
    private ArrayList<Game> sensei;
    private int iterator;
    private int tabCursor;

    private Zone zone;
    private Theme theme;

    Model() throws IOException {
        this.library = buildLibrary();
        this.adventure = filterByType(Type.ADVENTURE);
        this.sandbox = filterByType(Type.SANDBOX);
        this.gbs = filterByType(Type.GBS);
        this.sensei = filterByType(Type.SENSEI);
        this.iterator = 0;
        this.zone = Zone.TABS;
    }

    private ArrayList<Game> buildLibrary() {
        ArrayList<Game> lib = new ArrayList<>();
        Gson file = new Gson();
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

    public int getIterator() {
        return iterator;
    }

    public void setIterator(int iterator) {
        this.iterator = iterator;
    }

    public int getTabCursor() {
        return tabCursor;
    }

    public void setTabCursor(int tabCursor) {
        this.tabCursor = tabCursor;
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
        this.iterator = 0;
        this.tabCursor = i;
    }

    public void quickDate(int low, int high, ArrayList<Game> arr){
        if(low < high){
            int pivotLocation = partition(low, high, arr);
            quickDate(low, pivotLocation + 1, arr);
            quickDate(pivotLocation - 1, high, arr);
        }
    }
    public int partition(int low, int high, ArrayList<Game> arr){
        int middleIndex = (high + low) /  2;
        Game pivot = arr.get(middleIndex);
        LocalDate pivotDate = pivot.getReleaseDate();
        Game hold = pivot;


        int left = low + 1;
        int right = high;

        arr.set(middleIndex, arr.get(low));
        arr.set(low, pivot);

        while(left < right){
            LocalDate leftDate = arr.get(left).getReleaseDate();
            LocalDate rightDate = arr.get(right).getReleaseDate();
            if(leftDate.isAfter(pivotDate) || leftDate.isEqual(pivotDate)){
                left++;
            }
            if(rightDate.isBefore(pivotDate) || rightDate.isEqual(pivotDate)){
                right--;
            }
            if(leftDate.isBefore(pivotDate) && rightDate.isAfter(pivotDate)){
                hold = arr.get(left);
                arr.set(left, arr.get(right));
                arr.set(right, hold);
                left++;
                right--;
            }
        }
        hold = arr.get(right);
        arr.set(right, pivot);
        arr.set(low, hold);
        return right;

    }
    public void InsertionSortBelt(ArrayList<Game> arr){
        int i = 0;
        Game hold;
        for(i = 1; i < arr.size(); i++){
            int j = i;
            while(arr.get(j).getBeltColor().getBeltNum() > arr.get(j - 1).getBeltColor().getBeltNum() && j >= 1){
                hold = arr.get(j);
                arr.set(j, arr.get(j - 1));
                arr.set(j - 1, hold);
            }

        }
    }

}