import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.shape.Rectangle;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;

public class HelloApplication extends Application {
    ArrayList<ArrayList<VBox>> gameBoxArr = new ArrayList<ArrayList<VBox>>();
    GridPane workingGrid;
    int rowNumber; 
    int currRow = 0;
    int currCol = 0;

    public void start(Stage stage) throws Exception {

	// Initialize the controller instance
        Controller controller = new Controller();

        BorderPane root = new BorderPane();

        VBox topBox = new VBox();
        HBox buttonBox = new HBox();
	VBox questBox = new VBox();
	VBox freeBox = new VBox();
	VBox buildBox = new VBox();
	VBox senseiBox = new VBox(); 
        VBox GridBox = new VBox(); 
	VBox sortSelection = new VBox(10); 
	VBox beltSortBox = new VBox(); 
	VBox authorSortBox = new VBox(); 
	VBox releaseSortBox = new VBox();

        Label appTitle = new Label("Code Ninjas ARCADE");
	Label questLabel = new Label("Quest");
	Label sandBoxLabel = new Label("FreeStyle");
	Label senseiLabel = new Label("Sensei");
	Label buildLabel = new Label("GBS");
	Label beltSortLabel = new Label("Belt");
	Label releaseSortLabel = new Label("Release Date");
	Label authorSortLabel = new Label("Author");

        topBox.setSpacing(20);
        topBox.getChildren().addAll(appTitle, buttonBox);

        buttonBox.getChildren().addAll(questBox, freeBox, buildBox, senseiBox);
        buttonBox.setSpacing(40);
        buttonBox.setAlignment(Pos.TOP_CENTER);

        gridBox.setSpacing(0);
        gridBox.getStyleClass().add("main-box");
        gridBox.getChildren().addAll(topBox);
        gridBox.getChildren().add(gameScroll);
        gridBox.setPadding(new Insets(0));
        gridBox.setSpacing(0);
        gridBox.setAlignment(Pos.TOP_LEFT);

        ScrollPane gameScroll = new ScrollPane(controller.getDisplayGrid);

        root.setCenter(mainBox);

        VBox.setMargin(topBox, new Insets(20, 15, 0, 15));

	sortSelection.getChildren().addAll(beltSortLabel, authorSortLabel, releaseSortLabel);
	
        populateGrid(controller.getModel().getCurrGames(), column);

        gameScroll.setFitToWidth(true);
        gameScroll.setFitToHeight(true);

        stage.setTitle("Code Ninjas OV ARCADE");
        stage.setFullScreen(true);
        stage.setScene(scene);
        stage.show();
    }
    /*
    This will create the thumbnail GUI to represent the Game
     */
    public VBox thumbnailBuilder(CreateGame game){
        /*
            Initializing all components
         */
        VBox contentBox = new VBox(); //Main box that everything is in
        VBox topLabelBox = new VBox();
        VBox bottomLabelBox = new VBox();

        Label authorLabel = new Label(game.getAuthor().replace("-", " ") + "'s");
        Label nameLabel = new Label(game.getName().replace("-", " "));
        Label releaseLabel = new Label(game.getReleaseDate().toString());
        Rectangle recPicture = new Rectangle(200, 130);
        recPicture.getStyleClass().add("rectangle");

        contentBox.setMinSize(260, 300);
        contentBox.setMaxSize(260, 300);
        contentBox.setSpacing(20);
        contentBox.setAlignment(Pos.CENTER);
        topLabelBox.setAlignment(Pos.BOTTOM_LEFT);
        topLabelBox.setSpacing(0);


        VBox.setMargin(topLabelBox, new Insets(5, 0, 0, 7));
        VBox.setMargin(bottomLabelBox, new Insets(0, 0, 0, 7));

        bottomLabelBox.setAlignment(Pos.TOP_LEFT);



        /*
            Initialize Styling
         */
        contentBox.getStyleClass().add("content-box");
	/*TODO Look over this for the new StyleSheet*/
        switch (game.getBeltColor()){
            case WHITE -> contentBox.getStyleClass().add("white-belt");
            case YELLOW -> contentBox.getStyleClass().add("yellow-belt");
            case ORANGE -> contentBox.getStyleClass().add("orange-belt");
            case GREEN -> contentBox.getStyleClass().add("green-belt");
            case BLUE -> contentBox.getStyleClass().add("blue-belt");
            case PURPLE -> contentBox.getStyleClass().add("purple-belt");
            case BROWN -> contentBox.getStyleClass().add("brown-belt");
            case RED -> contentBox.getStyleClass().add("red-belt");
            case BLACK -> contentBox.getStyleClass().add("black-belt");
            default -> contentBox.getStyleClass().add("gbs");
        }

        nameLabel.setWrapText(true);
        nameLabel.setPadding(new Insets(0));
        releaseLabel.getStyleClass().add("release");

        topLabelBox.getChildren().addAll(authorLabel, nameLabel);
        bottomLabelBox.getChildren().add(releaseLabel);
        contentBox.getChildren().addAll(topLabelBox, recPicture, bottomLabelBox);
        return contentBox;

    }
    /*
     *
     *
     *END OF THE MAIN START METHOD
     *
     *
     * */


    /*
     *
     *
     * APPLICATION METHODS
     *
     *
     * */

    //POPULATING THE GRID
    public void populateGrid(ArrayList<CreateGame> gameArr, int colNum){ this.workingGrid = new GridPane();
        ArrayList<VBox> rowArray = new ArrayList<>();
        workingGrid.setAlignment(Pos.TOP_CENTER);
        workingGrid.setHgap(20);
        workingGrid.setVgap(10);
        int row = 0;
        int col = 0;
        for(int i = 0; i < gameArr.size(); i++){
            VBox currBox = thumbnailBuilder(gameArr.get(i));
            rowArray.add(currBox);
            workingGrid.add(currBox, col, row);
            if(col == colNum){
                this.gameBoxArr.add(rowArray);
                rowArray = new ArrayList<VBox>();
                row++;
                col = 0;
            }
            else{
                col++;
            }
        }
        if(!rowArray.isEmpty()){
            this.gameBoxArr.add(rowArray);
        }

    }
   
    public ArrayList<VBox> populateArray(ArrayList<CreateGame> gameArr){
        ArrayList<VBox> result = new ArrayList<>();
        for(int i = 0; i < gameArr.size(); i++){
            result.add(thumbnailBuilder(gameArr.get(i)));
        }
        return result;
    }
    public ArrayList<VBox> populateSelectionArray(ArrayList<CreateGame> gameArr){
        ArrayList<VBox> result = new ArrayList<>();
        for(int i = 0; i < gameArr.size(); i++){
            result.add(thumbnailBuilder(gameArr.get(i)));
        }
        return result;
    }
}

        /*
            REFERENCES

                ----------------Scrolling the ScrolePane with controls-------------
                scrollPane.setVvalue(scrollPane.getVvalue() + 0.1); // scroll down
                scrollPane.setVvalue(scrollPane.getVvalue() - 0.1); // scroll up



                ----------------KeyCode Pressing and releasing---------------------
                boolean isHeld = false;


                ----------------Scrolling the ScrolePane with controls-------------
               boolean isHeld = false;

                scene.setOnKeyPressed(event -> {
                    if(event.getCode() == KeyCode.A){
                        isHeld = true;
                    }
                });
                scene.setOnKeyReleased(event -> {
                    if(event.getCode() == KeyCode.A){
                        isHeld = false;
                    }
                });
         */
