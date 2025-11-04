package edu.garden;

import javafx.application.Application;
import javafx.geometry.Point2D;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class GardenLayout extends Application {

    private Pane gardenPane;
    private Flower flower;
    private FlowerBed bed;

    private IComposite selectedObject = null;
    private double lastX, lastY;

    @Override
    public void start(Stage primaryStage) {
        gardenPane = new Pane();
        gardenPane.setPrefSize(800, 600);

        // Create rectangle (bed)
        bed = new FlowerBed(new Point2D(300, 200), 180, 120);
        gardenPane.getChildren().add(bed.getRectangle());

        // Create circle (flower)
        flower = new Flower(new Point2D(100, 100), Color.RED, true);
        gardenPane.getChildren().add(flower.getCircle());

        gardenPane.setOnMousePressed(this::handleMousePressed);
        gardenPane.setOnMouseDragged(this::handleMouseDragged);
        gardenPane.setOnMouseReleased(this::handleMouseReleased);

        Scene scene = new Scene(gardenPane);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Garden Layout - Circle in Rectangle");
        primaryStage.show();
    }

    private void handleMousePressed(MouseEvent event) {
        Point2D click = new Point2D(event.getX(), event.getY());
        selectedObject = null;

        if (flower.getCircle().contains(click)) {
            selectedObject = flower;
            if (flower.getParentBed() != null) {
                flower.getParentBed().remove(flower);
                flower.setParentBed(null);
            }
        } else if (bed.getRectangle().contains(click)) {
            selectedObject = bed;
        }

        lastX = event.getX();
        lastY = event.getY();
    }

    private void handleMouseDragged(MouseEvent event) {
        double dx = event.getX() - lastX;
        double dy = event.getY() - lastY;

        if (selectedObject != null) {
            selectedObject.move(dx, dy);
        }

        lastX = event.getX();
        lastY = event.getY();
    }

    private void handleMouseReleased(MouseEvent event) {
        if (flower != null) {
            Point2D pos = new Point2D(flower.getCircle().getCenterX(),
                                      flower.getCircle().getCenterY());
            if (bed.isInNode(pos)) {
                bed.add(flower);
            } else if (flower.getParentBed() != null) {
                flower.getParentBed().remove(flower);
                flower.setParentBed(null);
            }
        }
        selectedObject = null;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
