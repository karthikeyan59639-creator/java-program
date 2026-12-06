package shape;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;

public class ShapeImageApp extends JFrame {

    BufferedImage image;
    String selectedShape = "";

    ShapeImageApp() {
        setTitle("Image Inside Shapes");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;

                drawShape(g2, "Circle",
                    new Ellipse2D.Double(50, 100, 130, 130));

                drawShape(g2, "Rectangle",
                    new Rectangle2D.Double(230, 100, 150, 130));

                drawShape(g2, "cylinder",
                    new Polygon(
                        new int[]{500, 430, 570},
                        new int[]{90, 230, 230}, 3));

                drawShape(g2, "Oval",
                    new Ellipse2D.Double(50, 300, 180, 90));
            }
        };

        panel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {

                int x = e.getX();
                int y = e.getY();

                if (new Ellipse2D.Double(20, 40, 130, 130)
                        .contains(x, y)) {
                    selectedShape = "Circle";
                }
                else if (new Rectangle(230, 100, 150, 130)
                        .contains(x, y)) {
                    selectedShape = "Rectangle";
                }
                else if (new Polygon(
                        new int[]{500, 430, 570},
                        new int[]{90, 230, 230}, 3)
                        .contains(x, y)) {
                    selectedShape = "Triangle";
                }
                else if (new Ellipse2D.Double(50, 300, 180, 90)
                        .contains(x, y)) {
                    selectedShape = "Oval";
                }
                else {
                    return;
                }

                chooseImage();
                panel.repaint();
            }
        });

        add(panel);
        setVisible(true);
    }

    void chooseImage() {
        JFileChooser chooser = new JFileChooser();

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                image = ImageIO.read(
                    chooser.getSelectedFile());

                if (image == null) {
                    JOptionPane.showMessageDialog(this,
                        "Please select a valid image!");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                    "Unable to load image!");
            }
        }
    }

    void drawShape(Graphics2D g2, String name, Shape shape) {

        if (name.equals(selectedShape) && image != null) {

            Graphics2D copy = (Graphics2D) g2.create();

            copy.clip(shape);

            Rectangle bounds = shape.getBounds();

            copy.drawImage(image,
                bounds.x, bounds.y,
                bounds.width, bounds.height, null);

            copy.dispose();

        } else {
            g2.setColor(Color.CYAN);
            g2.fill(shape);
        }

        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(2));
        g2.draw(shape);

        Rectangle bounds = shape.getBounds();

        g2.drawString(name,
            bounds.x, bounds.y + bounds.height + 20);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new ShapeImageApp());
    }
}
