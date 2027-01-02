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


        public class Minesweeper{
            settings Settings = new settings(this);
            Point Loc2 = new Point();
            Border WhiteBorder = BorderFactory.createLineBorder(Color.white ,1);
            boolean start = true;
            int end = 0;
            int[][] MinesweeperValue = new int[Settings.BoardX][Settings.BoardY];
            JFrame ResultFrame = new JFrame();
            JLabel ResultLabel = new JLabel();
            JFrame MainFrame = new JFrame("Minesweeper");
            JPanel MainGame = new JPanel();
            JPanel UpPanel = new JPanel();
            JButton SettingsButton = new JButton();
            JButton CloseButton = new JButton();
            
            JButton ResetButton = new JButton();
            JPanel MiddlePanel = new JPanel();
            JPanel timerPanel = new JPanel();
            JLabel timerWord = new JLabel();
            JLabel timer = new JLabel();
            JPanel bombCountPanel= new JPanel();
            JLabel bombCountWord = new JLabel(); 
            JLabel bombcount = new JLabel();
            JPanel down = new JPanel();
            JLayeredPane[][] baseCell = new JLayeredPane[Settings.BoardY][Settings.BoardX]; 
            boolean[][] flag = new boolean[Settings.BoardY][Settings.BoardX];
            JButton[][] firstLayer = new JButton[Settings.BoardY][Settings.BoardX];
            JButton[][] secondlayer = new JButton[Settings.BoardY][Settings.BoardX];
            int[][] value = new int[Settings.BoardX][Settings.BoardY];

            Double time = 0.00;
            javax.swing.Timer Time = new javax.swing.Timer(10, e -> {
                time += 0.01;
                timer.setText(String.format("%.2f", time));

            });
            public void showAll() {
                for (int i = 0; i < Settings.BoardY; i ++) {
                    for (int I = 0; I < Settings.BoardX; I ++) {
                        secondlayer[i][I].setVisible(false);
                    }
                }
            }

            public void music(String name) {
                try(AudioInputStream audio = AudioSystem.getAudioInputStream(new File("Musics/" + name))) {
                    Clip clip = AudioSystem.getClip();
                    clip.open(audio);
                    clip.addLineListener(e -> {
                        if (e.getType() == LineEvent.Type.STOP) {
                            clip.close();
                        }
                    });
                    FloatControl volume = (FloatControl)
                        clip.getControl(FloatControl.Type.MASTER_GAIN);
                    volume.setValue(-18.0f);
                    clip.start();
                }catch(Exception e) {
                    e.printStackTrace();
                }
            }
            public void win() {
                if (end != 1) {
                    end = 2;
                    for (int i = 0; i < Settings.BoardY; i ++) {
                        for (int I = 0; I < Settings.BoardX; I ++) {
                            if (MinesweeperValue[i][I] < 9 && secondlayer[i][I].isVisible() == true) {
                                end = 0;
                                return;
                            }
                        }
                    }
                }
                
                if (end == 2) {
                    Time.stop();
                    bombcount.setText("0");
                    ResultLabel.setText("You win!");
                    ResultLabel.setForeground(Color.green);
                    Loc2 = MainFrame.getLocationOnScreen();
                    ResultFrame.setLocation(Loc2.x + Settings.Xwidth, Loc2.y);
                    ResultFrame.pack();
                    ResultFrame.setVisible(true);
                    music("Win.wav");
                }
            }
            public void chord(int x, int y, int num) {
                for (int a = -1; a <= 1; a ++) {
                    for (int b = -1; b <= 1; b ++) {
                        if (x + a >= 0 && x + a < Settings.BoardX && y + b >= 0 && y + b < Settings.BoardY) {
                            if (flag[y + b][x + a] == true) {
                                num --;
                            }
                        }
                    }
                }
                if (num == 0) {
                    for (int a = -1 ; a <= 1 ; a ++) {
                        for (int b = -1; b <= 1; b ++) {
                            if (x + a >= 0 && x + a < Settings.BoardX && y + b >= 0 && y + b < Settings.BoardY) {
                                if (flag[y + b][x + a] == false) {
                                    secondlayer[y + b][x + a].setVisible(false);
                                    if (MinesweeperValue[y + b][x + a] >= 9) {
                                        end = 1;
                                        Time.stop();
                                        music("Lose.wav");
                                        ResultLabel.setText("You lost!");
                                        ResultLabel.setForeground(Color.red);
                                        Loc2 = MainFrame.getLocationOnScreen();
                                        ResultFrame.setLocation(Loc2.x + Settings.Xwidth, Loc2.y);
                                        ResultFrame.pack();
                                        ResultFrame.setVisible(true);
                                        firstLayer[y + b][x + a].setBackground(Color.red);
                                        firstLayer[y + b][x + a].setForeground(Color.white);
                                        showAll();
                                    }
                                    zeros(x + a, y + b);
                                }
                            }
                        }
                    }
                }
                win();
            }

            public void zeros(int x, int y) {
                Queue<int[]> queue = new LinkedList<>();
                if (MinesweeperValue[y][x] == 0) {
                    queue.offer(new int []{y, x});
                }
                int[] Current;
                while (queue.isEmpty() == false) {
                Current = queue.poll();
                x = Current[1];
                y = Current[0];
                for (int a = -1; a <= 1; a ++) {
                    for (int b = -1; b <= 1; b ++) {
                        if (x + a >= 0 && x + a < Settings.BoardX && y + b >= 0 && y + b < Settings.BoardY) {
                            if (secondlayer[y + b][x + a].isVisible() && flag[y + b][x + a] == false) {
                                if (MinesweeperValue[y + b][x + a] == 0) {
                                    queue.offer(new int[] {y + b, x + a});
                                }
                                secondlayer[y + b][x + a].setVisible(false);
                            }
                        }
                    }
                }
                
            }

            }
            public void minesweeperSetValue(int cx, int cy) {
                Random rand = new Random();
                MinesweeperValue = new int[Settings.BoardY][Settings.BoardX];
                int x, y;
                for (int i = 0; i < Settings.numBombs; i ++) {
                    x = rand.nextInt(Settings.BoardX);
                    y = rand.nextInt(Settings.BoardY);
                    if ((x != cx || y != cy) && MinesweeperValue[y][x] < 9) {
                        MinesweeperValue[y][x] = 9;
                        for (int a = -1; a <= 1; a ++) {
                            for (int b = -1; b <= 1; b ++) {
                                if (x + a >= 0 && x + a < Settings.BoardX && y + b >= 0 && y + b < Settings.BoardY) {
                                    MinesweeperValue[y + b][x + a] ++;
                                }
                            }
                        }
                    }else {
                        i --;
                    }
                }
                
            }
            public void setTheValues() {
                for (int i = 0; i < Settings.BoardY; i ++) {
                    for (int I = 0; I < Settings.BoardX; I ++) {
                        if (MinesweeperValue[i][I] >= 9) {
                            firstLayer[i][I].setText("B");
                        }else if(MinesweeperValue[i][I] == 0) {
                            firstLayer[i][I].setText("");
                        }
                        else {
                            firstLayer[i][I].setText(Integer.toString(MinesweeperValue[i][I]));
                        }
                        firstLayer[i][I].setFont(new Font("Courier New", Font.BOLD, Settings.mainSize / 2));
                        firstLayer[i][I].setForeground(Color.white);
                    }
                }
            }
            public void measure() {
                CloseButton.setFont(new Font("Courier New", Font.BOLD, Settings.mainSize / 3));
                ResetButton.setFont(new Font("Courier New", Font.BOLD, Settings.mainSize / 3));
                SettingsButton.setFont(new Font("Courier New", Font.BOLD, Settings.mainSize / 3));
                down.setBorder(BorderFactory.createLineBorder(Color.white, 1));
                down.setLayout(new GridLayout(Settings.BoardY,Settings.BoardX, 0, 0));
                flag = new boolean[Settings.BoardY][Settings.BoardX];
                baseCell = new JLayeredPane[Settings.BoardY][Settings.BoardX];
                value = new int[Settings.BoardY][Settings.BoardX];
                firstLayer = new JButton[Settings.BoardY][Settings.BoardX];
                secondlayer = new JButton[Settings.BoardY][Settings.BoardX];
                UpPanel.setPreferredSize(new Dimension(Settings.BoardX * Settings.mainSize, Settings.mainSize));
                MiddlePanel.setPreferredSize(new Dimension(Settings.BoardX * Settings.mainSize, Settings.mainSize * 2));
                down.setPreferredSize(new Dimension(Settings.BoardX * Settings.mainSize + 2, Settings.BoardY * Settings.mainSize + 2));
                MainGame.setSize(Settings.BoardX * Settings.mainSize, Settings.BoardY * Settings.mainSize + 90 + 2);
                MainGame.setPreferredSize(new Dimension(Settings.BoardX * Settings.mainSize, Settings.BoardY * Settings.mainSize + (Settings.mainSize / 3) * 2 + Settings.mainSize * 2 + Settings.mainSize / 3 + 2));
                MainFrame.pack();
            }
            public void Reset() {
                Time.stop();
                time = 0.0;
                timer.setText("0");
                Settings.countingBomb = Settings.numBombs;
                bombcount.setText(Integer.toString(Settings.countingBomb));
                ResultFrame.setVisible(false);
                end = 0;
                down.removeAll();
                start = true;
                for (int i = 0; i < Settings.BoardY; i ++) {
                    for (int I = 0; I < Settings.BoardX; I ++) {
                        baseCell[i][I] = new JLayeredPane();
                        baseCell[i][I].setPreferredSize(new Dimension(Settings.mainSize,Settings.mainSize));
                        firstLayer[i][I] = new JButton();
                        firstLayer[i][I].setBackground(Color.black);;
                        firstLayer[i][I].setRolloverEnabled(false);
                        secondlayer[i][I] = new JButton();
                        secondlayer[i][I].setRolloverEnabled(false);
                        firstLayer[i][I].setBounds(0,0,Settings.mainSize,Settings.mainSize);
                        firstLayer[i][I].setBorder(BorderFactory.createLineBorder(Color.black, 0));
                        firstLayer[i][I].setMargin(new Insets(0, 0, 0, 0));
                        secondlayer[i][I].setBounds(0,0,Settings.mainSize,Settings.mainSize);
                        secondlayer[i][I].setVisible(true);
                        secondlayer[i][I].setBackground(Color.black);
                        secondlayer[i][I].setBorder(BorderFactory.createLineBorder(Color.white, 1));
                        baseCell[i][I].add(firstLayer[i][I], JLayeredPane.DEFAULT_LAYER);
                        baseCell[i][I].add(secondlayer[i][I], JLayeredPane.PALETTE_LAYER);
                        down.add(baseCell[i][I]);   
                        int r = i, c = I;
                        firstLayer[i][I].addMouseListener(new MouseAdapter() {
                            @Override
                            public void mousePressed(MouseEvent e) {
                                if (SwingUtilities.isLeftMouseButton(e) && end == 0) {
                                    chord(c, r, MinesweeperValue[r][c]);
                                }
                            }
                        });
                        secondlayer[i][I].addMouseListener(new MouseAdapter() {
                            @Override
                            public void mousePressed(MouseEvent e) {
                                if (SwingUtilities.isLeftMouseButton(e) && end == 0) {
                                    if (start == true && Settings.MouseLetGo == 1) {
                                        start = false;
                                        minesweeperSetValue(c, r);
                                        setTheValues();
                                        Time.start();
                                    }
                                    if (flag[r][c] == false && end == 0 && Settings.MouseLetGo == 1) {
                                        secondlayer[r][c].setVisible(false);
                                        zeros(c, r);
                                        if (firstLayer[r][c].getText().equals("B")) {
                                            end = 1;
                                            Time.stop();
                                            ResultLabel.setText("You lost!");
                                            music("Lose.wav");
                                            ResultLabel.setForeground(Color.red);
                                            Loc2 = MainFrame.getLocationOnScreen();
                                            ResultFrame.setLocation(Loc2.x + Settings.Xwidth, Loc2.y);
                                            ResultFrame.pack();
                                            ResultFrame.setVisible(true);
                                            firstLayer[r][c].setBackground(Color.red);
                                            firstLayer[r][c].setForeground(Color.white);
                                            showAll();
                                        }else {
                                            win();
                                        }
                                    }
                                }
                                if (SwingUtilities.isRightMouseButton(e)) {
                                    if (flag[r][c] == false && end == 0 && Settings.MouseLetGo == 1) {
                                        flag[r][c] = true;
                                        secondlayer[r][c].setBackground(Color.red);
                                        Settings.countingBomb --;
                                    }else if (end == 0 && Settings.MouseLetGo == 1){
                                        flag[r][c] = false;
                                        Settings.countingBomb ++;
                                        secondlayer[r][c].setBackground(Color.black);
                                    }
                                    bombcount.setText(Integer.toString(Settings.countingBomb));
                                    
                                }
                            }
                            public void mouseReleased(MouseEvent e) {
                                if (SwingUtilities.isLeftMouseButton(e) && end == 0 ) {
                                    if (start == true && secondlayer[r][c].contains(e.getPoint()) && Settings.MouseLetGo == 2) {
                                        start = false;
                                        minesweeperSetValue(c, r);
                                        setTheValues();
                                        Time.start();
                                    }
                                    if (flag[r][c] == false && end == 0 && secondlayer[r][c].contains(e.getPoint())) {
                                        secondlayer[r][c].setVisible(false);
                                        zeros(c, r);
                                        if (firstLayer[r][c].getText().equals("B")) {
                                            end = 1;
                                            Time.stop();
                                            ResultLabel.setText("You lost!");
                                            music("Lose.wav");
                                            ResultLabel.setForeground(Color.red);
                                            Loc2 = MainFrame.getLocationOnScreen();
                                            ResultFrame.setLocation(Loc2.x + Settings.Xwidth, Loc2.y);
                                            ResultFrame.pack();
                                            ResultFrame.setVisible(true);
                                            firstLayer[r][c].setBackground(Color.red);
                                            firstLayer[r][c].setForeground(Color.white);
                                            showAll();
                                        }else {
                                            win();
                                        }
                                    }
                                }
                                if (SwingUtilities.isRightMouseButton(e)) {
                                    if (flag[r][c] == false && end == 0 && Settings.MouseLetGo == 2) {
                                        flag[r][c] = true;
                                        secondlayer[r][c].setBackground(Color.red);
                                        Settings.countingBomb --;
                                    }else if (end == 0 && Settings.MouseLetGo == 2){
                                        flag[r][c] = false;
                                        Settings.countingBomb ++;
                                        secondlayer[r][c].setBackground(Color.black);
                                    }
                                    bombcount.setText(Integer.toString(Settings.countingBomb));
                                    
                                }
                            }

                        });
                    }
                }
                down.revalidate();
                down.repaint();;
            }
            Minesweeper() {
                MainFrame.setLocation(600,100); 
                measure();
                Reset();
                ResultLabel.setFont(new Font("Courier New", Font.BOLD, Settings.mainSize / 2));
                ResultLabel.setBackground(Color.BLACK);
                ResultLabel.setForeground(Color.WHITE);
                ResultLabel.setOpaque(true);
                ResultFrame.setUndecorated(true);
                ResultFrame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
                ResultFrame.getContentPane().setBackground(Color.BLACK);
                ResultFrame.setLocationRelativeTo(MainFrame);
                ResultFrame.add(ResultLabel);
                ResultFrame.pack();

                MainFrame.getContentPane().setBackground(Color.black);;
                MainFrame.setDefaultCloseOperation(MainFrame.EXIT_ON_CLOSE);
                MainFrame.setVisible(true);
                MainFrame.setResizable(false);
                
                UpPanel.setBackground(Color.BLACK);
                UpPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));
                SettingsButton.setText("Settings");
                SettingsButton.setRolloverEnabled(false);
                SettingsButton.setBackground(Color.black);
                SettingsButton.setForeground(Color.white);
                SettingsButton.setMargin(new Insets(0, 0, 0, 0));
                SettingsButton.setFont(new Font("Courier New", Font.BOLD, Settings.mainSize / 3));
                SettingsButton.addActionListener(e -> {
                    Settings.SetLocation();
                });
                

                CloseButton.setText("Close the game");
                CloseButton.setBackground(Color.black);
                CloseButton.setForeground(Color.white);
                CloseButton.setMargin(new Insets(0, 0, 0, 0));
                CloseButton.setFont(new Font("Courier New", Font.BOLD, Settings.mainSize / 3));
                CloseButton.setRolloverEnabled(false);
                CloseButton.addActionListener(e -> {
                    System.exit(0);
                });
                ResetButton.setText("Reset");
                ResetButton.setBackground(Color.black);
                ResetButton.setForeground(Color.white);
                ResetButton.setMargin(new Insets(0, 0, 0, 0));
                ResetButton.setFont(new Font("Courier New", Font.BOLD, Settings.mainSize / 3));
                ResetButton.setRolloverEnabled(false);
                ResetButton.addActionListener(e -> {
                    start = true;
                    measure();
                    Reset();
                });
                UpPanel.add(SettingsButton);
                UpPanel.add(ResetButton);
                UpPanel.add(CloseButton);
                timerPanel.add(timerWord);
                timerPanel.add(timer);
                timerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 0,0));
                timerPanel.setBackground(Color.white);
                timerPanel.setOpaque(true);
                timerWord.setText("Timer:");
                timerWord.setForeground(Color.black);
                timerWord.setFont(new Font("Courier New", Font.BOLD, Settings.mainSize / 2));
                timer.setText("0");
                timer.setBackground(Color.white);
                timer.setForeground(Color.black);
                timer.setFont(new Font("Courier New", Font.BOLD, Settings.mainSize / 2));
                timer.setOpaque(true);
                timer.setHorizontalAlignment(JLabel.CENTER);
                bombCountPanel.add(bombCountWord);
                bombCountPanel.add(bombcount);
                bombCountPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 0,0));
                bombCountPanel.setBackground(Color.white);
                bombCountPanel.setOpaque(true);
                bombCountWord.setText("Bomb Count:");
                bombCountWord.setForeground(Color.black);
                bombCountWord.setFont(new Font("Courier New", Font.BOLD, Settings.mainSize / 2));
                bombcount.setText(Integer.toString(Settings.countingBomb));
                bombcount.setBackground(Color.white);
                bombcount.setForeground(Color.black);
                bombcount.setOpaque(true);
                bombcount.setFont(new Font("Courier New", Font.BOLD, Settings.mainSize / 2));
                bombcount.setHorizontalAlignment(JLabel.CENTER);
                MiddlePanel.setBackground(Color.BLACK);
                MiddlePanel.setLayout(new FlowLayout());
                MiddlePanel.add(timerPanel);
                MiddlePanel.add(bombCountPanel);
                MiddlePanel.setBorder(BorderFactory.createEmptyBorder(15,0,15,0));
                MiddlePanel.setBorder(BorderFactory.createLineBorder(Color.white, 1));
                MainGame.setBackground(Color.gray);
                MainGame.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 0));
                MainGame.add(UpPanel, BorderLayout.NORTH);
                MainGame.add(MiddlePanel, BorderLayout.CENTER);
                MainGame.add(down, BorderLayout.SOUTH);
                MainFrame.add(MainGame);
                MainFrame.setForeground(Color.gray);
                MainFrame.setLayout(new FlowLayout(FlowLayout.CENTER, Settings.mainSize / 3, Settings.mainSize / 3));
                MainFrame.pack();
            }
            public static void main(String[] args) {
                new Minesweeper();
            }
        }