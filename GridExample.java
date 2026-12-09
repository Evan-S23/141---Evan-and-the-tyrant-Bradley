import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;

import java.io.File;
import javax.imageio.ImageIO;

public class GridExample {
    static int current = 24;
    static int row = 15;
    
    public static void main(String[] args) {
        int score = 0;

        System.out.println("Welcome to our Escape Room!");
        System.out.println("Credits: Bradley Zhong and Evan Spirin");
        System.out.println("---------- CONTROLS ----------");
        System.out.println("W - Move Up");
        System.out.println("A - Move Left");
        System.out.println("S - Move Down");
        System.out.println("D - Move Right");
        
        SwingUtilities.invokeLater(() -> {
            current = 24;
            int[] positions = new int[row*row];
            positions[current] = 1;
            for (int i=0; i<225;i++){
                if (i%15 == 0 || (i+1) % 15 == 0) positions[i] = 2;
                if (i < 15 || i > 210) positions[i] = 2;
            }
            positions[34]= 2;
            row = 15;
            JFrame frame = new JFrame("GridLayout Example");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JPanel panel = new JPanel(new GridLayout(row, row, 1, 1));
            frame.add(panel);
            InputMap inputMap = panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
            ActionMap actionMap = panel.getActionMap();

            
            updateGrid(panel, positions);
            frame.add(panel);
            frame.setSize(800, 800);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            
               inputMap.put(KeyStroke.getKeyStroke("W"), "WPressed");
            actionMap.put("WPressed", new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    int temp = current;
                    if(current >= row) {
                        positions[current] = 0;
                        temp -= row;
                        if(positions[temp]==2){
                            temp = current;
                        }
                        positions[temp] = 1;
                        
                    }
                    else {
                        temp = (int) Math.pow(row, 2)-row + current;
                        if(positions[temp]==2){
                            temp = current;
                        }
                        positions[current] = 0;
                        positions[temp] = 1;
                    }
                    updateGrid(panel, positions);
                    updatecurrent(temp);
                    
                    
                }
            });
            inputMap.put(KeyStroke.getKeyStroke("S"), "SPressed");
            actionMap.put("SPressed", new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    int temp = current;
                    if(current < (int) Math.pow(row, 2)-row) {
                        positions[current] = 0;
                        temp += row;
                        if(positions[temp]==2){
                            temp = current;
                        }
                        positions[temp] = 1;
                        
                    }
                    else {
                        temp = current-row*row+row;
                        if(positions[temp]==2){
                            temp = current;
                        }
                        positions[current] = 0;
                        positions[temp] = 1;
                    }
                    updateGrid(panel, positions);
                    updatecurrent(temp);
                }
            });
            inputMap.put(KeyStroke.getKeyStroke("A"), "APressed");
            actionMap.put("APressed", new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    int temp = current;
                    if(current % row != 0) {
                        positions[current] = 0;
                        temp -= 1;
                        if(positions[temp]==2){
                            temp = current;
                        }
                        positions[temp] = 1;
                        
                    }
                    else {
                        temp = current+row-1;
                        if(positions[temp]==2){
                            temp = current;
                        }
                        positions[current] = 0;
                        positions[temp] = 1;
                    }
                    updateGrid(panel, positions);
                    updatecurrent(temp);
                }
            });
            inputMap.put(KeyStroke.getKeyStroke("D"), "DPressed");
            actionMap.put("DPressed", new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    int temp = current;
                    if(current % row != row - 1) {
                        positions[current] = 0;
                        temp += 1;
                        if(positions[temp]==2){
                            temp = current;
                        }
                        positions[temp] = 1;
                
                    }
                    else {
                        temp = current-row+1;
                        if(positions[temp]==2){
                            temp = current;
                        }
                        positions[current] = 0;
                        positions[temp] = 1;
                    }
                    updateGrid(panel, positions);
                    updatecurrent(temp);
                }
            });
            
        });
    }
    public static void updateGrid(JPanel panel, int[] positions) {
        panel.removeAll();
        panel.setOpaque(true);
        for (int i = 0; i < row * row; i++) {
            JButton k = new JButton("Cell " + positions[i]);
            ImageIcon player = new ImageIcon("fun1.jpg");
            ImageIcon barrier = new ImageIcon("barrier.png");
            ImageIcon coin = new ImageIcon("coin.png");

            if (positions[i] == 1) {
                panel.add(k);
                k.setBackground(new Color(135, 255, 177)); // Sets current cell to player.png and bg color to teal
                k.setIcon(player);
            } 
            else if(positions[i] == 2){
                panel.add(k);
                // k.setBackground(new Color(0, 0, 0)); // Set background color to black for the next cell
                k.setIcon(barrier);
                
            }
            else {
                panel.add(k);
                k.setBackground(new Color(255,255,255));
                k.setIcon(null);
            }
            
        }
        panel.revalidate();
        panel.repaint();
    }
    public static void updatecurrent(int newCurrent) {
        current = newCurrent;
    }
}
