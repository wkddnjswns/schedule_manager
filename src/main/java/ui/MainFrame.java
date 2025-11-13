
package ui;

import javax.swing.*;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("시간표 시스템"); 
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 800); 
        setLocationRelativeTo(null); 
        
        add(new TimetablePanel(this)); 
        setVisible(true); 
    }

    public static void main(String[] args) {
        new MainFrame();
    }
}
