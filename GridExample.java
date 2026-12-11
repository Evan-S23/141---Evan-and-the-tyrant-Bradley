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

public class GridExample {
    static int[] jumper = {2,0};
    static int runtime = 0;
    static int current = 0;
    static int row = 20;
    static int[] positions = new int[row*row];
    static int[] wallpositions = new int[row*4 - 2];
    static String[] walldirections = {"W", "S", "A", "D","WA", "WD", "SA", "SD"};

    static int lastDirection;

    public static void makeborder(){
        int index = 0;
         for (int i=0; i<Math.pow(row, 2);i++){
                if (i%row == 0 || (i+1) % row == 0) {positions[i] = 2;
                    wallpositions[index] = i; 
                    index++;

                }
                else if (i < row || i > Math.pow(row, 2) - row) {positions[i] = 2;
                    wallpositions[index] = i;
                     index++;

                }
            }
    }
    
    public static void otherjump(int direction, int pos) {
        int[] updater = {0,0};
        System.out.println("Jumping in direction: " + walldirections[direction]);
        int temp = pos;
        for(int i=0; i<2; i++) {
            temp = othernextposition(temp, walldirections[direction], positions);
            updater[i] = positions[temp];
            System.out.println("Position " + i + ": " + temp + ", Value: " + updater[i]);
        }

        if (updater[0] == jumper[0] && updater[1] == jumper[1]) {
           current =  othernextposition(othernextposition(pos, walldirections[direction], positions), walldirections[direction], positions);
            System.out.println("Jumped!");
        }
        else {
            current = pos;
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
            current = 0;
            positions[current] = 1;
           
            positions[34]= 2;
            makeborder();
            makewalls();
            while(true){
                int something = (int)(Math.random()*Math.pow(row, 2));
                if(positions[something] == 0){
                    positions[something] = 1;
                    current = something;
                    break;
                }
            }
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
                    lastDirection = 0;
                    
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
                    lastDirection = 1;
                }
                
            });
            inputMap.put(KeyStroke.getKeyStroke("E"), "SpacePressed");
            actionMap.put("SpacePressed", new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    int temp = current;
                    otherjump(lastDirection, temp);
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
                    lastDirection = 2;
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
                    lastDirection = 3;
                }
            });
            
        });
    }
    public static int othernextposition(int position, String direction, int[] positions) {
        if(direction.equals("W")) {
            if(position >= row) {
                position -= row;
                
            }
            else {
                position = (int) Math.pow(row, 2)-row + position;
                
            }
        }
        else if(direction.equals("S")) {
            if(position < (int) Math.pow(row, 2)-row) {
                position += row;
                
            }
            else {
                position = position-row*row+row;
                
            }
        }
        else if(direction.equals("A")) {
            if(position % row != 0) {
                position -= 1;
                
            }
            else {
                position = position+row-1;
                
            }
        }
        else if(direction.equals("D")) {
            if(position % row != row - 1) {
                position += 1;
                
            }
            else {
                position = position-row+1;
                
            }
        }
        return position;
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
                k.setBackground(new Color(0, 0, 0)); // Set background color to black for the next cell
                // k.setIcon(barrier);
                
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
        else if(direction.equals("WA")) {
            position = nextposition(position, "W", positions);
            position = nextposition(position, "A", positions);
        }
        else if(direction.equals("WD")) {
            position = nextposition(position, "W", positions);
            position = nextposition(position, "D", positions);
        }
        else if(direction.equals("SA")) {
            position = nextposition(position, "S", positions);
            position = nextposition(position, "A", positions);
        }
        else if(direction.equals("SD")) {
            position = nextposition(position, "S", positions);
            position = nextposition(position, "D", positions);
        }
        return position;
    }
    public static void makewalls(){
        int numberOfWalls = (int) (Math.random()*8+6);
        for(int i = 0; i < numberOfWalls; i++){
            int wallLenth = (int) (Math.random()*3+2);
            int wallStart = wallpositions[(int) (Math.random()*wallpositions.length)];
            int wallDirection = (int) (Math.random()*8);
            runtime = 0;
            while ( trywall(wallStart, walldirections[wallDirection], wallLenth) == false){
                wallDirection = (int) (Math.random()*8);
                System.out.println("wallDirection: " + wallDirection);
                if (runtime > 1000){
                    break;
                }
                runtime++;
            }
            for(int j = 0; j < wallLenth; j++){
                wallStart = nextposition(wallStart, walldirections[wallDirection], positions);
                positions[wallStart] = 2;
            }
            while(Math.random() < 0.6){
                wallLenth = (int) (Math.random()*6+4);
                wallDirection = (int) (Math.random()*8);
                while ( trywall(wallStart, walldirections[wallDirection], wallLenth) == false){
                    wallDirection = (int) (Math.random()*8);
                    System.out.println("wallDirection: " + wallDirection);
                    if (runtime > 1000){
                        break;
                    }
                    runtime++;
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