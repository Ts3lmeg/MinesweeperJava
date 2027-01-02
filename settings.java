    import java.util.*;
    import java.util.Queue;
import java.util.concurrent.Flow;
import java.awt.*;
    import java.awt.event.*;
    import javax.sound.sampled.*;
    import javax.swing.*;
    import javax.swing.border.Border;
    import javax.swing.border.EmptyBorder;
    import java.io.File;
    import javax.swing.Timer;

public class settings {
    private Minesweeper Game;

        int Xwidth = 300, mainSize = 30, WhichDifficulty = 1;
        int BoardX = 9, BoardY = 9, numBombs = 9, countingBomb = numBombs;
        int MouseLetGo = 1;

            JFrame SettingsFrame = new JFrame();
            JPanel SettingsPanel = new JPanel();
            JPanel SettingsUpPanel = new JPanel();
            JLabel SettingsUpLabel = new JLabel();
            JButton SettingsUpButton = new JButton(); 
            JPanel DifficultyPanel = new JPanel();
            JLabel DifficultyLabel = new JLabel();

            JButton easy = new JButton();
            JButton medium = new JButton();
            JButton hard = new JButton();

            JPanel SizePanel = new JPanel();
            JLabel SizeLabel = new JLabel();
            JButton SizeButton = new JButton();
            JFormattedTextField Size = new JFormattedTextField();

            JPanel ClickPanel = new JPanel();
            JLabel ClickOnrevealLabel = new JLabel();
            JCheckBox ClickOnrevealChechBox = new JCheckBox();
            JLabel ClickAfterrevealLabel = new JLabel();
            JCheckBox ClickAfterrevealChechBox = new JCheckBox();

            JPanel MutePanel = new JPanel();
            JLabel MuteLabel = new JLabel();
            JCheckBox MuteCheckBox = new JCheckBox();
            
            JPanel ChordPanel = new JPanel();
            JLabel ChordLabel = new JLabel();
            JCheckBox ChordCheckBox = new JCheckBox();

        public settings(Minesweeper Game) {
                this.Game = Game;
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
                        Game.measure();
                        Game.Reset();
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
                        Game.measure();
                        Game.Reset();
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
                        Game.measure();
                        Game.Reset();
                    }
                });    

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
                SettingsPanel.setLayout(new BoxLayout(SettingsPanel, BoxLayout.Y_AXIS));
                SettingsPanel.setPreferredSize(new Dimension(450,500));
                SettingsPanel.add(SettingsUpPanel);
                SettingsPanel.add(DifficultyPanel);
                SettingsPanel.add(SizePanel);
                SettingsPanel.add(ClickPanel);
                SettingsPanel.add(MutePanel);
                SettingsPanel.add(ChordPanel);
                SettingsPanel.setBackground(Color.black);
                SettingsPanel.setOpaque(true);
                SettingsUpButton.setBorder(BorderFactory.createLineBorder(Color.white, 1));
                SettingsUpButton.setContentAreaFilled(false);
                SettingsUpButton.setBorder(BorderFactory.createEmptyBorder(5,10,10,20));
                SettingsUpButton.setRolloverEnabled(false);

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
                        Game.measure();
                        Game.Reset();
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
                SizePanel.setMaximumSize(new Dimension(450, 30));

                ClickOnrevealLabel.setText("Reveal on click");
                ClickOnrevealLabel.setFont(new Font("Courier New", Font.BOLD, 10));
                ClickOnrevealLabel.setForeground(Color.white);
                ClickPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5));
                ClickPanel.add(ClickOnrevealLabel);
                ClickPanel.setBackground(Color.black);
                ClickPanel.setOpaque(true);
                ClickPanel.add(ClickOnrevealChechBox);
                ClickPanel.setBorder(BorderFactory.createEmptyBorder(5,20,0,0));
                ClickPanel.setMaximumSize(new Dimension(450, 35));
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

                MuteLabel.setText("Mute ingame sound");
                MuteLabel.setFont(new Font("Courier new", Font.BOLD, 10));
                MuteLabel.setForeground(Color.white);
                MuteCheckBox.setBackground(Color.black);
                MuteCheckBox.addActionListener(e -> {
                    if (MuteCheckBox.isSelected() == true) {
                        Game.mute = true;
                    }else {
                        Game.mute = false;
                    }
                });
                MutePanel.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5));
                MutePanel.setBorder(BorderFactory.createEmptyBorder(5,20,0,0));
                MutePanel.setMaximumSize(new Dimension(450, 30));
                MutePanel.setBackground(Color.BLACK);
                MutePanel.add(MuteLabel);
                MutePanel.add(MuteCheckBox);
                
                ChordLabel.setText("Chording");
                ChordLabel.setFont(new Font("Courier new", Font.BOLD, 10));
                ChordLabel.setForeground(Color.white);
                ChordCheckBox.setBackground(Color.black);
                ChordCheckBox.setSelected(true);
                ChordCheckBox.addActionListener(e -> {
                    if (ChordCheckBox.isSelected() == true) {
                        Game.chord = true;
                    }else {
                        Game.chord = false;
                    }
                });
                ChordPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5));
                ChordPanel.setBorder(BorderFactory.createEmptyBorder(5,20,0,0));
                ChordPanel.setMaximumSize(new Dimension(450, 30));
                ChordPanel.setBackground(Color.BLACK);
                ChordPanel.add(ChordLabel);
                ChordPanel.add(ChordCheckBox);


                SettingsFrame.add(SettingsPanel);
                SettingsFrame.setUndecorated(true);
                SettingsFrame.getContentPane().setBackground(Color.BLACK);
                SettingsFrame.pack();
                
    }
            public void SetLocation() {
            if (SettingsFrame.isVisible() == false) {
                SettingsFrame.setLocation(100,100); 
                SettingsFrame.setVisible(true);
            }else {
                SettingsFrame.setVisible(false);
            }
        }
}
