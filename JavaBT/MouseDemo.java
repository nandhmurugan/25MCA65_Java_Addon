package JavaBT;

import java.awt.*;
import java.awt.event.*;

public class MouseDemo extends Frame implements MouseListener {
    Label l;

    // Constructor
    MouseDemo() {
        addMouseListener(this);   // Register mouse listener

        l = new Label("No Action Yet");  // Default text
        l.setBounds(50, 150, 200, 30);   // Position of the label
        add(l);

        setSize(400, 400);        // Frame size
        setLayout(null);          // No layout manager
        setVisible(true);         // Make frame visible
    }

    // Overridden methods of MouseListener
    public void mouseClicked(MouseEvent e) {
        l.setText("Mouse Clicked");
    }

    public void mouseEntered(MouseEvent e) {
        l.setText("Mouse Entered");
    }

    public void mouseExited(MouseEvent e) {
        l.setText("Mouse Exited");
    }

    public void mousePressed(MouseEvent e) {
        l.setText("Mouse Pressed");
    }

    public void mouseReleased(MouseEvent e) {
        l.setText("Mouse Released");
    }

    // Main method
    public static void main(String[] args) {
        new MouseDemo();   // Creates the  object 
    }
}
