package view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.util.Optional;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import controller.Controller;
import utilities.Audio;
import utilities.ResourceLoader;
import utilities.Audio.Song;
import utilities.ScreenResolution;

/***/
public class MainView {
    private static final String TITLE = "Guess Who?";
    private static final int VGAP = 35;

    /**
     * Represents the main view. Defines the methods for starting the game.
     * 
     * @param observer
     *            The controller
     * 
     */
    public MainView(final Controller observer) {
        MyFrame frame;
        JPanel contentPane;
        MyLabel logo;
        JComboBox<String> cmbSelectPack;
        JLabel jlbl;
        JButton btn;
        frame = new MyFrame(TITLE, Optional.empty(), new BorderLayout());
        logo = new MyLabel(new ImageIcon(ResourceLoader.loadImage("/images/logo.png")));
        btn = new JButton("Avvia");
        jlbl = new JLabel("Scegli il pacco di personaggi che vuoi utilizzare:");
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
            frame.dispose();
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                    observer.loadPack(cmbSelectPack.getSelectedItem().toString());
                }
            });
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
        frame.setLocation((ScreenResolution.getScreenWidth() - frame.getWidth()) / 2,
                (ScreenResolution.getScreenHeight() - frame.getHeight()) / 2);
        frame.setVisible(true);
    }
}
