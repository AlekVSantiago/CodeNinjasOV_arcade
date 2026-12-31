import com.google.gson.annotations.SerializedName;
import java.time.LocalDate;
import java.util.ArrayList;

public class Game {
    private String title;
    private Type gameType;
    private String author;
    private String imagePath;
    private String url;
    @SerializedName(value = "releaseDate", alternate = {"LocalDate"})   // key names allowed in games.json
    private LocalDate releaseDate;
    private Belt beltColor;
    private boolean twoPlayer;
    private Genre genre;
    private ArrayList<Tag> tags;

    Game(String title, String author, String imagePath, String url, LocalDate releaseDate, Genre genre, boolean twoPlayer, ArrayList<Tag> tags, Belt beltColor, Type gameType) {
        this.gameType = gameType;
        this.title = title;
        this.author = author;
        this.imagePath = imagePath;
        this.url = url;
        this.releaseDate = releaseDate;
        this.twoPlayer = twoPlayer;
        this.beltColor = beltColor;
        this.genre = genre;
        this.tags = tags;
    }
    public String getTitle(){
        return this.title;
    }
    public void setTitle(String n){
        this.title = n;
    }
    public String getAuthor(){
        return this.author;
    }
    public void setAuthor(String auth){
        this.author = auth;
    }
    public String getImagePath(){
        return this.imagePath;
    }
    public void setImagePath(String image){
        this.imagePath = image;
    }
    public LocalDate getReleaseDate(){
        return this.releaseDate;
    }
    public void setReleaseDate(LocalDate release){
        this.releaseDate = release;
    }
    public Belt getBeltColor() {
        return beltColor;
    }
    public void setBeltColor(Belt beltColor) {
        this.beltColor = beltColor;
    }
    public boolean isTwoPlayer() {
        return twoPlayer;
    }
    public void setTwoPlayer(boolean twoPlayer) {
        this.twoPlayer = twoPlayer;
    }
    public Genre getGenre() {
        return genre;
    }
    public void setGenre(Genre genre) {
        this.genre = genre;
    }
    public ArrayList<Tag> getTags() {
        return tags;
    }
    public void setTags(ArrayList<Tag> tags) {
        this.tags = tags;
    }
    public Type getGameType() {
        return gameType;
    }
    public void setGameType(Type gameType) {
        this.gameType = gameType;
    }
    public String getUrl() {
        return url;
    }
    public void setUrl(String url) {
        this.url = url;
    }
}
