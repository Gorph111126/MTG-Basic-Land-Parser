import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.text.*;


public class Viewer extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {

        primaryStage.setTitle("MTG Collection Tracker");
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.TOP_LEFT );
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25,25,25,25));


        Text welcomeText = new Text("Welcome");
        welcomeText.setFont(Font.font("times new roman",FontWeight.NORMAL,50));
        grid.add(welcomeText,5,0);


        Label cards = new Label("Cards:");
        grid.add(cards,0,0);


        Button sayHi = new Button();
        HBox hbox = new HBox();
        hbox.setAlignment(Pos.BOTTOM_RIGHT);
        hbox.getChildren().add(sayHi);
        sayHi.setText("say \"Hello World\"");
        sayHi.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                System.out.println("Hello World");
            }
        });
        grid.add(hbox,10,4);


        grid.setGridLinesVisible(true);
        primaryStage.setScene(new Scene(grid, 800, 600));
        primaryStage.show();
    }
}
