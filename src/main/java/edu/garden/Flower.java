package edu.garden;

import javafx.geometry.Point2D;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Flower implements GardenItem {
    private Circle circle;
    private Pane canvas;

    public Flower(Pane canvas, Point2D position, Color color, boolean movable) {
        this.canvas = canvas;

        circle = new Circle();
        circle.setCenterX(position.getX());
        circle.setCenterY(position.getY());
        circle.setRadius(10);
        circle.setFill(color);
        circle.setStroke(Color.BLACK);
        circle.setStrokeWidth(1);

        canvas.getChildren().add(circle);

        if (movable) {
            enableDrag();
        }
    }

    @Override
    public void draw() {
        if (!canvas.getChildren().contains(circle)) {
            canvas.getChildren().add(circle);
        }
    }

    @Override
    public void move(double dx, double dy) {
        circle.setCenterX(circle.getCenterX() + dx);
        circle.setCenterY(circle.getCenterY() + dy);
    }

    public Circle getCircle() {
        return circle;
    }

    private void enableDrag() {
        final double[] mouse = new double[2];

        circle.setOnMousePressed(e -> {
            mouse[0] = e.getSceneX();
            mouse[1] = e.getSceneY();
        });

        circle.setOnMouseDragged(e -> {
            double dx = e.getSceneX() - mouse[0];
            double dy = e.getSceneY() - mouse[1];
            move(dx, dy);
            mouse[0] = e.getSceneX();
            mouse[1] = e.getSceneY();
        });

        circle.setOnMouseReleased(e -> {
            for (FlowerBed bed : GardenLayout.allBeds) {
                if (bed.containsFlower(this)) {
                    // ✅ Convert coordinates relative to bedPane
                    double sceneX = circle.getCenterX() + canvas.getLayoutX();
                    double sceneY = circle.getCenterY() + canvas.getLayoutY();

                    canvas.getChildren().remove(circle);
                    canvas = bed.getBedPane();

                    circle.setCenterX(sceneX - canvas.getLayoutX());
                    circle.setCenterY(sceneY - canvas.getLayoutY());

                    canvas.getChildren().add(circle);

                    // Add to the bed's children list AFTER coordinate conversion
                    bed.add(this);

                    break;
                }
            }
        });
    }
}
