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
public class GridExample {
    static int current = 24;
    public static void main(String[] args) {

        System.out.println("Welcome to our Escape Room!");
        System.out.println("Credits: Bradley Zhong and Evan Spirin");
        System.out.println("---------- CONTROLS ----------");
        System.out.println("W - Move Up");
        System.out.println("A - Move Left");
        System.out.println("S - Move Down");
        System.out.println("D - Move Right");

        int score = 0;

        SwingUtilities.invokeLater(() -> {
            current = 24;
            int[] positions = new int[49];
            positions[current] = 1;
            positions[34]= 2;
            JFrame frame = new JFrame("GridLayout Example");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
            JPanel panel = new JPanel(new GridLayout(7, 7, 2, 2));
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
                    if(current >= 7) {
                        positions[current] = 0;
                        temp -= 7;
                        if(positions[temp]==2){
                            temp = current;
                        }
                        positions[temp] = 1;
                        
                    }
                    else {
                        temp = 42+current;
                        if(positions[temp]==2){
                            temp = current;
                        }
                        positions[current] = 0;
                        positions[temp] = 1;
                    }
                    updateGrid(panel, positions);
                    updatecurrent(temp);
                    System.out.println("W pressed, current position: " + temp);
                    
                }
            });
            inputMap.put(KeyStroke.getKeyStroke("S"), "SPressed");
            actionMap.put("SPressed", new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    int temp = current;
                    if(current < 42) {
                        positions[current] = 0;
                        temp += 7;
                        if(positions[temp]==2){
                            temp = current;
                        }
                        positions[temp] = 1;
                        
                    }
                    else {
                        temp = current-42;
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
                    if(current % 7 != 0) {
                        positions[current] = 0;
                        temp -= 1;
                        if(positions[temp]==2){
                            temp = current;
                        }
                        positions[temp] = 1;
                        
                    }
                    else {
                        temp = current+6;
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
                    if(current % 7 != 6) {
                        positions[current] = 0;
                        temp += 1;
                        if(positions[temp]==2){
                            temp = current;
                        }
                        positions[temp] = 1;
                
                    }
                    else {
                        temp = current-6;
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
        for (int i = 0; i < 49; i++) {
            JButton k = new JButton("Cell " + positions[i]);
            if (positions[i] == 1) {
                panel.add(k);
                k.setBackground(new Color(255, 0, 0)); // Set background color to red for the current cell
            } 
            else if(positions[i] == 2){
                panel.add(k);
                k.setBackground(new Color(0, 0, 0)); // Set background color to black for the next cell
            }
            else {
                panel.add(k);
                k.setBackground(new Color(255,255,255));
            }
            
        }
        panel.revalidate();
        panel.repaint();
    }
    public static void updatecurrent(int newCurrent) {
        current = newCurrent;
    }
}
