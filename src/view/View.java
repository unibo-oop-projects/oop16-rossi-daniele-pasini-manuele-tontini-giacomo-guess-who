package view;

import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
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

import net.miginfocom.swing.MigLayout;

public class View {
    private static final String TITLE = "Guess Who?";
    private static final int GRID_WIDTH = 4;
    private static final int GRID_HEIGTH = 6;
    private static final String IMAGE_PATH = "resources/images/";
    private static final int HGAP = 4;
    private static final int VGAP = 4;

    private final MyFrame frame = new MyFrame(TITLE, new MigLayout());
    private final JPanel charactersPanel = new JPanel(new GridLayout(GRID_WIDTH, GRID_HEIGTH, HGAP, VGAP));
    private final JPanel questionsPanel = new JPanel(new GridBagLayout());
    private final JPanel utilityPanel = new JPanel();
    private final Map<JButton, String> charactersButtons = new HashMap<>();
    private final File directory = new File(IMAGE_PATH + "pack1/");
    private final MyLabel playerCharcater = new MyLabel(Optional.of("Il tuo personaggio:"),
            new ImageIcon(IMAGE_PATH + "AnonymousCharacter.png"));
    private final JComboBox<String> questionsCmb = new JComboBox<>();
    private final MyLabel logo = new MyLabel(Optional.empty(), new ImageIcon(IMAGE_PATH + "logo.png"));
    public View() {
        utilityPanel.setLayout(new BoxLayout(utilityPanel, BoxLayout.Y_AXIS));
        logo.setIcon(new ImageIcon(IMAGE_PATH + "logo.png"));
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
                BufferedImage img;
                ImageIcon icon;
                try {
                    img = ImageIO.read(new File(IMAGE_PATH + "pack1/" + charactersButtons.get(jb)));
                    icon = new ImageIcon(img);
                    playerCharcater.setIcon(icon);
                } catch (IOException e1) {
                    e1.printStackTrace();
                }

            }
        }));
        utilityPanel.add(logo);
        utilityPanel.add(playerCharcater);
        questionsPanel.add(questionsCmb);
        frame.getMainPanel().add(charactersPanel, "wrap,grow,push");
        frame.getMainPanel().add(utilityPanel, "dock east,width ::" + (int) frame.getSize().getWidth() * 2 / 12);
        frame.getMainPanel().add(questionsPanel,
                "dock south,height :" + (int) frame.getSize().getHeight() * 1 / 10 + ":");
        frame.pack();
        frame.setVisible(true);
    }

    public static void main(String[] s) {
        new View();
    }
}
