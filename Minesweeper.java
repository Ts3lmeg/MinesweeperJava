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
            Point Loc2 = new Point();
            Border WhiteBorder = BorderFactory.createLineBorder(Color.white ,1);
            boolean start = true;
            int end = 0, Xwidth = 300, mainSize = 30, WhichDifficulty = 1;
            int BoardX = 9, BoardY = 9, numBombs = 9, countingBomb = numBombs;
            int MouseLetGo = 1;
            int[][] minesweeperValue = new int[BoardX][BoardY];
            JFrame WinOrLost = new JFrame();
            JLabel WoL = new JLabel();
            JLabel easyTime = new JLabel();
            JLabel mediumTime = new JLabel();
            JLabel hardTime = new JLabel();
            JFrame frame = new JFrame("Minesweeper");
            JPanel mainGame = new JPanel();
            JPanel up = new JPanel();
            JButton settingsButton = new JButton();
            JButton close = new JButton();
            JPanel SettingsPanel = new JPanel();
            JPanel DifficultyPanel = new JPanel();
            JLabel DifficultyLabel = new JLabel();
            JPanel SizePanel = new JPanel();
            JLabel SizeLabel = new JLabel();
            JButton SizeButton = new JButton();
            JPanel ClickPanel = new JPanel();
            JLabel ClickOnrevealLabel = new JLabel();
            JCheckBox ClickOnrevealChechBox = new JCheckBox();
            JLabel ClickAfterrevealLabel = new JLabel();
            JCheckBox ClickAfterrevealChechBox = new JCheckBox();
            JFormattedTextField Size = new JFormattedTextField();
            JButton easy = new JButton();
            JButton medium = new JButton();
            JButton hard = new JButton();
            JButton reset = new JButton();
            JPanel middle = new JPanel();
            JPanel timerPanel = new JPanel();
            JLabel timerWord = new JLabel();
            JLabel timer = new JLabel();
            JPanel bombCountPanel= new JPanel();
            JLabel bombCountWord = new JLabel(); 
            JLabel bombcount = new JLabel();
            JPanel down = new JPanel();
            JLayeredPane[][] baseCell = new JLayeredPane[BoardY][BoardX]; 
            boolean[][] flag = new boolean[BoardY][BoardX];
            JButton[][] firstLayer = new JButton[BoardY][BoardX];
            JButton[][] secondlayer = new JButton[BoardY][BoardX];
            int[][] value = new int[BoardX][BoardY];
            JFrame SettingsFrame = new JFrame();
            JPanel SettingsUpPanel = new JPanel();
            JLabel SettingsUpLabel = new JLabel();
            JButton SettingsUpButton = new JButton(); 

            Double time = 0.00;
            javax.swing.Timer Time = new javax.swing.Timer(10, e -> {
                time += 0.01;
                timer.setText(String.format("%.2f", time));

            });

            public void showAll() {
                for (int i = 0; i < BoardY; i ++) {
                    for (int I = 0; I < BoardX; I ++) {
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
                    for (int i = 0; i < BoardY; i ++) {
                        for (int I = 0; I < BoardX; I ++) {
                            if (minesweeperValue[i][I] < 9 && secondlayer[i][I].isVisible() == true) {
                                end = 0;
                                return;
                            }
                        }
                    }
                }
                
                if (end == 2) {
                    Time.stop();
                    bombcount.setText("0");
                    WoL.setText("You win!");
                    WoL.setForeground(Color.green);
                    Loc2 = frame.getLocationOnScreen();
                    WinOrLost.setLocation(Loc2.x + Xwidth, Loc2.y);
                    WinOrLost.pack();
                    WinOrLost.setVisible(true);
                    music("Win.wav");
                }
            }
            public void chord(int x, int y, int num) {
                for (int a = -1; a <= 1; a ++) {
                    for (int b = -1; b <= 1; b ++) {
                        if (x + a >= 0 && x + a < BoardX && y + b >= 0 && y + b < BoardY) {
                            if (flag[y + b][x + a] == true) {
                                num --;
                            }
                        }
                    }
                }
                if (num == 0) {
                    for (int a = -1 ; a <= 1 ; a ++) {
                        for (int b = -1; b <= 1; b ++) {
                            if (x + a >= 0 && x + a < BoardX && y + b >= 0 && y + b < BoardY) {
                                if (flag[y + b][x + a] == false) {
                                    secondlayer[y + b][x + a].setVisible(false);
                                    if (minesweeperValue[y + b][x + a] >= 9) {
                                        end = 1;
                                        Time.stop();
                                        music("Lose.wav");
                                        WoL.setText("You lost!");
                                        WoL.setForeground(Color.red);
                                        Loc2 = frame.getLocationOnScreen();
                                        WinOrLost.setLocation(Loc2.x + Xwidth, Loc2.y);
                                        WinOrLost.pack();
                                        WinOrLost.setVisible(true);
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
                if (minesweeperValue[y][x] == 0) {
                    queue.offer(new int []{y, x});
                }
                int[] Current;
                while (queue.isEmpty() == false) {
                Current = queue.poll();
                x = Current[1];
                y = Current[0];
                for (int a = -1; a <= 1; a ++) {
                    for (int b = -1; b <= 1; b ++) {
                        if (x + a >= 0 && x + a < BoardX && y + b >= 0 && y + b < BoardY) {
                            if (secondlayer[y + b][x + a].isVisible() && flag[y + b][x + a] == false) {
                                if (minesweeperValue[y + b][x + a] == 0) {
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
                minesweeperValue = new int[BoardY][BoardX];
                int x, y;
                for (int i = 0; i < numBombs; i ++) {
                    x = rand.nextInt(BoardX);
                    y = rand.nextInt(BoardY);
                    if ((x != cx || y != cy) && minesweeperValue[y][x] < 9) {
                        minesweeperValue[y][x] = 9;
                        for (int a = -1; a <= 1; a ++) {
                            for (int b = -1; b <= 1; b ++) {
                                if (x + a >= 0 && x + a < BoardX && y + b >= 0 && y + b < BoardY) {
                                    minesweeperValue[y + b][x + a] ++;
                                }
                            }
                        }
                    }else {
                        i --;
                    }
                }
                
            }
            public void setTheValues() {
                for (int i = 0; i < BoardY; i ++) {
                    for (int I = 0; I < BoardX; I ++) {
                        if (minesweeperValue[i][I] >= 9) {
                            firstLayer[i][I].setText("B");
                        }else if(minesweeperValue[i][I] == 0) {
                            firstLayer[i][I].setText("");
                        }
                        else {
                            firstLayer[i][I].setText(Integer.toString(minesweeperValue[i][I]));
                        }
                        firstLayer[i][I].setFont(new Font("Courier New", Font.BOLD, mainSize / 2));
                        firstLayer[i][I].setForeground(Color.white);
                    }
                }
            }
            public void measure() {
                close.setFont(new Font("Courier New", Font.BOLD, mainSize / 3));
                reset.setFont(new Font("Courier New", Font.BOLD, mainSize / 3));
                settingsButton.setFont(new Font("Courier New", Font.BOLD, mainSize / 3));
                down.setBorder(BorderFactory.createLineBorder(Color.white, 1));
                down.setLayout(new GridLayout(BoardY,BoardX, 0, 0));
                flag = new boolean[BoardY][BoardX];
                baseCell = new JLayeredPane[BoardY][BoardX];
                value = new int[BoardY][BoardX];
                firstLayer = new JButton[BoardY][BoardX];
                secondlayer = new JButton[BoardY][BoardX];
                up.setPreferredSize(new Dimension(BoardX * mainSize, mainSize));
                middle.setPreferredSize(new Dimension(BoardX * mainSize, mainSize * 2));
                down.setPreferredSize(new Dimension(BoardX * mainSize + 2, BoardY * mainSize + 2));
                mainGame.setSize(BoardX * mainSize, BoardY * mainSize + 90 + 2);
                mainGame.setPreferredSize(new Dimension(BoardX * mainSize, BoardY * mainSize + (mainSize / 3) * 2 + mainSize * 2 + mainSize / 3 + 2));
                frame.pack();
            }
            public void reset() {
                Time.stop();
                time = 0.0;
                timer.setText("0");
                countingBomb = numBombs;
                bombcount.setText(Integer.toString(countingBomb));
                WinOrLost.setVisible(false);
                end = 0;
                down.removeAll();
                start = true;
                for (int i = 0; i < BoardY; i ++) {
                    for (int I = 0; I < BoardX; I ++) {
                        baseCell[i][I] = new JLayeredPane();
                        baseCell[i][I].setPreferredSize(new Dimension(mainSize,mainSize));
                        firstLayer[i][I] = new JButton();
                        firstLayer[i][I].setBackground(Color.black);;
                        firstLayer[i][I].setRolloverEnabled(false);
                        secondlayer[i][I] = new JButton();
                        secondlayer[i][I].setRolloverEnabled(false);
                        firstLayer[i][I].setBounds(0,0,mainSize,mainSize);
                        firstLayer[i][I].setBorder(BorderFactory.createLineBorder(Color.black, 0));
                        firstLayer[i][I].setMargin(new Insets(0, 0, 0, 0));
                        secondlayer[i][I].setBounds(0,0,mainSize,mainSize);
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
                                    chord(c, r, minesweeperValue[r][c]);
                                }
                            }
                        });
                        secondlayer[i][I].addMouseListener(new MouseAdapter() {
                            @Override
                            public void mousePressed(MouseEvent e) {
                                if (SwingUtilities.isLeftMouseButton(e) && end == 0) {
                                    if (start == true && MouseLetGo == 1) {
                                        start = false;
                                        minesweeperSetValue(c, r);
                                        setTheValues();
                                        Time.start();
                                    }
                                    if (flag[r][c] == false && end == 0 && MouseLetGo == 1) {
                                        secondlayer[r][c].setVisible(false);
                                        zeros(c, r);
                                        if (firstLayer[r][c].getText().equals("B")) {
                                            end = 1;
                                            Time.stop();
                                            WoL.setText("You lost!");
                                            music("Lose.wav");
                                            WoL.setForeground(Color.red);
                                            Loc2 = frame.getLocationOnScreen();
                                            WinOrLost.setLocation(Loc2.x + Xwidth, Loc2.y);
                                            WinOrLost.pack();
                                            WinOrLost.setVisible(true);
                                            firstLayer[r][c].setBackground(Color.red);
                                            firstLayer[r][c].setForeground(Color.white);
                                            showAll();
                                        }else {
                                            win();
                                        }
                                    }
                                }
                                if (SwingUtilities.isRightMouseButton(e)) {
                                    if (flag[r][c] == false && end == 0 && MouseLetGo == 1) {
                                        flag[r][c] = true;
                                        secondlayer[r][c].setBackground(Color.red);
                                        countingBomb --;
                                    }else if (end == 0 && MouseLetGo == 1){
                                        flag[r][c] = false;
                                        countingBomb ++;
                                        secondlayer[r][c].setBackground(Color.black);
                                    }
                                    bombcount.setText(Integer.toString(countingBomb));
                                    
                                }
                            }
                            public void mouseReleased(MouseEvent e) {
                                if (SwingUtilities.isLeftMouseButton(e) && end == 0 ) {
                                    if (start == true && secondlayer[r][c].contains(e.getPoint()) && MouseLetGo == 2) {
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
                                            WoL.setText("You lost!");
                                            music("Lose.wav");
                                            WoL.setForeground(Color.red);
                                            Loc2 = frame.getLocationOnScreen();
                                            WinOrLost.setLocation(Loc2.x + Xwidth, Loc2.y);
                                            WinOrLost.pack();
                                            WinOrLost.setVisible(true);
                                            firstLayer[r][c].setBackground(Color.red);
                                            firstLayer[r][c].setForeground(Color.white);
                                            showAll();
                                        }else {
                                            win();
                                        }
                                    }
                                }
                                if (SwingUtilities.isRightMouseButton(e)) {
                                    if (flag[r][c] == false && end == 0 && MouseLetGo == 2) {
                                        flag[r][c] = true;
                                        secondlayer[r][c].setBackground(Color.red);
                                        countingBomb --;
                                    }else if (end == 0 && MouseLetGo == 2){
                                        flag[r][c] = false;
                                        countingBomb ++;
                                        secondlayer[r][c].setBackground(Color.black);
                                    }
                                    bombcount.setText(Integer.toString(countingBomb));
                                    
                                }
                            }

                        });
                    }
                }
                down.revalidate();
                down.repaint();;
            }
            Minesweeper() {
                frame.setLocation(600,100); 
                measure();
                reset();
                WoL.setFont(new Font("Courier New", Font.BOLD, mainSize / 2));
                WoL.setBackground(Color.BLACK);
                WoL.setForeground(Color.WHITE);
                WoL.setOpaque(true);
                WinOrLost.setUndecorated(true);
                WinOrLost.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
                WinOrLost.getContentPane().setBackground(Color.BLACK);
                WinOrLost.setLocationRelativeTo(frame);
                WinOrLost.add(WoL);
                WinOrLost.pack();

                frame.getContentPane().setBackground(Color.black);;
                frame.setDefaultCloseOperation(frame.EXIT_ON_CLOSE);
                frame.setVisible(true);
                frame.setResizable(false);
                
                up.setBackground(Color.BLACK);
                up.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));
                settingsButton.setText("Settings");
                settingsButton.setRolloverEnabled(false);
                settingsButton.setBackground(Color.black);
                settingsButton.setForeground(Color.white);
                settingsButton.setMargin(new Insets(0, 0, 0, 0));
                settingsButton.setFont(new Font("Courier New", Font.BOLD, mainSize / 3));
                settingsButton.addActionListener(e -> {
                    if (SettingsFrame.isVisible() == false) {
                        SettingsFrame.setLocation(100,100); 
                        SettingsFrame.setVisible(true);
                    }else {
                        SettingsFrame.setVisible(false);
                    }
                });
                easy.setPreferredSize(new Dimension(100,20));
                easy.setBackground(Color.black);
                easy.setText("Easy");
                easy.setForeground(Color.green);
                easy.setRolloverEnabled(false);
                easy.addActionListener(e -> {
                    if (WhichDifficulty != 1) {
                        WhichDifficulty = 1;
                        Xwidth = 300;
                        numBombs = 10;
                        countingBomb = numBombs;
                        BoardX = 9;
                        BoardY = 9;
                        measure();
                        reset();
                        }
                });
                medium.setPreferredSize(new Dimension(100,20));
                medium.setBackground(Color.black);
                medium.setText("Medium");
                medium.setForeground(Color.yellow);
                medium.setRolloverEnabled(false);
                medium.addActionListener(e -> {
                    if (WhichDifficulty != 2) {
                        WhichDifficulty = 2;
                        Xwidth = 510;  
                        numBombs = 40;
                        countingBomb = numBombs;
                        BoardX = 16;
                        BoardY = 16;
                        measure();
                        reset();
                        }
                });
                
                hard.setBackground(Color.black);
                hard.setPreferredSize(new Dimension(100,20));
                hard.setText("Hard");
                hard.setForeground(Color.red);
                hard.setRolloverEnabled(false);
                hard.addActionListener(e -> {
                    if (WhichDifficulty != 3) {
                        WhichDifficulty = 3;
                        Xwidth = 930;
                        numBombs = 99;
                        countingBomb = numBombs;
                        BoardX = 30;
                        BoardY = 16;
                        measure();
                        reset();
                    }
                });
                DifficultyLabel.setText("Difficulty:");
                DifficultyLabel.setFont(new Font("Courier New", Font.BOLD,10));
                DifficultyLabel.setForeground(Color.white);
                DifficultyPanel.setBackground(Color.black);
                DifficultyPanel.setOpaque(true);
                DifficultyPanel.setLayout(new GridLayout(0,1));
                DifficultyPanel.add(DifficultyLabel);
                DifficultyPanel.add(easy);
                DifficultyPanel.add(medium);
                DifficultyPanel.add(hard);
                DifficultyPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5));
                DifficultyPanel.setBorder(BorderFactory.createEmptyBorder(20,20,20,5));
                DifficultyPanel.setPreferredSize(new Dimension(450,50));
                DifficultyPanel.setMaximumSize(new Dimension(450,50));
                SettingsUpPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.WHITE));
                SettingsUpPanel.setPreferredSize(new Dimension(450,50));
                SettingsUpPanel.setMaximumSize(new Dimension(450, 50));
                SettingsUpPanel.setBackground(Color.black);
                SettingsUpPanel.setOpaque(true);
                SettingsUpPanel.setLayout(new BorderLayout());
                SettingsUpPanel.add(SettingsUpLabel, BorderLayout.WEST);
                SettingsUpPanel.add(SettingsUpButton, BorderLayout.EAST);
                SettingsUpLabel.setText("Settings");
                SettingsUpLabel.setForeground(Color.white);
                SettingsUpLabel.setFont(new Font("Courier New", Font.BOLD, 30));
                SettingsUpLabel.setBorder(BorderFactory.createEmptyBorder(30, 20,30,0));
                SettingsUpButton.setText("Close");
                SettingsUpButton.setMargin(new Insets(0, 0, 0, 0));
                SettingsUpButton.setBackground(Color.black);
                SettingsUpButton.setForeground(Color.red);
                SettingsUpButton.addActionListener(e -> {
                    SettingsFrame.setVisible(false);
                });
                SettingsUpButton.setBorder(BorderFactory.createLineBorder(Color.white, 1));
                SettingsUpButton.setContentAreaFilled(false);
                SettingsUpButton.setBorder(BorderFactory.createEmptyBorder(5,10,10,20));
                SettingsUpButton.setRolloverEnabled(false);
                SizeLabel.setFont(new Font("Courier New", Font.BOLD, 10));
                SizeLabel.setText("Size:");
                SizeLabel.setForeground(Color.WHITE);
                Size.setPreferredSize(new Dimension(282,20));
                SizeButton.setText("Save");
                SizeButton.setBackground(Color.black);
                SizeButton.setForeground(Color.white);
                SizeButton.setFont(new Font("Courier New", Font.BOLD, 10));
                SizeButton.setBorder(BorderFactory.createLineBorder(Color.white, 1));
                SizeButton.addActionListener(e -> {
                    try {
                        mainSize = Integer.parseInt(Size.getText());
                        measure();
                        reset();
                        return ;
                    }catch (NumberFormatException a){
                        return;
                    }

                });
                SizePanel.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5));
                SizePanel.setBackground(Color.BLACK);
                SizePanel.setOpaque(true);
                SizePanel.add(SizeLabel);
                SizePanel.add(Size);
                SizePanel.add(SizeButton);
                SizePanel.setBorder(BorderFactory.createEmptyBorder(5,20,0,0));
                SizePanel.setMaximumSize(new Dimension(450, 50));
                ClickOnrevealLabel.setText("Reveal on click");
                ClickOnrevealLabel.setFont(new Font("Courier New", Font.BOLD, 10));
                ClickOnrevealLabel.setForeground(Color.white);
                ClickPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5));
                ClickPanel.add(ClickOnrevealLabel);
                ClickPanel.setBackground(Color.BLACK);
                ClickPanel.setOpaque(true);
                ClickPanel.add(ClickOnrevealChechBox);
                ClickPanel.setBorder(BorderFactory.createEmptyBorder(5,20,0,0));
                ClickOnrevealChechBox.setSelected(true);
                ClickOnrevealChechBox.setBackground(Color.black);
                ClickOnrevealChechBox.setOpaque(true);
                ClickOnrevealChechBox.addActionListener(e -> {
                    if (MouseLetGo == 2) {
                    ClickOnrevealChechBox.setSelected(true);
                    ClickAfterrevealChechBox.setSelected(false);
                    MouseLetGo = 1;
                }else {
                    ClickOnrevealChechBox.setSelected(false);
                    ClickAfterrevealChechBox.setSelected(true);
                    MouseLetGo = 2;
                }
                });
                ClickAfterrevealChechBox.addActionListener(e -> {
                        if (MouseLetGo == 2) {
                    ClickOnrevealChechBox.setSelected(true);
                    ClickAfterrevealChechBox.setSelected(false);
                    MouseLetGo = 1;
                }else {
                    ClickOnrevealChechBox.setSelected(false);
                    ClickAfterrevealChechBox.setSelected(true);
                    MouseLetGo = 2;
                }
                });
                ClickAfterrevealLabel.setText("Reveal on click");
                ClickAfterrevealLabel.setFont(new Font("Courier New", Font.BOLD, 10));
                ClickAfterrevealLabel.setForeground(Color.white);
                ClickAfterrevealChechBox.setBackground(Color.BLACK);
                ClickAfterrevealChechBox.setOpaque(true);

                ClickPanel.add(ClickAfterrevealLabel);
                ClickPanel.add(ClickAfterrevealChechBox);
                if (MouseLetGo == 2) {
                    ClickAfterrevealChechBox.setSelected(true);
                    ClickOnrevealChechBox.setSelected(false);
                }
                SettingsPanel.setLayout(new BoxLayout(SettingsPanel, BoxLayout.Y_AXIS));
                SettingsPanel.setPreferredSize(new Dimension(450,500));
                SettingsPanel.add(SettingsUpPanel);
                SettingsPanel.add(DifficultyPanel);
                SettingsPanel.add(SizePanel);
                SettingsPanel.add(ClickPanel);
                SettingsPanel.setBackground(Color.black);
                SettingsPanel.setOpaque(true);
                SettingsFrame.add(SettingsPanel);
                SettingsFrame.setUndecorated(true);
                SettingsFrame.getContentPane().setBackground(Color.BLACK);
                SettingsFrame.pack();
                close.setText("Close the game");
                close.setBackground(Color.black);
                close.setForeground(Color.white);
                close.setMargin(new Insets(0, 0, 0, 0));
                close.setFont(new Font("Courier New", Font.BOLD, mainSize / 3));
                close.setRolloverEnabled(false);
                close.addActionListener(e -> {
                    System.exit(0);
                });
                reset.setText("Reset");
                reset.setBackground(Color.black);
                reset.setForeground(Color.white);
                reset.setMargin(new Insets(0, 0, 0, 0));
                reset.setFont(new Font("Courier New", Font.BOLD, mainSize / 3));
                reset.setRolloverEnabled(false);
                reset.addActionListener(e -> {
                    start = true;
                    measure();
                    reset();
                });
                up.add(settingsButton);
                up.add(reset);
                up.add(close);
                timerPanel.add(timerWord);
                timerPanel.add(timer);
                timerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 0,0));
                timerPanel.setBackground(Color.white);
                timerPanel.setOpaque(true);
                timerWord.setText("Timer:");
                timerWord.setForeground(Color.black);
                timerWord.setFont(new Font("Courier New", Font.BOLD, mainSize / 2));
                timer.setText("0");
                timer.setBackground(Color.white);
                timer.setForeground(Color.black);
                timer.setFont(new Font("Courier New", Font.BOLD, mainSize / 2));
                timer.setOpaque(true);
                timer.setHorizontalAlignment(JLabel.CENTER);
                bombCountPanel.add(bombCountWord);
                bombCountPanel.add(bombcount);
                bombCountPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 0,0));
                bombCountPanel.setBackground(Color.white);
                bombCountPanel.setOpaque(true);
                bombCountWord.setText("Bomb Count:");
                bombCountWord.setForeground(Color.black);
                bombCountWord.setFont(new Font("Courier New", Font.BOLD, mainSize / 2));
                bombcount.setText(Integer.toString(countingBomb));
                bombcount.setBackground(Color.white);
                bombcount.setForeground(Color.black);
                bombcount.setOpaque(true);
                bombcount.setFont(new Font("Courier New", Font.BOLD, mainSize / 2));
                bombcount.setHorizontalAlignment(JLabel.CENTER);
                middle.setBackground(Color.BLACK);
                middle.setLayout(new FlowLayout());
                middle.add(timerPanel);
                middle.add(bombCountPanel);
                middle.setBorder(BorderFactory.createEmptyBorder(15,0,15,0));
                middle.setBorder(BorderFactory.createLineBorder(Color.white, 1));
                mainGame.setBackground(Color.gray);
                mainGame.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 0));
                mainGame.add(up, BorderLayout.NORTH);
                mainGame.add(middle, BorderLayout.CENTER);
                mainGame.add(down, BorderLayout.SOUTH);
                frame.add(mainGame);
                frame.setForeground(Color.gray);
                frame.setLayout(new FlowLayout(FlowLayout.CENTER, mainSize / 3, mainSize / 3));
                frame.pack();
            }
            public static void main(String[] args) {
                new Minesweeper();
            }
        }