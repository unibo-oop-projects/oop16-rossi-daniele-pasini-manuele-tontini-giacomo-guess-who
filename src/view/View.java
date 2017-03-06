package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;


public class View {
    // tutorial: https://www.youtube.com/watch?v=Db3cC5iPrOM
    private static final String TITLE = "Guess Who?";
    private static final int GRID_WIDTH = 4;
    private static final int GRID_HEIGTH = 6;
    private static final String IMAGE_PATH = "resources/images/pack1";
    private static final int HGAP = 4;
    private static final int VGAP = 4;

    final MyFrame frame = new MyFrame(TITLE, new BorderLayout());
    private final JPanel charactersPanel = new JPanel();
    private final JPanel questionsPanel = new JPanel(new GridBagLayout());
    private final JPanel utilityPanel = new JPanel(new GridBagLayout());
    private final JComboBox<String> questionsCmb = new JComboBox<>();
    private final JLabel playerCharcater = new JLabel();

    private final Map<MyButton, String> charactersButtons = new HashMap<>();
    private final File directory = new File(IMAGE_PATH);

    public View() {
        //definire costanti moltiplicative static
        charactersPanel.setPreferredSize(
                new Dimension((int) frame.getSize().getWidth() * 10 / 12, (int) frame.getSize().getHeight() * 9 / 10));
        questionsPanel.setPreferredSize(
                new Dimension((int) frame.getSize().getWidth() * 10 / 12, (int) frame.getSize().getHeight() * 1 / 10));
        utilityPanel.setPreferredSize(
                new Dimension((int) frame.getSize().getWidth() * 2 / 12, (int) frame.getSize().getHeight()));
        charactersPanel.setLayout(new GridLayout(GRID_WIDTH, GRID_HEIGTH, HGAP, VGAP));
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
                    playerCharcater.setIcon(new ImageIcon(jb.getImage()));
            }
        }));
        utilityPanel.add(playerCharcater);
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