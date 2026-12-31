import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MainController {
    //Initializing variables for all JavaFX Elements from main.fxml
    @FXML private BorderPane root;
    @FXML private ScrollPane scroll;
    @FXML private GridPane grid;
    @FXML private ToggleButton adventure, sandbox, gbs, sensei;

    //Program Model Instance
    private Model model;
    {
        try {
            model = new Model();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /*
        Initialize Tabs in a toggleGroup
     */
    private final ToggleGroup tabs = new ToggleGroup();
    private List<ToggleButton> toggleButtonList;

    private static final int COL = 5; //This variable controls the amount of columns shown on the grid

    private static final int SCROLL_MS = 200;
    private Timeline scrollAnim;

    private Process browser;

    private int sortMode = 0;   // 0 = not sorted, 1 = date, 2 = belt ascending, 3 = belt descending

    @FXML
    void initialize(){
        toggleButtonList = List.of(adventure, sandbox, gbs, sensei);
        for(ToggleButton tog : toggleButtonList){
            tog.setToggleGroup(tabs);
        }
        tabs.selectedToggleProperty().addListener((obs, old, now) -> {
            if (now == null) {
                old.setSelected(true);
                return;
            }
            model.setTab(toggleButtonList.indexOf(now));
            this.model.setDisplayed(mergeSort(0, this.model.getDisplayed().size() - 1, this.model.getDisplayed()));
            sortMode = 1;
            rebuildGrid();
            model.setZone(Zone.TABS);
            drawCursor();
        });
        adventure.setSelected(true);

        root.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            switch (e.getCode()) {
                case LEFT  -> moveLeft();
                case RIGHT -> moveRight();
                case UP    -> moveUp();
                case DOWN  -> moveDown();
                case Z     -> select();
                case B     -> nextSort();
                default    -> { return;
                }
            }
            e.consume();
            drawCursor();
        });
    }

    @FXML
    void rebuildGrid(){
        grid.getChildren().clear();
        ArrayList<Game> cards = this.model.getDisplayed();
        for(int i = 0; i < cards.size(); i++){
            try{
                FXMLLoader loader = new FXMLLoader(getClass().getResource("Game.fxml"));
                VBox card = loader.load();
                loader.<CardController>getController().setData(cards.get(i));
                grid.add(card, i % COL, i / COL);
            }catch (IOException e){
                throw new RuntimeException(e);
            }
        }

    }

    private void moveLeft(){
        if(model.getZone() == Zone.GRID){
            int i = model.getCursorIterator();
            boolean edgeLeft = (i % COL) == 0;
            if(!edgeLeft){
                model.setCursorIterator(i - 1);
            }
        }
        else{
            int tab = model.getTabIterator();
            if(tab > 0){
                model.setTabIterator(tab - 1);
            }
        }
    }

    private void moveRight(){
        if(model.getZone() == Zone.GRID){
            int i = model.getCursorIterator();
            boolean edgeRight = (i % COL) == COL - 1;
            boolean gameAfter = i + 1 < model.getDisplayed().size();
            if(!edgeRight && gameAfter){
                model.setCursorIterator(i + 1);
            }
        }
        else{
            int tab = model.getTabIterator();
            if(tab + 1 < toggleButtonList.size()){
                model.setTabIterator(tab + 1);
            }
        }
    }
    private void moveUp(){
        if(model.getZone() == Zone.GRID){
            int i = model.getCursorIterator();
            boolean firstRow = i < COL;
            if(firstRow){
                model.setZone(Zone.TABS);
                model.setTabIterator(toggleButtonList.indexOf(tabs.getSelectedToggle()));
                model.setCursorIterator(0);
            }
            else{
                model.setCursorIterator(i - COL);
            }
        }
    }

    private void moveDown(){
        if(model.getZone() == Zone.GRID){
            int i = model.getCursorIterator();
            boolean gameBelow = i + COL < model.getDisplayed().size();
            if(gameBelow){
                model.setCursorIterator(i + COL);
            }
        }
        else if(!model.getDisplayed().isEmpty()){
            model.setZone(Zone.GRID);
            model.setCursorIterator(0);
        }
    }

    private void select(){
        try{
            if(model.getZone() == Zone.TABS){
                // The listener in initialize() switches the games
                toggleButtonList.get(model.getTabIterator()).setSelected(true);
            }
            else if(this.model.getZone() == Zone.GRID){
                launchGame();
            }
        }catch(IllegalArgumentException e){
            System.err.println("The Zone enum is NULL??????");
            System.exit(1);
        }
    }

    private void launchGame(){
        ArrayList<Game> games = this.model.getDisplayed();
        int i = this.model.getCursorIterator();
        String title = games.get(i).getTitle();
        String url = games.get(i).getUrl();

        System.out.println("Now Playing " + title + "...");

        boolean noLink = url == null || url.isEmpty();
        boolean alreadyOpen = browser != null && browser.isAlive();
        if(noLink || alreadyOpen){
            return;
        }

        String program;
        if(System.getProperty("os.name").contains("Mac")){
            program = "/Applications/Google Chrome.app/Contents/MacOS/Google Chrome";
        }
        else{
            program = "chromium";
        }
        try{
            ProcessBuilder builder = new ProcessBuilder(
                program,
                "--kiosk",
                "--incognito",
                "--no-first-run",
                "--password-store=basic",
                "--user-data-dir=/tmp/arcade-browser",
                url
            );
            builder.inheritIO();
            browser = builder.start();
        }catch(IOException e){
            System.err.println("Could not open the game: " + e.getMessage());
        }
    }

    // Each press of B moves to the next sort: date, belt ascending, belt descending, then date again
    private void nextSort(){
        if(tabs.getSelectedToggle() == gbs){
            return;
        }

        sortMode++;
        if(sortMode > 3){
            sortMode = 1;
        }

        ArrayList<Game> games = model.getDisplayed();
        switch (sortMode) {
            case 1 -> model.setDisplayed(mergeSort(0, games.size() - 1, games));
            case 2 -> sortbyBelt(true);
            case 3 -> sortbyBelt(false);
        }
        model.setCursorIterator(0);
        rebuildGrid();
    }

    private ArrayList<Game> sortbyBelt(boolean ascending){
        ArrayList<Game>[] arr;
        arr = new ArrayList[10];
        int i;
        for(i = 0; i < arr.length; i++) {
            arr[i] = new ArrayList<Game>();
        }
        ArrayList<Game> gameList = this.model.getDisplayed();
        for(i = 0; i < gameList.size(); i++){
            Game currentGame = gameList.get(i);
           switch (currentGame.getBeltColor()){
               case GBS -> arr[0].add(currentGame);
               case WHITE -> arr[1].add(currentGame);
               case YELLOW -> arr[2].add(currentGame);
               case ORANGE -> arr[3].add(currentGame);
               case GREEN -> arr[4].add(currentGame);
               case BLUE -> arr[5].add(currentGame);
               case PURPLE -> arr[6].add(currentGame);
               case BROWN -> arr[7].add(currentGame);
               case RED -> arr[8].add(currentGame);
               case BLACK -> arr[9].add(currentGame);
               default -> {
                   System.err.println("Belt not found for a game");
                   System.exit(1);
               }
           }
        }
        gameList.clear();
        for(i = 0; i < arr.length; i++){
            // Descending empties the buckets from the last belt to the first
            int bucket = i;
            if(!ascending){
                bucket = arr.length - 1 - i;
            }
            for(Game g : arr[bucket]){
                gameList.add(g);
            }
        }
        return gameList;
    }

    private ArrayList<Game> mergeSort(int low, int high, ArrayList<Game> arr){
        ArrayList<Game> result = new ArrayList<Game>();
        if(low < high){
            int mid = (high + low) / 2;
            ArrayList<Game> left = mergeSort(low, mid, arr);
            ArrayList<Game> right = mergeSort(mid + 1, high, arr);
            return merge(left, right);
        }
        if(low == high){
            result.add(arr.get(low));
        }
        return result;
    }
    private ArrayList<Game> merge(ArrayList<Game> left, ArrayList<Game> right){
        ArrayList<Game> result = new ArrayList<Game>();
        int li = 0;
        int ri = 0;
        while(li < left.size() && ri < right.size()){
            Game leftGame = left.get(li);
            Game rightGame = right.get(ri);
            LocalDate leftDate = leftGame.getReleaseDate();
            LocalDate rightDate = rightGame.getReleaseDate();
            if(leftDate.isAfter(rightDate) || leftDate.isEqual(rightDate)){
                result.add(leftGame);
                li++;
            }
            else{
                result.add(rightGame);
                ri++;
            }
        }
        while(li < left.size() && !(ri < right.size())){
            Game leftGame = left.get(li);
            result.add(leftGame);
            li++;
        }
        while(!(li < left.size()) && ri < right.size()){
            Game rightGame = right.get(ri);
            result.add(rightGame);
            ri++;
        }
        return result;
    }


    private void drawCursor(){
        for(ToggleButton tab : toggleButtonList){
            tab.getStyleClass().removeAll("cursor");
        }
        for(Node card : grid.getChildren()){
            card.getStyleClass().removeAll("cursor");
        }

        if(model.getZone() == Zone.TABS){
            toggleButtonList.get(model.getTabIterator()).getStyleClass().add("cursor");
        }
        else{
            grid.getChildren().get(model.getCursorIterator()).getStyleClass().add("cursor");
        }
        scrollToCursor();
    }

    private void scrollToCursor(){
        if(scrollAnim != null){
            scrollAnim.stop();
        }
        double visibleHeight = scroll.getViewportBounds().getHeight();
        double extraHeight = grid.getHeight() - visibleHeight;

        if(model.getZone() == Zone.TABS || extraHeight <= 0){
            scroll.setVvalue(0);
            return;
        }

        Node card = grid.getChildren().get(model.getCursorIterator());
        double cardMiddle = card.getBoundsInParent().getCenterY();
        double target = (cardMiddle - visibleHeight / 2) / extraHeight;

        target = Math.max(0, Math.min(1, target));

        scrollAnim = new Timeline(
            new KeyFrame(Duration.millis(SCROLL_MS),
                new KeyValue(scroll.vvalueProperty(), target, Interpolator.EASE_OUT))
        );
        scrollAnim.play();
    }

}
