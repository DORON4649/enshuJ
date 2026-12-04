package com.example.day11;

import javax.swing.*;
import java.awt.*;

public class Paint4 extends JFrame {
    JButton clearBtn, endBtn, undoBtn, redoBtn, exportBtn;
    ButtonGroup bg, colorBg;
    JRadioButton r1, r2, r3, r4, r5, r6, r7;
    JRadioButton cBlack, cRed, cBlue, cGreen;

    public static void main(String[] args) {
        Paint4 p = new Paint4();
        PaintCanvas canvas;
        String fname = null;
        if (args.length == 1) fname = args[0];

        p.setTitle("Paint4");
        canvas = new PaintCanvas(p, fname);
        canvas.setBackground(Color.WHITE);

        JToolBar toolBar = new JToolBar(JToolBar.VERTICAL);
        toolBar.setFloatable(false);

        // 図形選択ラジオボタン
        toolBar.add(new JLabel("【図形】"));
        p.r1 = new JRadioButton("丸", true);
        p.r2 = new JRadioButton("円");
        p.r3 = new JRadioButton("四角");
        p.r4 = new JRadioButton("線");
        p.r5 = new JRadioButton("楕円");
        p.r6 = new JRadioButton("折れ線");
        p.r7 = new JRadioButton("ペン");

        p.bg = new ButtonGroup();
        p.bg.add(p.r1);
        p.bg.add(p.r2);
        p.bg.add(p.r3);
        p.bg.add(p.r4);
        p.bg.add(p.r5);
        p.bg.add(p.r6);
        p.bg.add(p.r7);

        toolBar.add(p.r1);
        toolBar.add(p.r2);
        toolBar.add(p.r3);
        toolBar.add(p.r4);
        toolBar.add(p.r5);
        toolBar.add(p.r6);
        toolBar.add(p.r7);

        toolBar.addSeparator();

        // 色選択ラジオボタン
        toolBar.add(new JLabel("【色】"));
        p.cBlack = new JRadioButton("黒", true);
        p.cRed = new JRadioButton("赤");
        p.cBlue = new JRadioButton("青");
        p.cGreen = new JRadioButton("緑");

        p.colorBg = new ButtonGroup();
        p.colorBg.add(p.cBlack);
        p.colorBg.add(p.cRed);
        p.colorBg.add(p.cBlue);
        p.colorBg.add(p.cGreen);

        toolBar.add(p.cBlack);
        toolBar.add(p.cRed);
        toolBar.add(p.cBlue);
        toolBar.add(p.cGreen);

        toolBar.addSeparator();

        // 操作ボタン
        p.undoBtn = new JButton("Undo");
        p.redoBtn = new JButton("Redo");
        p.exportBtn = new JButton("画像保存");
        p.clearBtn = new JButton("消去");
        p.endBtn = new JButton("終了");

        p.undoBtn.addActionListener(canvas);
        p.redoBtn.addActionListener(canvas);
        p.exportBtn.addActionListener(canvas);
        p.clearBtn.addActionListener(canvas);
        p.endBtn.addActionListener(canvas);

        toolBar.add(p.undoBtn);
        toolBar.add(p.redoBtn);
        toolBar.add(p.exportBtn);
        toolBar.add(p.clearBtn);
        toolBar.add(p.endBtn);

        p.getContentPane().add(toolBar, BorderLayout.EAST);
        p.getContentPane().add(canvas, BorderLayout.CENTER);

        p.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        p.setSize(950, 650);
        p.setLocationRelativeTo(null);
        p.setVisible(true);
    }
}