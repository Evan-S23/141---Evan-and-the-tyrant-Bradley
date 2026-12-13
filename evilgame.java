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
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import javax.swing.ImageIcon;
import javax.swing.Timer;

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
    static int enemycurrent = 0;
    static JButton[] cells = new JButton[row * row];
    static ImageIcon coinIcon = new ImageIcon(evilgame.class.getResource("coin.png")); // Load the coin image
    static ImageIcon playerIcon = new ImageIcon(evilgame.class.getResource("fun1.jpg")); // Load the player image
    static ImageIcon enemyIcon = new ImageIcon(evilgame.class.getResource("rock.png")); // Load the enemy image

    static long slowUntil = 0;
    static long nextSlowMoveAt = 0; 
    
    static int[] coins = new int[row * row];
    static String collecttext = "Coin collected!";

    static int[] traps = new int[row * row];

    public static void initializeGrid() {
        panel.removeAll();

        for (int i = 0; i < row * row; i++) {
            JButton button = new JButton();
            button.setFocusable(false);

            cells[i] = button;
            panel.add(button);
        }
    }
    public static void makeborder(){
        int index = 0;
         for (int i=0; i<Math.pow(row, 2);i++){
                if (i%row == 0 || (i+1) % row == 0) {
                    positions[i] = 2;
                    wallpositions[index] = i; 
                    index++;

                }
                else if (i < row || i > Math.pow(row, 2) - row) {
                    positions[i] = 2;
                    wallpositions[index] = i;
                     index++;

                }
            }
    }

    public static void makecoins() {
        for (int i = 0; i < coins.length; i++) {
            if (positions[i] == 0 && Math.random() < 0.1) {
                coins[i] = 1;
            }
        }
    }

    public static void maketraps() {
        for (int i = 0; i < traps.length; i++) {
            if (positions[i] == 0 && Math.random() < 0.1 && traps[i] != 1) {
                traps[i] = 1;
                // positions[i] = 3; // Mark the trap position in the positions array
            }
        }
    }
    

    public static void otherjump(int direction, int pos) {
        int[] updater = {0,0};
        int temp = pos;
        for(int i=0; i<2; i++) {
            temp = othernextposition(temp, walldirections[direction], positions);
            updater[i] = positions[temp];
        }

        if (updater[0] == jumper[0] && updater[1] != 2/* == jumper[1] */) {
           current =  othernextposition(othernextposition(pos, walldirections[direction], positions), walldirections[direction], positions);
           positions[pos] = 0;
           positions[current] = 1;
           if (coins[current] == 1) {
               coins[current] = 0;
               System.out.println(collecttext);
           }  
            if (traps[current] == 1) {
                traps[current] = 0;
                slowUntil = System.currentTimeMillis() + 3000; // slow for 3 seconds
                nextSlowMoveAt = 0;
            }
        }
        updateGrid();
    }
    public static void main(String[] args) {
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
            makecoins();
            maketraps();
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
            
            frame.add(panel);
            frame.setSize(800, 800);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            initializeGrid();
            inputMap.put(KeyStroke.getKeyStroke("B"), "UpPressed");
            actionMap.put("UpPressed", new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    evilcreature();
                    updateGrid();
                }
            });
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
                    updateGrid();
                    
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
        else if(direction.equals("WA")){
            position = othernextposition(position, "W",positions);
            position = othernextposition(position, "A",positions);
        }
        else if(direction.equals("WD")){
            position = othernextposition(position, "W",positions);
            position = othernextposition(position, "D",positions);
        }
        else if(direction.equals("SA")){
            position = othernextposition(position, "S",positions);
            position = othernextposition(position, "A",positions);
        }
        else if(direction.equals("SD")){
            position = othernextposition(position, "S",positions);
            position = othernextposition(position, "D",positions);
        }
        return position;
    }
    public static void updateGrid() {

        for (int i = 0; i < positions.length; i++) {

            Color color;
            cells[i].setIcon(null); // Reset the icon for each cell

            switch (positions[i]) {
                case 1:
                    color = new Color(135, 255, 177); // player
                    cells[i].setIcon(playerIcon); // Set the player icon
                    break;

                case 2:
                    color = new Color(40, 40, 40);   // wall
                    break;

                // case 3:
                //     color = new Color(180, 180, 180);   // trap
                //     break;

                case 4:
                    color = Color.RED;               // enemy
                    cells[i].setIcon(enemyIcon); // Set the enemy icon
                    break;

                case 5:
                    color = new Color(200, 150, 150); // bullet
                    break;

                default:
                    color = new Color(200, 200, 200); // floor
                    
                    if (coins[i] == 1) {
                        color = new Color(255, 223, 0); // coin
                        cells[i].setIcon(coinIcon);
                    }
                    if (traps[i] == 1) {
                        color = new Color(180, 180, 180); // trap
                    }
                    
            }
            cells[i].setBackground(color);
        }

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
            }}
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
        }}}
public static void moveplayer(int direction){
        long now = System.currentTimeMillis();
        if (now < slowUntil && now < nextSlowMoveAt) return;
        if (now < slowUntil) nextSlowMoveAt = now + 400; // slower step interval
        int temp = othernextposition(current,walldirections[direction],positions);
        if(positions[temp] == 2){temp = current;}

        positions[current] = 0;
        positions[temp] = 1;
        current = temp;

        if (coins[current] == 1) {
            coins[current] = 0; // Remove the coin
            System.out.println(collecttext);
        }
        if (traps[current] == 1) {
                traps[current] = 0;
                slowUntil = System.currentTimeMillis() + 3000; // slow for 3 seconds
                nextSlowMoveAt = 0;
        }

        updateGrid();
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
        public static int[] findroute(int start, int end){
        if(start < 0 || start >= positions.length ||
        end < 0 || end >= positions.length){
            return new int[0];
        }
        if(start == end){return new int[0];}
        boolean[] been = new boolean[positions.length];
        int[] previousPosition = new int[positions.length];
        Arrays.fill(previousPosition,-1);
        int[] directionToPosition = new int[positions.length];
        Queue<Integer> q = new LinkedList<>();
        been[start] = true;
        q.add(start);
        while(!q.isEmpty()){
            int currentpos = q.remove();
            if(currentpos == end){
                int pathLength = 0;
                for(int pos = end;pos != start;pos = previousPosition[pos]){pathLength++;}
                int[] path = new int[pathLength];
                int pos = end;
                for(int i = pathLength - 1; i >= 0; i--){
                    path[i] = directionToPosition[pos];
                    pos = previousPosition[pos];
                }
                return path;
            }
            for(int direction = 0; direction < 8; direction++){
                int nextPosition =othernextposition(currentpos,walldirections[direction],positions);
                if(!been[nextPosition]&& positions[nextPosition] != 2){
                    been[nextPosition] = true;
                    previousPosition[nextPosition] = currentpos;
                    directionToPosition[nextPosition] = direction;
                    q.add(nextPosition);
                }
            }}
        return new int[0];
    }
    public static void evilcreature(){
        int starting = 0;
        int runtime = 0;
        while(positions[starting] != 0 || findroute(starting, current).length < 4){
            starting = (int)(Math.random()*Math.pow(row, 2));
            System.out.println("position: " + starting);
            System.out.println("route length: " + findroute(starting, current).length);
            runtime++;
            if(runtime > 1000){
                System.out.println("No valid position found for evil creature after 1000 attempts.");
                break;
            }
        }
        positions[starting] = 4;
        enemycurrent = starting;
        Timer enemyTimer = new Timer(1000, e -> {

            int[] route =
                findroute(enemycurrent, current);

            if(route.length > 0){
                moveenemy(enemycurrent, route[0]);
            }
            else{
                int tempdir = 0;
                do{tempdir = (int)(Math.random()*8);}
                while(Math.abs(enemycurrent%row- current%row)<Math.abs(othernextposition(enemycurrent,walldirections[tempdir], positions)%row-current%row) || 
            Math.abs((int)(enemycurrent/row)- (int)(current/row))<Math.abs((int)(othernextposition(enemycurrent,walldirections[tempdir], positions)/row)-(int)(current/row)));
                moveenemy(enemycurrent, tempdir);
            }
            if(enemycurrent%row == current %row  ){
                if(enemycurrent < current){firebullet(enemycurrent, "S");}
                if(enemycurrent > current){firebullet(enemycurrent, "W");}
                
            }
            else if((int)enemycurrent/row == (int)current/row){
                if(enemycurrent < current){firebullet(enemycurrent, "D");}
                if(enemycurrent > current){firebullet(enemycurrent, "A");}
            }
        });
        enemyTimer.start();
    }
        public static void firebullet(int startPos, String direction) {
        Timer bulletTimer = new Timer(300, null);
        final int[] bulletPos = {startPos};
        bulletTimer.addActionListener(e -> {
            if (positions[bulletPos[0]] == 5) {
                positions[bulletPos[0]] = 0;
            }
            int nextPos = othernextposition(bulletPos[0], direction, positions);
            if (positions[nextPos] == 2) {
                positions[nextPos] = 0;
                bulletTimer.stop();
                return;
            }
            if (nextPos == current) {
                System.out.println("Game Over");
                bulletTimer.stop();
                return;
            }
            bulletPos[0] = nextPos;
            if (positions[nextPos] != 4) {
                positions[nextPos] = 5;
            }
            updateGrid();
        });

        bulletTimer.start();
    }
    public static void moveenemy(int start, int dir){

        positions[start] = 0;

        enemycurrent =
            othernextposition(start,walldirections[dir],positions);

        positions[enemycurrent] = 4;
        if(enemycurrent == current){
        System.out.println("Game Over");
        return;
    }
        updateGrid();
    }
}
