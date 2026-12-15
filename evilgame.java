//893 imports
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
import javax.swing.JLabel;
import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.JTextField;
// import java.awt.GridLayout; // not used

public class evilgame {
    //500 globals as it is impossible to code without making everything a function
    static boolean enemySpawned = false;
    static Timer enemyTimer;
    static int score = 0;
    static JLabel scoreLabel = new JLabel("Score: 0");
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
    static ImageIcon coinIcon = new ImageIcon(evilgame.class.getResource("coin.png"));
    static ImageIcon playerIcon = new ImageIcon(evilgame.class.getResource("baez.png"));
    static ImageIcon enemyIcon = new ImageIcon(evilgame.class.getResource("evilbaez.png"));
    static long slowUntil = 0;
    static long nextSlowMoveAt = 0;
    static int[] coins = new int[row * row];
    static String collecttext = "Coin collected!";
    static int[] traps = new int[row * row];
    static JFrame frame = new JFrame("Escape Room");
    static boolean lost = false;
    static int time = 600;
//creates a grid of row^2 buttons
    public static void initializeGrid() {
        panel.removeAll();
        for (int i = 0; i < row * row; i++) {
            JButton button = new JButton();
            button.setFocusable(false);
            button.setBorderPainted(false);
            button.setFocusPainted(false);
            cells[i] = button;
            panel.add(button);
        }
    }
    // sets values in positions to walls if they are on the edge
    public static void makeborder() {
        int index = 0;
         for (int i=0; i<Math.pow(row, 2);i++) {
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
        int numcoins = 0;
        for (int i = 0; i < coins.length; i++) {
            if (positions[i] == 0 && Math.random() < 0.1) {
                coins[i] = 1;
                numcoins++;
            }
        }
        if(numcoins == 0){
            System.out.println("Game Over");
            frame.dispose();
            if(!lost){
                lost = true;
                mainmenu();
                time*=0.8;
                time = (int)time;
            }
        }
    }
    public static void maketraps() {
        for (int i = 0; i < traps.length; i++) {
            if (positions[i] == 0 && Math.random() < 0.1 && traps[i] != 1) {
                traps[i] = 1;
            }
        }
    }
    // checks whether the cells in the direction of a jump are a wall and a blank in that order and then updates pos.
    public static void otherjump(int direction, int pos) {
        int[] updater = {0,0};
        int temp = pos;
        for(int i=0; i<2; i++) {
            temp = othernextposition(temp, walldirections[direction], positions);
            updater[i] = positions[temp];
        }
        if (updater[0] == jumper[0] && updater[1] != 2) {
           current =  othernextposition(othernextposition(pos, walldirections[direction], positions), walldirections[direction], positions);
           positions[pos] = 0;
           positions[current] = 1;

            if (coins[current] == 1) {
               coins[current] = 0;
                score += 10;
                scoreLabel.setText("Score: " + score);
                System.out.println(collecttext);
            }

            if (traps[current] == 1) {
                traps[current] = 0;
                slowUntil = System.currentTimeMillis() + 3000;
                if (score - 5 >= 0) {
                    score -= 5;
                } else {
                    score = 0;
                }
                scoreLabel.setText("Score: " + score);
                nextSlowMoveAt = 0;
            }
        }
        updateGrid();
    }
    //exact same thing as startgame but here to have a main
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> startGame());
    }
    public static void startGame() {

    positions = new int[row * row];
    coins = new int[row * row];
    traps = new int[row * row];
    wallpositions = new int[row * 4 - 2];

    panel = new JPanel(new GridLayout(row, row, 1, 1));
    cells = new JButton[row * row];

    frame = new JFrame("Escape Room");

    initializeGrid();

    makeborder();
    makewalls();
    makecoins();
    maketraps();

    while (true) {
        int pos = (int)(Math.random() * positions.length);

        if (positions[pos] == 0) {
            positions[pos] = 1;
            current = pos;
            break;
        }
    }

    scoreLabel = new JLabel("Score: 0");
    scoreLabel.setFont(new Font("Arial", Font.BOLD, 20));
    scoreLabel.setHorizontalAlignment(JLabel.CENTER);

    frame.setLayout(new BorderLayout());
    frame.add(scoreLabel, BorderLayout.NORTH);
    frame.add(panel, BorderLayout.CENTER);

    setupControls();

    frame.setSize(800, 800);
    frame.setLocationRelativeTo(null);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setVisible(true);

    updateGrid();
}
//returns the next position based on a direction of motion -- fun recursivity too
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
//changes cell color based on the positions array
public static void updateGrid() {
    int numcoins = 0;
    for (int i = 0; i < positions.length; i++) {
        Color color;
        cells[i].setIcon(null);
        switch (positions[i]) {
            case 1:
                color = new Color(135, 255, 177);
                cells[i].setIcon(playerIcon);
                break;
            case 2:
                color = new Color(40, 40, 40);
                break;
            case 4:
                color = Color.RED;
                cells[i].setIcon(enemyIcon);
                break;
            case 5:
                color = new Color(200, 150, 150);
                break;
            default:
                color = new Color(200, 200, 200);
                if (coins[i] == 1) {
                    color = new Color(255, 223, 0);
                    cells[i].setIcon(coinIcon);
                    numcoins++;
                }
                if (traps[i] == 1) {
                    color = new Color(180, 180, 180);
                }
        }
        cells[i].setBackground(color);
    }
    scoreLabel.setText("Score: " + score);
    panel.repaint();
    if(numcoins == 0){
        System.out.println("Game Over");
        frame.dispose();
        if(!lost){
            lost = true;
            mainmenu();
        }
        time*=0.8;
        time = (int)time; 
    }
}
// creates walls
public static void makewalls() {
    //makes rectangular rooms
    int rooms = Math.max(2, row / 8);
    for(int r = 0; r < rooms; r++) {
        int roomWidth =(int)(Math.random() * Math.max(3, row / 6))+ Math.max(3, row / 10);
        int roomHeight =(int)(Math.random() * Math.max(3, row / 6))+ Math.max(3, row / 10);
        roomWidth = Math.min(roomWidth, row / 2);
        roomHeight = Math.min(roomHeight, row / 2);
        int startX =(int)(Math.random() * (row - roomWidth - 2)) + 1;
        int startY =(int)(Math.random() * (row - roomHeight - 2)) + 1;
        //looks at the whole area of the room and sets only the edges to walls
        for(int y = startY; y < startY + roomHeight; y++) {
            for(int x = startX; x < startX + roomWidth; x++) {
                if(y == startY || y == startY + roomHeight - 1 ||x == startX ||x == startX + roomWidth - 1) {
                    positions[y * row + x] = 2;
                }
            }}}
    //makes some number of walls and then lets them branch
    int numberOfWalls =(int)(12 * ((row * row) / 400.0));
    numberOfWalls = Math.max(numberOfWalls, row / 2);
    for(int i = 0; i < numberOfWalls; i++) {
        int wallStart;
        if(Math.random() < 0.7) {
            wallStart = wallpositions[(int)(Math.random() * wallpositions.length)];
        } 
        else {

            wallStart =(int)(Math.random() * positions.length);
            while(positions[wallStart] != 2) {
                wallStart =(int)(Math.random() * positions.length);
            }
        }
        int wallDirection = (int)(Math.random() * 4);
        int wallLength =row / 3 +(int)(Math.random() * Math.max(4, row / 2));
        for(int j = 0; j < wallLength; j++) {
            wallStart =othernextposition( wallStart, walldirections[wallDirection],positions);
            positions[wallStart] = 2;
            if(Math.random() < 0.2) {wallDirection = (int)(Math.random() * 4);}
            if(Math.random() < 0.1) {
                int branchPos = wallStart;
                int branchDir = (int)(Math.random() * 4);
                int branchLen = Math.max(2, row / 12)+ (int)(Math.random() * Math.max(2, row / 10));
                for(int b = 0; b < branchLen; b++) {
                    branchPos =othernextposition(branchPos,walldirections[branchDir],positions);
                    positions[branchPos] = 2;
                }
            }
        }
    }
}
//moves the player in a direction and then checks for traps and coins
public static void moveplayer(int direction) {
        long now = System.currentTimeMillis();
        if (now < slowUntil && now < nextSlowMoveAt) return;
        if (now < slowUntil) nextSlowMoveAt = now + 400;
        int temp = othernextposition(current, walldirections[direction], positions);
        if(positions[temp] == 2){temp = current;}
        positions[current] = 0;
        positions[temp] = 1;
        current = temp;
        if (coins[current] == 1) {
            coins[current] = 0;
            score += 10;
            scoreLabel.setText("Score: " + score);
            System.out.println(collecttext);
        }
        if (traps[current] == 1) {
            traps[current] = 0;
            slowUntil = System.currentTimeMillis() + 3000;
            if (score - 5 >= 0) {
                score -= 5;
            } else {
                score = 0;
            }
            scoreLabel.setText("Score: " + score);
            nextSlowMoveAt = 0;
        }
        updateGrid();
    }
    // forgot whether we used this but it just makes sure that walls dont overlap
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
// generic bfs, but it includes diagonal movements and is thus cooler
public static int[] findroute(int start, int end) {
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
// spawns the enemy
public static void evilcreature() {
        if(enemySpawned) {
        return;
    }

    enemySpawned = true;
    int starting = 0;
    int runtime = 0;
    //chooses a valid start position by checking whether the square is empty and whether it is far enough from the player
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
    //draws the enemy
    positions[starting] = 4;
    enemycurrent = starting;
    enemyTimer = new Timer(time, e -> {
        int[] route = findroute(enemycurrent, current);
        if(route.length > 0){
            moveenemy(enemycurrent, route[0]);
        }
        else{
            //when bfs doesnt work(player is behind a wall) it will move randomly; the pos is closer to the player pos
            int tempdir = 0;
            do{tempdir = (int)(Math.random()*8);}
            while(Math.abs(enemycurrent%row- current%row)<Math.abs(othernextposition(enemycurrent,walldirections[tempdir], positions)%row-current%row) ||
        Math.abs((int)(enemycurrent/row)- (int)(current/row))<Math.abs((int)(othernextposition(enemycurrent,walldirections[tempdir], positions)/row)-(int)(current/row)));
            moveenemy(enemycurrent, tempdir);
        }
        // fires a bullet if the x/y coords are equal
        if(enemycurrent%row == current %row  ){
            if(enemycurrent < current){firebullet(enemycurrent, "S");}
            if(enemycurrent > current){firebullet(enemycurrent, "W");}
        }
        else if((int)enemycurrent/row == (int)current/row){
            if(enemycurrent < current){firebullet(enemycurrent, "D");}
            if(enemycurrent > current){firebullet(enemycurrent, "A");}
        }
        if(lost == true){
            return;
        }
    });
    enemyTimer.start();
}
//creates a bullet object and gives it a timer, it will move in a direction for 9 squares and will kill anything it touches
        public static void firebullet(int startPos, String direction) {
        Timer bulletTimer = new Timer(300, null);
        //finals are arrays so that the clock can update them repeatedly
        final int[] bulletPos = {startPos};
        final int[] distance = {0};
        bulletTimer.addActionListener(e -> {
            if(distance[0]>9){
                positions[bulletPos[0]] = 0;
                return;
            }
            distance[0] +=1;
            if(lost == true){
                return;
            }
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
                frame.dispose();
                if(!lost){
                    lost = true;
                    mainmenu();
                }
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
    //moves enemy along the bfs route and checks whether it is touching the player.
    public static void moveenemy(int start, int dir){
        if(lost == true){
            return;
        }
        positions[start] = 0;
        enemycurrent =
            othernextposition(start,walldirections[dir],positions);
        positions[enemycurrent] = 4;
        if(enemycurrent == current){
            enemycurrent = 0;
        System.out.println("Game Over");
        frame.dispose();
        if(!lost){
            lost = true;
            mainmenu();
        }
        return;
    }
        updateGrid();
    }
    //creates the menu screen with the option to change game size and restart/quit
    public static void mainmenu(){
        if(lost == false){
            return;
        }
        JFrame menu = new JFrame("Game Over");
        menu.setSize(400, 250);
        menu.setLocationRelativeTo(null);
        menu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menu.setLayout(new GridLayout(5, 1, 10, 10));
        JLabel title = new JLabel(
            "Game Over! Score: " + score,
            JLabel.CENTER
        );
        JTextField rowInput = new JTextField("" + row);
        JButton replayButton = new JButton("Replay");
        JButton quitButton = new JButton("Quit");
        menu.add(title);
        menu.add(new JLabel("Grid Size:", JLabel.CENTER));
        menu.add(rowInput);
        menu.add(replayButton);
        menu.add(quitButton);
        replayButton.addActionListener(e -> {
            try {
                row = Integer.parseInt(rowInput.getText());

                if(row < 5) row = 5;
                if(row > 75) row = 75;
                menu.dispose();
                restartGame();
            } catch(Exception ex) {
                rowInput.setText("20");
            }
        });
        quitButton.addActionListener(e -> System.exit(0));
        menu.setVisible(true);
    }
    //resets all the global vars and calls the start
    public static void restartGame() {
        enemySpawned = false;
        if(enemyTimer != null){
            enemyTimer.stop();
        }
        frame.dispose();
        lost = false;
        score = 0;
        current = 0;
        enemycurrent = 0;
        lastDirection = 1;
        slowUntil = 0;
        nextSlowMoveAt = 0;
        startGame();
    }
    //Sets up the key action events
    public static void setupControls() {
        InputMap inputMap =
            panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = panel.getActionMap();

        inputMap.put(KeyStroke.getKeyStroke("B"), "UpPressed");
        actionMap.put("UpPressed", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                evilcreature();
                updateGrid();
    }
    });

    inputMap.put(KeyStroke.getKeyStroke("W"), "WPressed");
    actionMap.put("WPressed", new AbstractAction() {
        public void actionPerformed(ActionEvent e) {
            moveplayer(0);
            lastDirection = 0;
        }
    });

    inputMap.put(KeyStroke.getKeyStroke("S"), "SPressed");
    actionMap.put("SPressed", new AbstractAction() {
        public void actionPerformed(ActionEvent e) {
            moveplayer(1);
            lastDirection = 1;
        }
    });

    inputMap.put(KeyStroke.getKeyStroke("A"), "APressed");
    actionMap.put("APressed", new AbstractAction() {
        public void actionPerformed(ActionEvent e) {
            moveplayer(2);
            lastDirection = 2;
        }
    });

    inputMap.put(KeyStroke.getKeyStroke("D"), "DPressed");
    actionMap.put("DPressed", new AbstractAction() {
        public void actionPerformed(ActionEvent e) {
            moveplayer(3);
            lastDirection = 3;
        }
    });

    inputMap.put(KeyStroke.getKeyStroke("SPACE"), "SpacePressed");
    actionMap.put("SpacePressed", new AbstractAction() {
        public void actionPerformed(ActionEvent e) {
            otherjump(lastDirection, current);
        }
    });
}
}