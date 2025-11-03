package edu.garden;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import java.util.ArrayList;
import java.util.List;

public class FlowerBed implements GardenItem {
    private Pane bedPane;
    private Rectangle rect;
    private List<GardenItem> children;
    private double mouseX, mouseY;

    public FlowerBed(Pane parent, double x, double y, double width, double height, Color color) {
        bedPane = new Pane();
        bedPane.setLayoutX(x);
        bedPane.setLayoutY(y);

        rect = new Rectangle(0, 0, width, height);
        rect.setFill(color);

        bedPane.getChildren().add(rect);
        children = new ArrayList<>();

        parent.getChildren().add(bedPane);
        enableDrag();
    }

    public void add(GardenItem item) {
        if (!children.contains(item)) {
            children.add(item);
        }
    }

    @Override
    public void draw() {
        for (GardenItem item : children) {
            item.draw();
        }
    }

    private void enableDrag() {
        bedPane.setOnMousePressed(e -> {
            mouseX = e.getSceneX();
            mouseY = e.getSceneY();
        });

        bedPane.setOnMouseDragged(e -> {
            double dx = e.getSceneX() - mouseX;
            double dy = e.getSceneY() - mouseY;
            move(dx, dy);
            mouseX = e.getSceneX();
            mouseY = e.getSceneY();
        });
    }

    @Override
    public void move(double dx, double dy) {
        bedPane.setLayoutX(bedPane.getLayoutX() + dx);
        bedPane.setLayoutY(bedPane.getLayoutY() + dy);
        // children do NOT need explicit move because they are inside bedPane
    }

    public Pane getBedPane() {
        return bedPane;
    }

    public boolean containsFlower(Flower flower) {
        double x = flower.getCircle().getCenterX() + bedPane.getLayoutX();
        double y = flower.getCircle().getCenterY() + bedPane.getLayoutY();
        return x >= bedPane.getLayoutX() && x <= bedPane.getLayoutX() + rect.getWidth()
            && y >= bedPane.getLayoutY() && y <= bedPane.getLayoutY() + rect.getHeight();
    }
}
