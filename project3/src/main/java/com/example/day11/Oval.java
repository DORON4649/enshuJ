package com.example.day11;

import java.awt.*;
import java.awt.geom.*;

public class Oval extends Figure {
    Ellipse2D f;

    @Override
    public void paint(Graphics2D g) {
        // マウスカーソルの位置に楕円周が来るように半径を計算
        double rx = Math.abs(w) * Math.sqrt(2);
        double ry = Math.abs(h) * Math.sqrt(2);

        f = new Ellipse2D.Double(x - rx, y - ry, rx * 2, ry * 2);
        g.setStroke(new BasicStroke(2.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setPaint(color);
        g.draw(f);
    }
}