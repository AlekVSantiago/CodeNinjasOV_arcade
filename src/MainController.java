import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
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
        });
        adventure.setSelected(true);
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



}
