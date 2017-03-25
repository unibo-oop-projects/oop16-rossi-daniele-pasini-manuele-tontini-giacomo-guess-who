package view;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import javax.imageio.ImageIO;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;

import net.miginfocom.swing.MigLayout;

public class View {
    private static final String TITLE = "Guess Who?";
    private static final double UTILITYPAN_WIDTHPROP = 0.209;
    private static final double UTILITYIMG_WIDTHPROP = 0.17;
    private static final int GRID_WIDTH = 6;
    private static final int DEFAULT_GRID_HEIGHT = 4;
    private static final String IMAGE_PATH = "resources/images/";
    private static final int HGAP = 4;
    private static final int VGAP = 4;

    private final MyFrame frame = new MyFrame(TITLE, new MigLayout());
    private final JPanel charactersPanel = new JPanel(new GridLayout(getOptimalGridHeight(),GRID_WIDTH, HGAP, VGAP));
    private final JPanel questionsPanel = new JPanel(new GridBagLayout());
    private final JPanel utilityPanel = new JPanel();
    private final Map<JButton, String> charactersButtons = new HashMap<>();
    private final File directory = new File(IMAGE_PATH + "pack1/");
    private final MyLabel playerCharcater = new MyLabel(Optional.of("Il tuo personaggio:"),
            new ImageIcon(IMAGE_PATH + "AnonymousCharacter.png"));
    private final JComboBox<String> questionsCmb = new JComboBox<>();
    private final MyLabel logo = new MyLabel(Optional.empty(), new ImageIcon(IMAGE_PATH + "logo.png"));
    private final JScrollPane gridContainer = new JScrollPane(charactersPanel);

    public View() {
        int utilityPanelWidth = (int) (frame.getSize().getWidth() * UTILITYPAN_WIDTHPROP);
        int utilityPanelImageWidth = (int) (frame.getSize().getWidth() * UTILITYIMG_WIDTHPROP);
        int questionsPanelHeight = (int) frame.getSize().getHeight() * 1 / 10;
        gridContainer.setPreferredSize(
                new Dimension((frame.getWidth() - utilityPanelWidth), (frame.getHeight() - questionsPanelHeight)));
        logo.setMaximumSize(new Dimension(utilityPanelImageWidth, (int) (frame.getSize().getHeight() * 0.15)));
        playerCharcater
                .setMaximumSize(new Dimension(utilityPanelImageWidth, (int) (frame.getSize().getHeight() * 0.30)));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        playerCharcater.setAlignmentX(Component.CENTER_ALIGNMENT);
        utilityPanel.setLayout(new BoxLayout(utilityPanel, BoxLayout.Y_AXIS));
        logo.setIcon(new ImageIcon(IMAGE_PATH + "logo.png"));
        for (File file : directory.listFiles()) {
            final MyButton btn = new MyButton(file.getPath(), gridContainer.getPreferredSize(), GRID_WIDTH,
                    DEFAULT_GRID_HEIGHT);
            charactersButtons.put(btn, file.getName());
            charactersPanel.add(btn);
        }
        ActionListener possibleAICharacter = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JButton jb = (JButton) e.getSource();
                String characterName = charactersButtons.get(jb).substring(0, charactersButtons.get(jb).length() - 4);
                int res = JOptionPane.showConfirmDialog(frame,
                        "Pensi che " + characterName + " sia il personaggio dell'avversario?", "titolo",
                        JOptionPane.YES_NO_OPTION);
                if (res == 0) {
                    JOptionPane.showMessageDialog(frame, "la risposta è si");
                }

            }
        };
        ActionListener selectCharacter = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JButton jb = (JButton) e.getSource();
                String characterName = charactersButtons.get(jb).substring(0, charactersButtons.get(jb).length() - 4);
                int res = JOptionPane.showConfirmDialog(frame,
                        "Vuoi utilizzare " + characterName + " come personaggio per la partita?", "titolo",
                        JOptionPane.YES_NO_OPTION);
                if (res == 0) {
                    BufferedImage img;
                    ImageIcon icon;
                    try {
                        img = ImageIO.read(new File(IMAGE_PATH + "pack1/" + charactersButtons.get(jb)));
                        icon = new ImageIcon(img);
                        playerCharcater.setIcon(icon);
                        charactersButtons.keySet().forEach(a -> a.removeActionListener(this));
                        charactersButtons.keySet().forEach(f -> f.addActionListener(possibleAICharacter));
                    } catch (IOException e1) {
                        e1.printStackTrace();
                    }

                }
            }
        };
        charactersButtons.keySet().forEach(e -> e.addActionListener(selectCharacter));
        utilityPanel.add(logo);
        utilityPanel.add(Box.createRigidArea(new Dimension(0, 100)));
        utilityPanel.add(playerCharcater);
        questionsPanel.add(questionsCmb);
        frame.getMainPanel().add(gridContainer, "wrap,grow,push");
        frame.getMainPanel().add(utilityPanel, "dock east,width ::" + utilityPanelWidth);
        frame.getMainPanel().add(questionsPanel, "dock south,height :" + questionsPanelHeight + ":");
        frame.pack();
        frame.setVisible(true);
    }

    public static void main(String[] s) {
        new View();
    }

    private int getOptimalGridHeight() {
        return 4;
    }
}
