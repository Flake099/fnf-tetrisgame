
package fnf.tet;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

final class displayframe {

    private JFrame frame;
    private gamefunction game;
    private Gameboard gameboardpanel;
    private nextpanel nextqueuepanel;

    private JLabel linesLabel, speedLabel, scoreLabel, penaltyLabel;
    private Timer gravityTimer;

    private displayframe() {}

    public static void launch() {
        SwingUtilities.invokeLater(() -> new displayframe().createWindow());
    }

    private void createWindow() {

        game = new gamefunction();
        gameboardpanel = new Gameboard(game);
        nextqueuepanel = new nextpanel(game);

        frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1980, 1080);
        frame.setResizable(true);
        frame.setContentPane(createMainPanel());
        frame.setLocationRelativeTo(null);

        gravityTimer = new Timer(game.getDroptime(), new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                game.down();
                updateScreen();

            }
        });

        installControls();

        frame.setVisible(true);

        game.start();
        gravityTimer.start();
        updateScreen();

        Timer displayTimer = new Timer(100, new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                updateLabels();
            }

        });

        displayTimer.start();
    }

    private JPanel createMainPanel() {

        JPanel mainpanel = new JPanel(new BorderLayout(30, 0));
        mainpanel.setBackground(Color.BLACK);
        mainpanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel queuepanel = new JPanel();
        queuepanel.setBackground(Color.GRAY);
        queuepanel.setPreferredSize(new Dimension(200, gamefunction.HEIGHT));
        queuepanel.setLayout(new BoxLayout(queuepanel, BoxLayout.Y_AXIS));

        JLabel nextTitle = new JLabel("NEXT");
        styleHeading(nextTitle, 25);

        queuepanel.add(nextTitle);
        queuepanel.add(Box.createVerticalStrut(15));
        queuepanel.add(nextqueuepanel);

        JPanel gameboard = new JPanel(new GridBagLayout());
        gameboard.setBackground(Color.BLACK);
        gameboard.add(gameboardpanel);
        
        JPanel controlpanel = new JPanel();
        controlpanel.setBackground(Color.GRAY);
        controlpanel.setPreferredSize(new Dimension(220, gamefunction.HEIGHT));
        controlpanel.setLayout(new BoxLayout(controlpanel, BoxLayout.Y_AXIS));

        linesLabel = createInfoLabel();
        speedLabel = createInfoLabel();
        scoreLabel = createInfoLabel();
        penaltyLabel = createInfoLabel();

        controlpanel.add(linesLabel);
        controlpanel.add(speedLabel);
        controlpanel.add(scoreLabel);
        controlpanel.add(penaltyLabel);

        controlpanel.add(Box.createVerticalStrut(670));

        JLabel controls = new JLabel(
            "<html>"
            + "CONTROLS<br><br>" +
            "← and → = Move<br>" +
            "Z = Rotate<br>" +
            "Down = Drop Light<br>" +
            "Space = Drop Heavy<br>" +
            "Enter = Restart"
            + " </html>"
        );

        controls.setForeground(Color.LIGHT_GRAY);
        controls.setFont(new Font("Times New Roman", Font.BOLD, 20));
        controlpanel.add(controls);

        controlpanel.add(Box.createVerticalStrut(20));

       
        mainpanel.add(queuepanel, BorderLayout.WEST);
        mainpanel.add(gameboard, BorderLayout.CENTER);
        mainpanel.add(controlpanel, BorderLayout.EAST);

        return mainpanel;
    }

    private void installControls() {

        InputMap input = gameboardpanel.getInputMap(
            JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        ActionMap actions = gameboardpanel.getActionMap();

        bindKey(input, actions, "left", KeyEvent.VK_LEFT, () -> game.left());
        bindKey(input, actions, "right", KeyEvent.VK_RIGHT, () -> game.right());
        bindKey(input, actions, "down", KeyEvent.VK_DOWN, () -> game.down());
        bindKey(input, actions, "rotate", KeyEvent.VK_Z, () -> game.rotated());
        bindKey(input, actions, "drop", KeyEvent.VK_SPACE, () -> game.drop());
        bindKey(input, actions, "start", KeyEvent.VK_ENTER, () -> game.start());
    }

    private void bindKey(InputMap input, ActionMap actions,
                         String name, int key, Runnable action) {

        input.put(KeyStroke.getKeyStroke(key, 0), name);

        actions.put(name, new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                action.run();
                updateScreen();
            }
        });
    }

    private void updateScreen() {

        gravityTimer.setDelay(game.getDroptime());

        if (game.GotisRunning()) {
            if (!gravityTimer.isRunning())
                gravityTimer.start();
        } else {
            gravityTimer.stop();
        }

        gameboardpanel.repaint();
        nextqueuepanel.repaint();
        updateLabels();
    }

    private void updateLabels() {

        linesLabel.setText("Lines: " + game.getLines());
        speedLabel.setText(String.format("Speed: %.1fx", game.getspeed()));
        scoreLabel.setText("Score: " + game.getScore());

        long now = System.currentTimeMillis();

        long rotation = game.GetRotateLocktill() - now;
        long invisible = game.Getinvisbletill() - now;
        long invert = game.Getinvertcontroltill() - now;
     	
     	
      

        if (rotation > 0) {
            penaltyLabel.setText("Rotate locked: " + ((rotation + 999) / 1000) + "s");
        }
        else if (invisible > 0) {
            penaltyLabel.setText("Board hidden: " + ((invisible + 999) / 1000) + "s");
        }
        else if (invert > 0) {
        	penaltyLabel.setText("Controls inverted " + ((invert + 999) / 1000) + "s");
        }
       
        else if (now < game.GetRVuntill()) {
            penaltyLabel.setText(game.GetRv());
        }
        else {
            penaltyLabel.setText("Random penalty / 5 lines");
        }
    }

  
    private void styleHeading(JLabel label, int size) {
        label.setForeground(Color.WHITE);
        label.setFont(new Font("TimesNewRoman", Font.BOLD, size));
    }

    private JLabel createInfoLabel() {

        JLabel label = new JLabel();
        label.setForeground(Color.WHITE);
        label.setFont(new Font("TimesNewRoman", Font.PLAIN, 12));
        

        return label;
    }
}
