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
public class GridExample2 {
    static int current = 24;
    static int row = 15;
    static int[] positions = new int[row*row];
    static int[] wallpositions = new int[row*4 - 2];
    static String[] walldirections = {"W", "S", "A", "D"};
    public static void makeborder(){
        int index = 0;
         for (int i=0; i<225;i++){
                if (i%15 == 0 || (i+1) % 15 == 0) {positions[i] = 2;
                    wallpositions[index] = i; 
                    index++;

                }
                else if (i < 15 || i > 210) {positions[i] = 2;
                    wallpositions[index] = i;
                     index++;

                }
            }
    }
    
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
            positions[current] = 1;
           
            positions[34]= 2;
            makeborder();
            makewalls();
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
    public static int nextposition(int position, String direction, int[] positions) {
        if(direction.equals("W")) {
            if(position >= row) {
                position -= row;
                if(positions[position]==2){
                    position += row;
                }
            }
            else {
                position = (int) Math.pow(row, 2)-row + position;
                if(positions[position]==2){
                    position -= row;
                }
            }
        }
        else if(direction.equals("S")) {
            if(position < (int) Math.pow(row, 2)-row) {
                position += row;
                if(positions[position]==2){
                    position -= row;
                }
            }
            else {
                position = position-row*row+row;
                if(positions[position]==2){
                    position += row;
                }
            }
        }
        else if(direction.equals("A")) {
            if(position % row != 0) {
                position -= 1;
                if(positions[position]==2){
                    position += 1;
                }
            }
            else {
                position = position+row-1;
                if(positions[position]==2){
                    position -= 1;
                }
            }
        }
        else if(direction.equals("D")) {
            if(position % row != row - 1) {
                position += 1;
                if(positions[position]==2){
                    position -= 1;
                }
            }
            else {
                position = position-row+1;
                if(positions[position]==2){
                    position += 1;
                }
            }
        }
        return position;
    }
    public static void makewalls(){
        int numberOfWalls = (int) (Math.random()*8+4);
        for(int i = 0; i < numberOfWalls; i++){
            int wallLenth = (int) (Math.random()*3+2);
            int wallStart = wallpositions[(int) (Math.random()*wallpositions.length)];
            int wallDirection = (int) (Math.random()*4);
            while ( trywall(wallStart, walldirections[wallDirection], wallLenth) == false){
                wallDirection = (int) (Math.random()*4);
                System.out.println("wallDirection: " + wallDirection);
                
            }
            for(int j = 0; j < wallLenth; j++){
                wallStart = nextposition(wallStart, walldirections[wallDirection], positions);
                positions[wallStart] = 2;
            }
            while(Math.random() < 0.7){
                wallLenth = (int) (Math.random()*3+2);
                wallDirection = (int) (Math.random()*4);
                while ( trywall(wallStart, walldirections[wallDirection], wallLenth) == false){
                    wallDirection = (int) (Math.random()*4);
                    System.out.println("wallDirection: " + wallDirection);
                }
                for(int j = 0; j < wallLenth; j++){
                    wallStart = nextposition(wallStart, walldirections[wallDirection], positions);
                    positions[wallStart] = 2;
                }
            }
        }
    }
    public static boolean trywall(int wallStart, String direction, int wallLenth){
        int temp = wallStart;
        try{
            for(int i = 0; i < wallLenth; i++){
                temp = nextposition(temp, direction, positions);
                if(temp == wallStart){
                    return false;
                }
            }
            return true;
        }
        catch(Exception e){
            return false;
        }
    }
}