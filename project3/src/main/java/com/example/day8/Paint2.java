package com.example.day8;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Paint2 extends JFrame {
    public static void main(String[] args) {
        int maxObjects = 9999;
        if (args.length > 0) {
            try {
                maxObjects = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {}
        }

        Paint2 p = new Paint2();
        p.setTitle("ペイントツールもどき");

        JLabel countLabel = new JLabel("図形の数: 0 / " + maxObjects + "  ");
        countLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

        PaintCanvas canvas = new PaintCanvas(maxObjects, countLabel);

        //ツールバー
        JPanel topPanel = new JPanel(new BorderLayout());
        JPanel toolPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton btnCircle = new JButton("円");
        JButton btnRect = new JButton("四角");
        JButton btnSelect = new JButton("範囲選択");
        JButton btnUndo = new JButton("Undo");
        JButton btnDelete = new JButton("選択削除");

        // ツール番号を再割り当て（0:円, 1:四角, 2:範囲選択）
        btnCircle.addActionListener(e -> canvas.setTool(0));
        btnRect.addActionListener(e -> canvas.setTool(1));
        btnSelect.addActionListener(e -> canvas.setTool(2));
        btnUndo.addActionListener(e -> canvas.undo());
        btnDelete.addActionListener(e -> canvas.deleteSelected());

        toolPanel.add(btnCircle);
        toolPanel.add(btnRect);
        toolPanel.add(btnSelect);
        toolPanel.add(btnUndo);
        toolPanel.add(btnDelete);

        topPanel.add(toolPanel, BorderLayout.WEST);
        topPanel.add(countLabel, BorderLayout.EAST);

        p.getContentPane().add(topPanel, BorderLayout.NORTH);
        canvas.setBackground(Color.WHITE);
        p.getContentPane().add(canvas, BorderLayout.CENTER);
        p.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        p.setSize(900, 600);
        p.setLocationRelativeTo(null);
        p.setVisible(true);
    }
}