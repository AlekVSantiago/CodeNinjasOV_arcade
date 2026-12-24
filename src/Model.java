import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDate;
import java.util.ArrayList;

public class Model{
    private ArrayList<Game> library;
    private ArrayList<Game> displayed;
    private ArrayList<Game> adventure;
    private ArrayList<Game> sandbox;
    private ArrayList<Game> gbs;
    private ArrayList<Game> sensei;
    private int iterator;

    private Zone zone;
    private Theme theme;

    Model() throws IOException {
        File file = new File("games.json");
        String raw = Files.readString(file.toPath());
        this.library = buildLibrary(raw);
        this.adventure = filterByType(Type.ADVENTURE);
        this.sandbox = filterByType(Type.SANDBOX);
        this.gbs = filterByType(Type.GBS);
        this.sensei = filterByType(Type.SENSEI);
        this.iterator = 0;
    }

    private ArrayList<Game> buildLibrary(String raw) {
        ArrayList<Game> result = new ArrayList<>();
        Game newGame;
        String[] objStrArr = raw.split("},");
        String title = "", author = "", imagePath = "", url = "";
        Type type;
        LocalDate releaseDate;
        Belt belt;
        boolean twoPlayer;
        Genre genre;
        ArrayList<Tag> tags;
        for(String strObj : objStrArr){
            String[] fieldStrArr = strObj.split(",");
            for(String strField : fieldStrArr){
                String[] fieldArr = strField.split(":");
                switch (fieldArr[0].toLowerCase()){
                    case "title" : title = fieldArr[1];
                    case "type" : type = Controller.parseType(fieldArr[1]);
                    case "author" : author = fieldArr[1];
                    case "imagePath" : imagePath = fieldArr[1];
                    case "url" : url = fieldArr[1];
                    case "releasedate" : releaseDate = LocalDate.parse(fieldArr[1]);
                    case "belt" : belt = Controller.parseBelt(fieldArr[1]);
                    case "twoplayer" : twoPlayer = Controller.twoPlayerStringReader(fieldArr[1]);
                    case "genre" : tags = Controller.tagStringReader(fieldArr[1]);
                    default: System.err.println("you've met with a terrible fate");
                }
            }
            newGame = new Game(title, author, imagePath, url, releaseDate, genre, twoPlayer, tags, belt, type);
        }
        return result;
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

    public void setTab(int i){
        this.displayed = switch(i){
            case 0 -> adventure;
            case 1 -> sandbox;
            case 2 -> gbs;
            case 3 -> sensei;
            default -> adventure;
        };
        this.iterator = 0;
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