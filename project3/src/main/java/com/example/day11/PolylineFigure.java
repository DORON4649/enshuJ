package com.example.day11;

import java.awt.*;
import java.awt.geom.*;
import java.util.ArrayList;

public class PolylineFigure extends Figure {
    ArrayList<Point2D.Double> points = new ArrayList<>();
    Point2D.Double previewPoint = null;

    public void addPoint(double px, double py) {
        if (points.isEmpty()) {
            this.x = px;
            this.y = py;
        }
        points.add(new Point2D.Double(px, py));
    }

    public void setPreviewPoint(double px, double py) {
        this.previewPoint = new Point2D.Double(px, py);
    }

    public void clearPreview() {
        this.previewPoint = null;
    }

    @Override
    public void paint(Graphics2D g) {
        if (points.isEmpty()) return;

        Path2D path = new Path2D.Double();
        path.moveTo(points.get(0).x, points.get(0).y);
        for (int i = 1; i < points.size(); i++) {
            path.lineTo(points.get(i).x, points.get(i).y);
        }
        if (previewPoint != null) {
            path.lineTo(previewPoint.x, previewPoint.y);
        }

        g.setStroke(new BasicStroke(2.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setPaint(color);
        g.draw(path);
    }
}