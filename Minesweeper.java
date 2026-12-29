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
    JPanel down = new JPanel();

    JFrame Settings = new JFrame();
    Minesweeper() {
        frame.setDefaultCloseOperation(frame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);

        up.setPreferredSize(new Dimension(BoardX * 30, 20));
        up.setBackground(Color.red);
        up.setBorder(new EmptyBorder(null));
        difficulty.setText("Difficulty");
        difficulty.setBackground(Color.black);
        difficulty.setForeground(Color.white);
        difficulty.setMargin(new Insets(0, 0, 0, 0));
        difficulty.setFont(new Font("Arial", Font.BOLD, 10));
        reset.setText("Reset");
        reset.setBackground(Color.black);
        reset.setForeground(Color.white);
        reset.setMargin(new Insets(0, 0, 0, 0));
        reset.setFont(new Font("Arial", Font.BOLD, 10));
        up.add(difficulty);
        up.add(reset);
        middle.setPreferredSize(new Dimension(BoardX * 30, 60));
        middle.setBackground(Color.blue);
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