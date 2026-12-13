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

public class evilgame {
    static int[] jumper = {2,0};
    static int runtime = 0;
    static int current = 0;
    static int row = 20;
    static int[] positions = new int[row*row];
    static int[] wallpositions = new int[row*4 - 2];
    static String[] walldirections = {"W", "S", "A", "D","WA", "WD", "SA", "SD"};
    static JPanel panel = new JPanel(new GridLayout(row, row, 1, 1));

    static int lastDirection = 1;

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
        System.out.println("Current position: " + temp);
        for(int i=0; i<2; i++) {
            temp = othernextposition(temp, walldirections[direction], positions);
            updater[i] = positions[temp];
            System.out.println("Position " + i + ": " + temp + ", Value: " + updater[i]);
        }

        if (updater[0] == jumper[0] && updater[1] == jumper[1]) {
           current =  othernextposition(othernextposition(pos, walldirections[direction], positions), walldirections[direction], positions);
           positions[pos] = 0;
           positions[current] = 1;
            System.out.println("Jumped!"+current);
        }
        
        updateGrid(panel, positions);
                    
                    System.out.println("Current position after jump: " + current);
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
                    moveplayer(0);
                    lastDirection = 0;
                }
            });

            inputMap.put(KeyStroke.getKeyStroke("S"), "SPressed");
            actionMap.put("SPressed", new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    moveplayer(1);
                    lastDirection = 1;
                }
            });

            inputMap.put(KeyStroke.getKeyStroke("A"), "APressed");
            actionMap.put("APressed", new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    moveplayer(2);
                    lastDirection = 2;
                }
            });

            inputMap.put(KeyStroke.getKeyStroke("D"), "DPressed");
            actionMap.put("DPressed", new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    moveplayer(3);
                    lastDirection = 3;
                }
            });
            inputMap.put(KeyStroke.getKeyStroke("SPACE"), "SpacePressed");
            actionMap.put("SpacePressed", new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    int temp = current;
                    otherjump(lastDirection, temp);
                    updateGrid(panel, positions);
                    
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
    public static void makewalls() {
    int rooms = (int)(Math.random() * 3) + 2;
    for(int r = 0; r < rooms; r++) {
        int roomWidth = (int)(Math.random() * 4) + 3;
        int roomHeight = (int)(Math.random() * 4) + 3;
        int startX = (int)(Math.random() * (row - roomWidth - 2)) + 1;
        int startY = (int)(Math.random() * (row - roomHeight - 2)) + 1;
        for(int y = startY; y < startY + roomHeight; y++) {
            for(int x = startX; x < startX + roomWidth; x++) {
                if(y == startY ||y == startY + roomHeight - 1 ||x == startX ||x == startX + roomWidth - 1) {
                    positions[y * row + x] = 2;
                }
            }
        }
    }
    int numberOfWalls = (int)(Math.random()*6) + 8;
    for(int i = 0; i < numberOfWalls; i++) {
        int wallStart;
        if(Math.random() < 0.7) {
            wallStart = wallpositions[(int)(Math.random()*wallpositions.length)];
        }
        else {
            wallStart = (int)(Math.random()*positions.length);
            while(positions[wallStart] != 2){
                wallStart = (int)(Math.random()*positions.length);
            }
        }
        int wallDirection = (int)(Math.random()*4);
        int wallLength = (int)(Math.random()*10) + 6;
        for(int j = 0; j < wallLength; j++) {
            wallStart = othernextposition(wallStart,walldirections[wallDirection],positions);
            positions[wallStart] = 2;
            if(Math.random() < 0.2) {
                wallDirection = (int)(Math.random()*4);
            }
            if(Math.random() < 0.1) {
                int branchpos = wallStart;
                int branchdir = (int)(Math.random()*4);
                int branchlen = (int)(Math.random()*4) + 2;
                for(int b = 0; b < branchlen; b++) {
                    branchpos = othernextposition(branchpos,walldirections[branchdir],positions);
                    positions[branchpos] = 2;
                }
            }
        }
    }
}
public static void moveplayer(int direction){
        int temp = othernextposition(current,walldirections[direction],positions);
        if(positions[temp] == 2){temp = current;}
        positions[current] = 0;
        positions[temp] = 1;
        current = temp;
        updateGrid(panel, positions);
    }

    public static boolean trywall(int wallStart, String direction, int wallLenth){
        int temp = wallStart;
        try{
            for(int i = 0; i < wallLenth; i++){
                temp = othernextposition(temp, direction, positions);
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