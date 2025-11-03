package edu.garden;

import javafx.application.Application;
import javafx.geometry.Point2D;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.List;

public class GardenLayout extends Application {

    public static List<FlowerBed> allBeds = new ArrayList<>();

    @Override
    public void start(Stage primaryStage) {
        Pane root = new Pane();
        root.setPrefSize(800, 600);

        // Create one flower bed
        FlowerBed bed = new FlowerBed(root, 200, 150, 300, 200, Color.BURLYWOOD);
        allBeds.add(bed);

        // Add initial flowers to the bed
        Flower f1 = new Flower(bed.getBedPane(), new Point2D(50, 50), Color.RED, false);
        Flower f2 = new Flower(bed.getBedPane(), new Point2D(150, 100), Color.YELLOW, false);
        bed.add(f1);
        bed.add(f2);

        // Create a free-floating flower
        Flower freeFlower = new Flower(root, new Point2D(600, 400), Color.PURPLE, true);

        Scene scene = new Scene(root);
        primaryStage.setTitle("Garden Layout");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
