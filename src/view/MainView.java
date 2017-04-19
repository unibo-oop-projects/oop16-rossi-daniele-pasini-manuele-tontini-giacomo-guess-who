package view;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;

import controller.Controller;

/***/
public class MainView {
    private static final String TITLE = "Guess Who?";
    private final MyFrame frame;
    private final JPanel contentPane;
    private final JComboBox<String> cmbSelectPack;
    private final JButton btn;

    /**
     * @param observer 
     * 
     * @return
     */
    public MainView(final Controller observer) {
        frame = new MyFrame(TITLE, new BorderLayout());
        btn = new JButton("Avvia");
        cmbSelectPack = new JComboBox<>();
        contentPane = new JPanel();
        observer.getPackList().forEach(a -> {
            cmbSelectPack.addItem(a);
        });
        btn.addActionListener(e -> {
            observer.choosePack(cmbSelectPack.getSelectedItem().toString());
        });
        contentPane.add(btn);
        contentPane.add(cmbSelectPack);
        frame.getMainPanel().add(contentPane, BorderLayout.CENTER);
        frame.pack();
        frame.setVisible(true);
    }
}
