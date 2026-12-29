import java.util.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Minesweeper{
    int BoardX = 9, BoardY = 9;
    JFrame frame = new JFrame();
    JPanel up = new JPanel();
    JPanel middle = new JPanel();
    JPanel down = new JPanel();

    Minesweeper() {
        frame.setDefaultCloseOperation(frame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);

        up.setPreferredSize(new Dimension(BoardX * 30, 20));
        up.setBackground(Color.red);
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