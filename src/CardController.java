import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;

public class CardController {
    @FXML VBox cardRoot;
    @FXML Label title;
    @FXML Label author;
    @FXML Label release;
    @FXML ImageView thumbnail;

    public void setData(Game g){
        title.setText(g.getTitle());
        author.setText(g.getAuthor());
        //release.setText(g.getReleaseDate().toString());

        String path = g.getImagePath();
        if (path != null && getClass().getResource(path) != null) {
            thumbnail.setImage(new Image(getClass().getResource(path).toExternalForm()));
        } else {
            thumbnail.getImage();
        }
        //cardRoot.getStyleClass().add("card");
        cardRoot.getStyleClass().add("card-" + g.getBeltColor());
    }
}
