package com.example.day11;

import java.util.*;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import java.io.*;

public class PaintCanvas extends JPanel implements MouseListener, MouseMotionListener, ActionListener {
    Figure obj = null;
    PolylineFigure currentPoly = null;
    double x, y;
    Paint4 p4;
    ArrayList<Figure> objList;
    Stack<Figure> undoStack = new Stack<>(); // Redo用スタック
    int mode = 0; // 1:丸, 2:ドラッグ図形, 3:折れ線, 4:フリーハンド

    PaintCanvas(Paint4 p, String fname) {
        this.p4 = p;
        objList = new ArrayList<>();
        addMouseListener(this);
        addMouseMotionListener(this);
        if (fname != null) load(fname);
    }

    // 現在選択されている色を取得
    private Color getSelectedColor() {
        if (p4.cRed.isSelected()) return Color.RED;
        if (p4.cBlue.isSelected()) return Color.BLUE;
        if (p4.cGreen.isSelected()) return new Color(0, 150, 0);
        return Color.BLACK;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        Point2D p = e.getPoint();
        x = p.getX();
        y = p.getY();

        // 折れ線モード（クリックごとに頂点追加、右クリックで確定）
        if (p4.r6.isSelected()) {
            if (SwingUtilities.isRightMouseButton(e) || e.getClickCount() == 2) {
                if (currentPoly != null) {
                    currentPoly.clearPreview();
                    objList.add(currentPoly);
                    undoStack.clear();
                    currentPoly = null;
                    mode = 0;
                    repaint();
                }
                return;
            }
            if (currentPoly == null) {
                currentPoly = new PolylineFigure();
                currentPoly.color = getSelectedColor();
                mode = 3;
            }
            currentPoly.addPoint(x, y);
            repaint();
            return;
        } else if (currentPoly != null) {
            // 折れ線作成途中で別ツールに切り替えた場合は確定させる
            currentPoly.clearPreview();
            objList.add(currentPoly);
            undoStack.clear();
            currentPoly = null;
        }

        if (p4.r1.isSelected()) { // 丸
            mode = 1;
            obj = new Dot();
        } else if (p4.r2.isSelected()) { // 円
            mode = 2;
            obj = new Circle();
        } else if (p4.r3.isSelected()) { // 四角
            mode = 2;
            obj = new Rect();
        } else if (p4.r4.isSelected()) { // 線
            mode = 2;
            obj = new Line();
        } else if (p4.r5.isSelected()) { // 楕円
            mode = 2;
            obj = new Oval();
        } else if (p4.r7.isSelected()) { // フリーハンド（ペン）
            mode = 4;
            PolylineFigure freehand = new PolylineFigure();
            freehand.addPoint(x, y);
            obj = freehand;
        }

        if (obj != null) {
            obj.color = getSelectedColor();
            obj.moveto(x, y);
        }
        repaint();
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        Point2D p = e.getPoint();
        x = p.getX();
        y = p.getY();

        if (mode == 1 && obj != null) {
            obj.moveto(x, y);
        } else if (mode == 2 && obj != null) {
            obj.setWH(x - obj.x, y - obj.y);
        } else if (mode == 4 && obj instanceof PolylineFigure) {
            ((PolylineFigure) obj).addPoint(x, y);
        }
        repaint();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (mode == 3) return; // 折れ線はクリック継続

        Point2D p = e.getPoint();
        x = p.getX();
        y = p.getY();

        if (mode == 1 && obj != null) {
            obj.moveto(x, y);
        } else if (mode == 2 && obj != null) {
            obj.setWH(x - obj.x, y - obj.y);
        } else if (mode == 4 && obj instanceof PolylineFigure) {
            ((PolylineFigure) obj).addPoint(x, y);
        }

        if (mode >= 1 && obj != null) {
            objList.add(obj);
            undoStack.clear();
            obj = null;
        }
        mode = 0;
        repaint();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        if (mode == 3 && currentPoly != null) {
            currentPoly.setPreviewPoint(e.getX(), e.getY());
            repaint();
        }
    }

    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
    @Override public void mouseClicked(MouseEvent e) {}

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == p4.endBtn) {
            save("paint.dat");
            System.exit(0);
        } else if (src == p4.clearBtn) {
            objList.clear();
            undoStack.clear();
            currentPoly = null;
            repaint();
        } else if (src == p4.undoBtn) {
            if (!objList.isEmpty()) {
                undoStack.push(objList.remove(objList.size() - 1));
                repaint();
            }
        } else if (src == p4.redoBtn) {
            if (!undoStack.isEmpty()) {
                objList.add(undoStack.pop());
                repaint();
            }
        } else if (src == p4.exportBtn) {
            exportPNG();
        }
    }

    // PNG画像として書き出す処理
    private void exportPNG() {
        JFileChooser chooser = new JFileChooser(".");
        chooser.setDialogTitle("PNG画像として保存");
        if (chooser.showSaveDialog(p4) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            if (!file.getName().toLowerCase().endsWith(".png")) {
                file = new File(file.getParentFile(), file.getName() + ".png");
            }
            BufferedImage image = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_RGB);
            Graphics2D g2 = image.createGraphics();
            this.paint(g2); // キャンバスの描画内容をそのまま画像へ転写
            g2.dispose();
            try {
                ImageIO.write(image, "png", file);
                JOptionPane.showMessageDialog(p4, "画像を保存しました:\n" + file.getName());
            } catch (IOException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(p4, "保存に失敗しました", "エラー", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (Figure f : objList) {
            f.paint(g2);
        }

        if (obj != null && mode > 1) {
            obj.paint(g2);
        }
        if (currentPoly != null) {
            currentPoly.paint(g2);
        }
    }

    public void save(String fname) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fname))) {
            oos.writeObject(objList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public void load(String fname) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fname))) {
            objList = (ArrayList<Figure>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        repaint();
    }
}