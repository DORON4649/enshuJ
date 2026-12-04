package com.example.day11;

import java.awt.*;
import java.awt.geom.*;

public class Rect extends Figure {
    Rectangle2D f;

    @Override
    public void paint(Graphics2D g) {
        double rx = Math.min(x, x + w);
        double ry = Math.min(y, y + h);
        double rw = Math.abs(w);
        double rh = Math.abs(h);

        f = new Rectangle2D.Double(rx, ry, rw, rh);
        g.setStroke(new BasicStroke(2.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setPaint(color);
        g.draw(f);
    }
}