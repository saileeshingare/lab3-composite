package edu.garden;

import javafx.geometry.Point2D;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Flower implements IComposite {

    private Circle circle;
    private boolean movable;
    private FlowerBed parentBed = null;

    public Flower(Point2D position, Color color, boolean movable) {
        this.movable = movable;
        circle = new Circle();
        circle.setCenterX(position.getX());
        circle.setCenterY(position.getY());
        circle.setRadius(15);
        circle.setFill(color);
        circle.setStroke(Color.BLACK);
    }

    public Circle getCircle() {
        return circle;
    }

    public FlowerBed getParentBed() {
        return parentBed;
    }

    public void setParentBed(FlowerBed bed) {
        this.parentBed = bed;
    }

    @Override
    public void move(double dx, double dy) {
        if (movable) {
            circle.setCenterX(circle.getCenterX() + dx);
            circle.setCenterY(circle.getCenterY() + dy);
        }
    }

    @Override
    public boolean isInNode(Point2D point) {
        double dx = point.getX() - circle.getCenterX();
        double dy = point.getY() - circle.getCenterY();
        return Math.sqrt(dx*dx + dy*dy) <= circle.getRadius();
    }

    @Override
    public void add(IComposite child) {
    }

    @Override
    public void remove(IComposite child) {
    }
}
