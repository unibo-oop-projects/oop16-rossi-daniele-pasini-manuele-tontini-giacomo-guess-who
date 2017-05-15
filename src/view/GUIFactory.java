package view;

import java.awt.LayoutManager;
import java.util.Optional;

import javax.swing.JComponent;
import javax.swing.JPanel;

public interface GUIFactory {

    JPanel createPanel(Optional<LayoutManager> layout);

    JComponent createButton(String text);

    JComponent createLabel(String text);

}
