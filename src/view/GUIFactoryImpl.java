package view;

import java.awt.Color;
import java.awt.Component;
import java.awt.LayoutManager;
import java.awt.event.MouseAdapter;
import java.util.Optional;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Static Factory Pattern to create Component.
 *
 */
public final class GUIFactoryImpl {

    private GUIFactoryImpl() {
    }

    public static JPanel createPanel(Optional<LayoutManager> layout) {
        final JPanel panel;
        if (layout.isPresent()) {
            panel = new JPanel(layout.get());
        } else {
            panel = new JPanel();
        }
        panel.setOpaque(false);
        return panel;
    }

    public static JButton createButton(String text) {
        final JButton btn = new JButton(text);
        btn.setBorderPainted(false);
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setFont(utilities.FontManager.getFont());
        btn.setForeground(Color.WHITE);
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(final java.awt.event.MouseEvent evt) {
                btn.setForeground(Color.BLACK);
            }

            public void mouseExited(final java.awt.event.MouseEvent evt) {
                btn.setForeground(Color.WHITE);
            }
        });
        return btn;
    }

    public static JLabel createLabel(String text) {
        final JLabel lbl = new JLabel(text);
        lbl.setFont(utilities.FontManager.getFont());
        lbl.setForeground(Color.WHITE);
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        return lbl;

    }

}
