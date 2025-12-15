package a06.e2;

import javax.swing.*;
import java.util.*;
import java.util.List;
import java.awt.*;
import java.awt.event.*;
import java.lang.Math;

public class GUI extends JFrame {
    
    private final List<JButton> cells = new ArrayList<>();
    private final Logic logic = new LogicImpl();
    private final List<JButton> col = new ArrayList<>();

    public GUI(int size) {
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(100*size, 100*size);
        
        JPanel main = new JPanel(new BorderLayout());
        JPanel panel = new JPanel(new GridLayout(size,size));
        this.getContentPane().add(main);
        main.add(BorderLayout.CENTER, panel);
        JButton fire = new JButton("Fire");
        main.add(BorderLayout.SOUTH, fire);
        fire.addActionListener(e -> System.exit(0));

        for (int i=0; i<size; i++){
            for (int j=0; j<size; j++){
                final JButton jb = new JButton(" ");
                this.cells.add(jb);
                jb.setText("" + (int)(Math.random() * 2 + 1));
                panel.add(jb);
            }
        }
        this.setVisible(true);
    }    
}
