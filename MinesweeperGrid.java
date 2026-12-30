import java.util.*;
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
