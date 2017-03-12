package view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.NetworkInterface;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.imageio.ImageIO;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import model.AI;

public class View {
    // tutorial: https://www.youtube.com/watch?v=Db3cC5iPrOM
    private static final String TITLE = "Guess Who?";
    private static final int GRID_WIDTH = 4;
    private static final int GRID_HEIGTH = 6;
    private static final String IMAGE_PATH = "resources/images";
    private static final int HGAP = 4;
    private static final int VGAP = 4;
    private static final double PROP_SOUTH_PAN_HEIGHT = 0.1;
    private static final double PROP_EAST_PAN_WIDTH = 0.2;
    private static final double PROP_CENTER_PANEL_HEIGHT = 0.9;
    private static final double PROP_CENTER_SOUTH_PAN_WIDTH = 0.16;

    final MyFrame frame = new MyFrame(TITLE, new BorderLayout());
    private final JPanel charactersPanel = new JPanel(new GridLayout(GRID_WIDTH, GRID_HEIGTH, HGAP, VGAP));
    private final JPanel questionsPanel = new JPanel(new GridBagLayout());
    private final JPanel utilityPanel = new JPanel();
    private final JComboBox<String> questionsCmb = new JComboBox<>();
    private final MyLabel aiCharacter=new MyLabel("Personaggio Avversario:",new ImageIcon(IMAGE_PATH+"/AnonymousCharacter.png"));
    private final MyLabel playerCharacter=new MyLabel("Tuo Personaggio:",new ImageIcon(IMAGE_PATH+"/AnonymousCharacter.png"));
    private final MyLabel logo=new MyLabel("",new ImageIcon(IMAGE_PATH+"/logo.png"));
    private final Map<MyButton, String> charactersButtons = new HashMap<>();
    private final File directory = new File(IMAGE_PATH+"/pack1");
  

    public View() {
        charactersPanel.setPreferredSize(new Dimension((int) (frame.getSize().getWidth() * PROP_CENTER_SOUTH_PAN_WIDTH),
                (int) (frame.getSize().getHeight() * PROP_CENTER_PANEL_HEIGHT)));
        questionsPanel.setPreferredSize(new Dimension((int) (frame.getSize().getWidth() * PROP_CENTER_SOUTH_PAN_WIDTH),
                (int) (frame.getSize().getHeight() * PROP_SOUTH_PAN_HEIGHT)));
        utilityPanel.setPreferredSize(new Dimension((int) (frame.getSize().getWidth() * PROP_EAST_PAN_WIDTH),
                (int) frame.getSize().getHeight()));
        utilityPanel.setLayout(new BoxLayout(utilityPanel, BoxLayout.Y_AXIS));
        for (File file : directory.listFiles()) {
            final MyButton btn = new MyButton(file.getPath());
            charactersButtons.put(btn, file.getName());
            charactersPanel.add(btn);
        }
        charactersButtons.keySet().forEach(jb -> jb.addActionListener(e -> {
            String characterName = charactersButtons.get(jb).substring(0, charactersButtons.get(jb).length() - 4);
            int res = JOptionPane.showConfirmDialog(frame,
                    "Vuoi utilizzare " + characterName + " come personaggio per la partita?", "titolo",
                    JOptionPane.YES_NO_OPTION);
            if (res == 0) {
                playerCharacter.setIcon(new ImageIcon(jb.getImage()));
            }
        }));
        //logo.setIcon(new ImageIcon(IMAGE_PATH+"/logo.png"));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        //playerCharacter.setIcon(new ImageIcon(IMAGE_PATH+"/AnonymousCharacter.png"));
        playerCharacter.setAlignmentX(Component.CENTER_ALIGNMENT);
       // aiCharacter.setIcon(new ImageIcon(IMAGE_PATH+"/AnonymousCharacter.png"));
        aiCharacter.setAlignmentX(Component.CENTER_ALIGNMENT);
        utilityPanel.add(logo);
        utilityPanel.add(Box.createRigidArea(new Dimension(0,50)));
        utilityPanel.add(playerCharacter);
        utilityPanel.add(Box.createRigidArea(new Dimension(0,50)));
        utilityPanel.add(aiCharacter);
        questionsPanel.add(questionsCmb);
        frame.getMainPanel().add(charactersPanel, BorderLayout.CENTER);
        frame.getMainPanel().add(utilityPanel, BorderLayout.EAST);
        frame.getMainPanel().add(questionsPanel, BorderLayout.SOUTH);
        frame.pack();
        frame.setVisible(true);
    }

    public static void main(String[] s) {
        new View();
    }

}