import java.util.*;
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

    JFrame Settings = new JFrame();
    public void measure() {
        frame.setLocation(400,100);
        up.setPreferredSize(new Dimension(BoardX * 30, 20));
        middle.setPreferredSize(new Dimension(BoardX * 30, 60));
        down.setPreferredSize(new Dimension(BoardX * 30, BoardY * 30));
        main.setSize(BoardX * 30, BoardY * 30 + 80);
        main.setPreferredSize(new Dimension(BoardX * 30, BoardY * 30 + 80));
        frame.pack();
        if (Settings.isVisible() == true) {
            Point settingsLoc = difficulty.getLocationOnScreen();
            Settings.setLocation(settingsLoc.x - 100, settingsLoc.y);
        }
    }
    public class MinesweeperGrid {
    Random rc = new Random();
    public void MinesweeperGrid(int bx,int by, int cx, int cy, int bomb) {
        int randomX, randomY;
        int[][] value = new int[bx][by];
        for (int i = 0; i < bomb; i ++) {
            randomX = rc.nextInt(bx);
            randomY = rc.nextInt(by);
            if (randomX != cx || randomY != cy && value[randomX][randomY] < 9) {
                value[randomX][randomY] = 9;
                for (int a = -1; a <= 1; a ++) {
                    for (int b = -1; b <= 1; b ++) {
                        if (randomX + a >= 0 && randomX + a < bx && randomY + b >= 0 && randomY + b < by ) {
                            value[randomX + a][randomY + b] ++;
                        }
                    }
                }
            }else {   
                i --;
            }
        }
    }
}
    Minesweeper() {
        measure();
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
                Settings.setLocation(settingsLoc.x - 100, settingsLoc.y);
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
            }
        });

        Settings.setUndecorated(true);
        Settings.add(easy, BorderLayout.NORTH);
        Settings.add(medium, BorderLayout.CENTER);
        Settings.add(hard, BorderLayout.SOUTH);
        Settings.pack();
        reset.setText("Reset");
        reset.setBackground(Color.black);
        reset.setForeground(Color.white);
        reset.setMargin(new Insets(0, 0, 0, 0));
        reset.setFont(new Font("Arial", Font.BOLD, 10));
        reset.setRolloverEnabled(false);
        reset.addActionListener(e -> {
            start = true;
        });
        up.add(difficulty);
        up.add(reset);
        middle.setBackground(Color.blue);
        middle.add(timer);
        middle.add(bombcount);
        timer.setText("Test");
        bombcount.setText("Test");
        down.setBackground(Color.green);

        frame.add(up, BorderLayout.NORTH);
        frame.add(middle, BorderLayout.CENTER);
        frame.add(down, BorderLayout.SOUTH);
        frame.pack();
    }
    public static void main(String[] args) {
        new Minesweeper();
    }
}