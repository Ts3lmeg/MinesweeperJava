import java.util.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

public class Minesweeper{
    int BoardX = 9, BoardY = 9;
    JFrame frame = new JFrame();
    JPanel up = new JPanel();
    JButton difficulty = new JButton();
    JButton reset = new JButton();
    JPanel middle = new JPanel();
    JLabel timer = new JLabel();
    JLabel bombcount = new JLabel();
    JPanel down = new JPanel();

    JFrame Settings = new JFrame();
    Minesweeper() {
        frame.setDefaultCloseOperation(frame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);

        up.setPreferredSize(new Dimension(BoardX * 30, 20));
        up.setBackground(Color.red);
        up.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));
        difficulty.setText("Difficulty");
        difficulty.setPreferredSize(new Dimension(100,20));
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
        Settings.setSize(100,20);
        Settings.setUndecorated(true);
        reset.setText("Reset");
        reset.setBackground(Color.black);
        reset.setForeground(Color.white);
        reset.setMargin(new Insets(0, 0, 0, 0));
        reset.setFont(new Font("Arial", Font.BOLD, 10));
        reset.setPreferredSize(new Dimension(100,20));
        up.add(difficulty);
        up.add(reset);
        middle.setPreferredSize(new Dimension(BoardX * 30, 60));
        middle.setBackground(Color.blue);
        middle.add(timer);
        middle.add(bombcount);
        timer.setText("Test");
        bombcount.setText("Test");
        down.setPreferredSize(new Dimension(BoardX * 30, BoardY * 30));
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