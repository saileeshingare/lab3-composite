package edu.garden;

import javafx.geometry.Point2D;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.List;

public class FlowerBed implements IComposite {

    private Rectangle rectangle;
    private List<IComposite> children = new ArrayList<>();

    public FlowerBed(Point2D position, double width, double height) {
        rectangle = new Rectangle(width, height, Color.BROWN);
        rectangle.setX(position.getX());
        rectangle.setY(position.getY());
        rectangle.setStroke(Color.BLACK);
    }

    public Rectangle getRectangle() {
        return rectangle;
    }

    @Override
    public void move(double dx, double dy) {
        rectangle.setX(rectangle.getX() + dx);
        rectangle.setY(rectangle.getY() + dy);

        for (IComposite child : children) {
            child.move(dx, dy);
        }
    }

    @Override
    public boolean isInNode(Point2D point) {
        return rectangle.contains(point);
    }

    @Override
    public void add(IComposite child) {
        if (!children.contains(child)) {
            children.add(child);
            if (child instanceof Flower) {
                ((Flower) child).setParentBed(this);
            }
        }
    }

    @Override
    public void remove(IComposite child) {
        children.remove(child);
        if (child instanceof Flower) {
            ((Flower) child).setParentBed(null);
        }
    }

    public List<IComposite> getChildren() {
        return children;
    }
}
