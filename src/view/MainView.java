package view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import controller.Controller;
import utilities.Audio;
import utilities.ResourceLoader;
import utilities.Audio.Song;

/***/
public class MainView {
    private static final String TITLE = "Guess Who?";
    private static final int VGAP = 35;
    private final MyFrame frame;
    private final JPanel contentPane;
    private final MyLabel logo;
    private final JComboBox<String> cmbSelectPack;
    private final JLabel jlbl;
    private final JButton btn;
    private final Rectangle screen;

    /**
     * @param observer
     * 
     * @return
     */
    public MainView(final Controller observer) {
        frame = new MyFrame(TITLE, new ImageIcon(ResourceLoader.loadImage("/images/Background.png")),
                new BorderLayout());
        logo = new MyLabel(new ImageIcon(ResourceLoader.loadImage("/images/logo.png")));
        btn = new JButton("Avvia");
        jlbl = new JLabel("Scegli il pacco di personaggi che vuoi utilizzare:");
        this.screen = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        cmbSelectPack = new JComboBox<>();
        jlbl.setAlignmentX(Component.RIGHT_ALIGNMENT);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPane = new JPanel();
        contentPane.setLayout(new BoxLayout(contentPane, BoxLayout.Y_AXIS));
        observer.getPackList().forEach(a -> {
            cmbSelectPack.addItem(a);
        });
        btn.addActionListener(e -> {
            Audio.playSound(Song.BUTTON_CLICK, false);
            observer.loadPack(cmbSelectPack.getSelectedItem().toString());
            frame.dispose();
            Audio.playSound(Song.BACKGROUND, true);
        });
        contentPane.add(logo);
        contentPane.add(Box.createRigidArea(new Dimension(0, VGAP)));
        contentPane.add(jlbl);
        contentPane.add(cmbSelectPack);
        contentPane.add(Box.createRigidArea(new Dimension(0, VGAP)));
        contentPane.add(btn);
        contentPane.add(Box.createRigidArea(new Dimension(0, VGAP)));
        frame.getMainPanel().add(contentPane, BorderLayout.CENTER);
        frame.pack();
        frame.setLocation((int) (screen.width - frame.getWidth()) / 2, (int) (screen.height - frame.getHeight()) / 2);
        frame.setVisible(true);
    }
}
