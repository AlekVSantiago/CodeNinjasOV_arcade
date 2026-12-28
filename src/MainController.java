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
import java.util.ArrayList;
import java.util.List;

public class MainController {
    @FXML private BorderPane root;
    @FXML private ScrollPane scroll;
    @FXML private GridPane grid;
    @FXML private ToggleButton adventure, sandbox, gbs, sensei;

    private Model model;
    {
        try {
            model = new Model();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private final ToggleGroup tabs = new ToggleGroup();
    private List<ToggleButton> toggleButtonList;
    private static final int COL = 5;
    private static final int SCROLL_MS = 200;   // bigger is slower
    private Timeline scrollAnim;

    @FXML
    void initialize(){
        toggleButtonList = List.of(adventure, sandbox, gbs, sensei);
        for(ToggleButton tog : toggleButtonList){
            tog.setToggleGroup(tabs);
        }
        tabs.selectedToggleProperty().addListener((obs, old, now) -> {
            if (now == null) { old.setSelected(true); return; }
            model.setTab(toggleButtonList.indexOf(now));
            rebuildGrid();
            model.setZone(Zone.TABS);
            drawCursor();
        });
        adventure.setSelected(true);

        // Sees every key before the buttons and ScrollPane do
        root.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            switch (e.getCode()) {
                case LEFT  -> moveLeft();
                case RIGHT -> moveRight();
                case UP    -> moveUp();
                case DOWN  -> moveDown();
                case Z     -> select();
                default    -> { return; }
            }
            e.consume();
            drawCursor();
        });
    }

    @FXML
    void rebuildGrid(){
        grid.getChildren().clear();
        ArrayList<Game> cards = model.getDisplayed();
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
            int i = model.getIterator();
            boolean edgeLeft = (i % COL) == 0;
            if(!edgeLeft){
                model.setIterator(i - 1);
            }
        }
        else{
            int tab = model.getTabCursor();
            if(tab > 0){
                model.setTabCursor(tab - 1);
            }
        }
    }

    private void moveRight(){
        if(model.getZone() == Zone.GRID){
            int i = model.getIterator();
            boolean edgeRight = (i % COL) == COL - 1;
            boolean gameAfter = i + 1 < model.getDisplayed().size();
            if(!edgeRight && gameAfter){
                model.setIterator(i + 1);
            }
        }
        else{
            int tab = model.getTabCursor();
            if(tab + 1 < toggleButtonList.size()){
                model.setTabCursor(tab + 1);
            }
        }
    }

    private void moveUp(){
        if(model.getZone() == Zone.GRID){
            int i = model.getIterator();
            boolean firstRow = i < COL;
            if(firstRow){
                // Start on the tab that is open
                model.setZone(Zone.TABS);
                model.setTabCursor(toggleButtonList.indexOf(tabs.getSelectedToggle()));
                model.setIterator(0);
            }
            else{
                model.setIterator(i - COL);
            }
        }
    }

    private void moveDown(){
        if(model.getZone() == Zone.GRID){
            int i = model.getIterator();
            boolean gameBelow = i + COL < model.getDisplayed().size();
            if(gameBelow){
                model.setIterator(i + COL);
            }
        }
        else if(!model.getDisplayed().isEmpty()){
            model.setZone(Zone.GRID);
            model.setIterator(0);
        }
    }

    private void select(){
        if(model.getZone() == Zone.TABS){
            // The listener in initialize() switches the games
            toggleButtonList.get(model.getTabCursor()).setSelected(true);
        }
        // GRID: launching the game goes here later
    }

    private void drawCursor(){
        for(ToggleButton tab : toggleButtonList){
            tab.getStyleClass().removeAll("cursor");
        }
        for(Node card : grid.getChildren()){
            card.getStyleClass().removeAll("cursor");
        }

        if(model.getZone() == Zone.TABS){
            toggleButtonList.get(model.getTabCursor()).getStyleClass().add("cursor");
        }
        else{
            grid.getChildren().get(model.getIterator()).getStyleClass().add("cursor");
        }
        scrollToCursor();
    }

    // Keeps the highlighted game's row in the middle of the screen when it can
    private void scrollToCursor(){
        // Stop the last glide so two never fight over the scroll position
        if(scrollAnim != null){
            scrollAnim.stop();
        }

        double visibleHeight = scroll.getViewportBounds().getHeight();
        double extraHeight = grid.getHeight() - visibleHeight;   // how much doesn't fit on screen

        if(model.getZone() == Zone.TABS || extraHeight <= 0){
            scroll.setVvalue(0);
            return;
        }

        Node card = grid.getChildren().get(model.getIterator());
        double cardMiddle = card.getBoundsInParent().getCenterY();
        double target = (cardMiddle - visibleHeight / 2) / extraHeight;

        // vvalue goes from 0 (top) to 1 (bottom)
        target = Math.max(0, Math.min(1, target));

        // Glides from wherever the scroll is now to the target
        scrollAnim = new Timeline(
            new KeyFrame(Duration.millis(SCROLL_MS),
                new KeyValue(scroll.vvalueProperty(), target, Interpolator.EASE_OUT))
        );
        scrollAnim.play();
    }

}
