package view;

import java.awt.Color;
import java.awt.Component;
import java.awt.LayoutManager;
import java.awt.event.MouseAdapter;
import java.util.Optional;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

public final class GUIFactoryImpl implements GUIFactory {

    @Override
    public JPanel createPanel(Optional<LayoutManager> layout) {
        final JPanel panel;
        if (layout.isPresent()) {
            panel = new JPanel(layout.get());
        } else {
            panel = new JPanel();
        }
        panel.setOpaque(false);
        return panel;
    }

    @Override
    public JComponent createButton(String text) {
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

    @Override
    public JComponent createLabel(String text) {
        final JLabel lbl = new JLabel(text);
        lbl.setFont(utilities.FontManager.getFont());
        lbl.setForeground(Color.WHITE);
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        return lbl;

    }

}
