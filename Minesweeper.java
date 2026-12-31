import java.util.*;
import java.util.concurrent.Flow;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

public class Minesweeper{
    boolean start = true;
    int BoardX = 9, BoardY = 9, numBombs = 9;
    int WhichDifficulty = 1;
    JFrame frame = new JFrame("Minesweeper");
    JPanel main = new JPanel();
    JPanel up = new JPanel();
    JButton difficulty = new JButton();
    JButton easy = new JButton();
    JButton medium = new JButton();
    JButton hard = new JButton();
    JButton reset = new JButton();
    JPanel middle = new JPanel();
    JLabel timer = new JLabel();
    JLabel bombcount = new JLabel();
    JPanel down = new JPanel();
    JPanel extraUseless = new JPanel();
    JLayeredPane[][] baseCell = new JLayeredPane[BoardY][BoardX]; 
    JButton[][] firstLayer = new JButton[BoardY][BoardX];
    JButton[][] secondlayer = new JButton[BoardY][BoardX];
    int[][] value = new int[BoardX][BoardY];

    JFrame Settings = new JFrame();
    public void measure() {
        down.setLayout(new GridLayout(BoardY,BoardX, 0, 0));
        baseCell = new JLayeredPane[BoardY][BoardX];
        value = new int[BoardY][BoardX];
        firstLayer = new JButton[BoardY][BoardX];
        secondlayer = new JButton[BoardY][BoardX];
        frame.setLocation(400,100); 
        up.setPreferredSize(new Dimension(BoardX * 30, 20));
        middle.setPreferredSize(new Dimension(BoardX * 30, 60));
        down.setPreferredSize(new Dimension(BoardX * 30, BoardY * 30));
        main.setSize(BoardX * 30, BoardY * 30 + 90);
        main.setPreferredSize(new Dimension(BoardX * 30, BoardY * 30 + 80));
        frame.pack();
        if (Settings.isVisible() == true) {
            Point settingsLoc = difficulty.getLocationOnScreen();
            Settings.setLocation(settingsLoc.x - 110, settingsLoc.y);
        }
    }
    public void MinesweeperGrid(int cx, int cy) {
    measure();
    reset();
    Random rc = new Random();
        int randomX, randomY;
        for (int i = 0; i <= numBombs; i ++) {
            randomX = rc.nextInt(BoardX);
            randomY = rc.nextInt(BoardY);
            if (randomX != cx || randomY != cy && value[randomX][randomY] < 9) {
                value[randomY][randomX] = 9;
                for (int a = -1; a <= 1; a ++) {
                    for (int b = -1; b <= 1; b ++) {
                        if (randomX + a >= 0 && randomX + a < BoardX && randomY + b >= 0 && randomY + b < BoardY ) {
                            value[randomY + b][randomX + a] ++;
                        }
                    }
                }
            }else {   
                i --;
            }
    }
    for (int i = 0; i < BoardY; i ++) {
            for (int I = 0; I < BoardX; I ++) {
                secondlayer[i][I] = new JButton();
                secondlayer[i][I].setText(Integer.toString(value[i][I]));
                }
            }
}
    public void reset() {
        down.removeAll();
        start = true;
        for (int i = 0; i < BoardY; i ++) {
            for (int I = 0; I < BoardX; I ++) {
                baseCell[i][I] = new JLayeredPane();
                baseCell[i][I].setPreferredSize(new Dimension(30,30));
                baseCell[i][I].setBackground(Color.red);
                firstLayer[i][I] = new JButton();
                secondlayer[i][I] = new JButton();
                firstLayer[i][I].setText(Integer.toString(value[i][I]));
                firstLayer[i][I].setBounds(0,0,30,30);
                firstLayer[i][I].setMargin(new Insets(0, 0, 0, 0));
                secondlayer[i][I].setBounds(0,0,30,30);
                secondlayer[i][I].setVisible(true);
                secondlayer[i][I].setBackground(Color.pink);
                baseCell[i][I].add(firstLayer[i][I], JLayeredPane.DEFAULT_LAYER);
                baseCell[i][I].add(secondlayer[i][I], JLayeredPane.PALETTE_LAYER);
                down.add(baseCell[i][I]);
                int r = i, c = I;
                secondlayer[i][I].addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {
                        if (SwingUtilities.isLeftMouseButton(e)) {
                            if (start == true) {
                                MinesweeperGrid(c, r); 
                                start = false;
                            }
                        }
                    }
                });
            }
        }
    }
    Minesweeper() {
        measure();
        reset();
        frame.getContentPane().setBackground(Color.black);;
        frame.setDefaultCloseOperation(frame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);
        
        up.setBackground(Color.BLACK);
        up.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));
        difficulty.setText("Difficulty");
        difficulty.setRolloverEnabled(false);
        difficulty.setBackground(Color.black);
        difficulty.setForeground(Color.white);
        difficulty.setMargin(new Insets(0, 0, 0, 0));
        difficulty.setFont(new Font("Arial", Font.BOLD, 10));
        difficulty.addActionListener(e -> {
            if (Settings.isVisible() == false) {
                Point settingsLoc = difficulty.getLocationOnScreen();
                Settings.setLocation(settingsLoc.x - 110, settingsLoc.y);
                Settings.setVisible(true);
            }else {
                Settings.setVisible(false);
            }
        });
        easy.setPreferredSize(new Dimension(100,20));
        easy.setBackground(Color.black);
        easy.setText("Easy");
        easy.setForeground(Color.white);
        easy.setRolloverEnabled(false);
        easy.addActionListener(e -> {
            if (WhichDifficulty != 1) {
                WhichDifficulty = 1;
                numBombs = 10;
                BoardX = 9;
                BoardY = 9;
                measure();
                reset();
                }
        });
        medium.setPreferredSize(new Dimension(100,20));
        medium.setBackground(Color.black);
        medium.setText("Medium");
        medium.setForeground(Color.white);
        medium.setRolloverEnabled(false);
        medium.addActionListener(e -> {
            if (WhichDifficulty != 2) {
                WhichDifficulty = 2;
                numBombs = 40;
                BoardX = 16;
                BoardY = 16;
                measure();
                reset();
                }
        });
        
        hard.setBackground(Color.black);
        hard.setPreferredSize(new Dimension(100,20));
        hard.setText("Hard");
        hard.setForeground(Color.white);
        hard.setRolloverEnabled(false);
        hard.addActionListener(e -> {
            if (WhichDifficulty != 3) {
                WhichDifficulty = 3;
                numBombs = 99;
                BoardX = 30;
                BoardY = 16;
                measure();
                reset();
            }
        });

        Settings.setUndecorated(true);
        Settings.add(easy, BorderLayout.NORTH);
        Settings.add(medium, BorderLayout.CENTER);
        Settings.add(hard, BorderLayout.SOUTH);
        Settings.setLayout(new GridLayout(3,1, 5, 5));
        Settings.pack();
        reset.setText("Reset");
        reset.setBackground(Color.black);
        reset.setForeground(Color.white);
        reset.setMargin(new Insets(0, 0, 0, 0));
        reset.setFont(new Font("Arial", Font.BOLD, 10));
        reset.setRolloverEnabled(false);
        reset.addActionListener(e -> {
            start = true;
            measure();
            reset();
        });
        up.add(difficulty);
        up.add(reset);
        middle.setBackground(Color.blue);
        middle.add(timer);
        middle.add(bombcount);
        timer.setText("Test");
        bombcount.setText("Test");
        down.setBackground(Color.green);
        extraUseless.setPreferredSize(new Dimension(BoardX ,10));

        main.setBackground(Color.gray);
        main.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 0));
        main.add(up, BorderLayout.NORTH);
        main.add(middle, BorderLayout.CENTER);
        main.add(down, BorderLayout.SOUTH);
        frame.add(main);
        frame.setForeground(Color.gray);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        frame.pack();
    }
    public static void main(String[] args) {
        new Minesweeper();
    }
}