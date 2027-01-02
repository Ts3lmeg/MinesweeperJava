        import java.util.*;
        import java.util.Queue;
        import java.awt.*;
        import java.awt.event.*;
        import javax.sound.sampled.*;
        import javax.swing.*;
        import javax.swing.border.Border;
        import javax.swing.border.EmptyBorder;
        import java.io.File;
        import javax.swing.Timer;

    public class MinesweeperValue {
        Minesweeper Game;
        int [][] value;
        MinesweeperValue(Minesweeper Game) {
            this.Game = Game;
            value = new int[Game.Settings.BoardX][Game.Settings.BoardY];
        }
        public void setTheValues() {
                for (int i = 0; i < Game.Settings.BoardY; i ++) {
                    for (int I = 0; I < Game.Settings.BoardX; I ++) {
                        if (value[i][I] >= 9) {
                            Game.firstLayer[i][I].setText("B");
                        }else if(value[i][I] == 0) {
                            Game.firstLayer[i][I].setText("");
                        }
                        else {
                            Game.firstLayer[i][I].setText(Integer.toString(value[i][I]));
                        }
                        Game.firstLayer[i][I].setFont(new Font("Courier New", Font.BOLD, Game.Settings.mainSize / 2));
                        Game.firstLayer[i][I].setForeground(Color.white);
                    }
                }
            }
        public void minesweeperSetValue(int cx, int cy) {
                    Random rand = new Random();
                    value = new int[Game.Settings.BoardY][Game.Settings.BoardX];
                    int x, y;
                    for (int i = 0; i < Game.Settings.numBombs; i ++) {
                        x = rand.nextInt(Game.Settings.BoardX);
                        y = rand.nextInt(Game.Settings.BoardY);
                        if ((x != cx || y != cy) && value[y][x] < 9) {
                            value[y][x] = 9;
                            for (int a = -1; a <= 1; a ++) {
                                for (int b = -1; b <= 1; b ++) {
                                    if (x + a >= 0 && x + a < Game.Settings.BoardX && y + b >= 0 && y + b < Game.Settings.BoardY) {
                                        value[y + b][x + a] ++;
                                    }
                                }
                            }
                        }else {
                            i --;
                        }
                    }
                    
                }
        
    }
