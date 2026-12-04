package com.example.day11;

import java.awt.*;

public class Figure extends Coord {
    Color color;
    double w, h;

    Figure() {
        color = Color.BLACK;
    }

    public void paint(Graphics2D g) {}

    public void setWH(double w, double h) {
        this.w = w;
        this.h = h;
    }
}