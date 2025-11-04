package edu.garden;

import javafx.geometry.Point2D;

public interface IComposite {
    void move(double dx, double dy);
    boolean isInNode(Point2D point);
    void add(IComposite child);
    void remove(IComposite child);
}
