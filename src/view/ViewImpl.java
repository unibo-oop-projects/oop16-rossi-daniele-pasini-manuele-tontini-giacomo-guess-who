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
import java.util.stream.Collectors;

import javax.imageio.ImageIO;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

import controller.Controller;
import controller.ControllerImpl;
import model.Character;
import model.Question;
import net.miginfocom.swing.MigLayout;

public class ViewImpl implements View {
    private static final String TITLE = "Guess Who?";
    private static final double UTILITYPAN_WIDTHPROP = 0.209;
    private static final double UTILITYIMG_WIDTHPROP = 0.17;
    private static final double QUESTIONPAN_HEIGHTPROP = 0.1;
    private static final int GRID_WIDTH = 6;
    private static final int DEFAULT_GRID_HEIGHT = 4;
    private static final String IMAGE_PATH = "resources/images/";
    private static final int GRID_HGAP = 4;
    private static final int GRID_VGAP = 4;

    private final MyFrame frame;
    private final JPanel charactersPanel;
    private final JPanel questionsPanel;
    private final JPanel utilityPanel;
    private final Map<MyButton, Character> buttonToCharacter;
    private final Map<Character, MyButton> characterToButton;
    private final Map<String, Question> textToQuestion;
    private final MyLabel playerCharcater;
    private final JComboBox<String> questionsCmb;
    private final MyLabel logo;
    private final JScrollPane gridContainer;
    private final Controller controller;
    private final JButton jbtnAsk = new JButton("Chiedi");

    public ViewImpl(final Controller observer) {
        this.controller = observer;
        this.frame = new MyFrame(TITLE, new MigLayout());
        this.charactersPanel = new JPanel(new GridLayout(getOptimalGridHeight(), GRID_WIDTH, GRID_HGAP, GRID_VGAP));
        this.questionsPanel = new JPanel(new GridBagLayout());
        this.utilityPanel = new JPanel();
        this.playerCharcater = new MyLabel(Optional.of("Il tuo personaggio:"),
                new ImageIcon(IMAGE_PATH + "AnonymousCharacter.png"));
        this.questionsCmb = new JComboBox<>();
        this.logo = new MyLabel(Optional.empty(), new ImageIcon(IMAGE_PATH + "logo1.png"));
        this.gridContainer = new JScrollPane(charactersPanel);
        this.buttonToCharacter = new HashMap<>();
        this.characterToButton = new HashMap<>();
        this.textToQuestion = new HashMap<>();
    }

    @Override
    public void showView() {
        int utilityPanelWidth = (int) (frame.getSize().getWidth() * UTILITYPAN_WIDTHPROP);
        int utilityPanelImageWidth = (int) (frame.getSize().getWidth() * UTILITYIMG_WIDTHPROP);
        int questionsPanelHeight = (int) (frame.getSize().getHeight() * QUESTIONPAN_HEIGHTPROP);
        gridContainer.setPreferredSize(
                new Dimension((frame.getWidth() - utilityPanelWidth), (frame.getHeight() - questionsPanelHeight)));
        logo.setMaximumSize(new Dimension(utilityPanelImageWidth, (int) (frame.getSize().getHeight() * 0.15)));
        playerCharcater
                .setMaximumSize(new Dimension(utilityPanelImageWidth, (int) (frame.getSize().getHeight() * 0.30)));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        playerCharcater.setAlignmentX(Component.CENTER_ALIGNMENT);
        utilityPanel.setLayout(new BoxLayout(utilityPanel, BoxLayout.Y_AXIS));

        controller.getHumanCharactersLeft().keySet().forEach(a -> {
            final MyButton btn = new MyButton(a.getPic(), gridContainer.getPreferredSize(), GRID_WIDTH,
                    DEFAULT_GRID_HEIGHT);
            buttonToCharacter.put(btn, a);
            characterToButton.put(a, btn);
            charactersPanel.add(btn);
        });
        ActionListener possibleAICharacter = new ActionListener() {
            public void actionPerformed(final ActionEvent e) {
                JButton jb = (JButton) e.getSource();
                String characterName = buttonToCharacter.get(jb).getName();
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
                String characterName = buttonToCharacter.get(jb).getName();
                int res = JOptionPane.showConfirmDialog(frame,
                        "Vuoi utilizzare " + characterName + " come personaggio per la partita?", "titolo",
                        JOptionPane.YES_NO_OPTION);
                if (res == 0) {
                    playerCharcater.setIcon(buttonToCharacter.get(jb).getPic());
                    buttonToCharacter.keySet().forEach(a -> a.removeActionListener(this));
                    buttonToCharacter.keySet().forEach(f -> f.addActionListener(possibleAICharacter));
                    questionsPanel.add(questionsCmb);
                    questionsPanel.add(Box.createRigidArea(new Dimension(50, 0)));
                    questionsPanel.add(jbtnAsk);
                    frame.getMainPanel().revalidate();
                    frame.getMainPanel().repaint();
                    controller.setHumanCharacter(buttonToCharacter.get(jb));
                }
            }
        };
        jbtnAsk.addActionListener(a -> {
            controller.askQuestion(textToQuestion.get(questionsCmb.getSelectedItem().toString()));
        });

        buttonToCharacter.keySet().forEach(e -> e.addActionListener(selectCharacter));
        controller.getAvailableQuestions().forEach(a -> {
            questionsCmb.addItem(a.getText());
            textToQuestion.put(a.getText(), a);
        });
        utilityPanel.add(logo);
        utilityPanel.add(Box.createRigidArea(new Dimension(0, 100)));
        utilityPanel.add(playerCharcater);
        frame.getMainPanel().add(gridContainer, "wrap,grow,push");
        frame.getMainPanel().add(utilityPanel, "dock east,width ::" + utilityPanelWidth);
        frame.getMainPanel().add(questionsPanel, "dock south,height :" + questionsPanelHeight + ":");
        frame.pack();
        frame.setVisible(true);
    }

    @Override
    public void showWinMessage(final String message, final ImageIcon aiCharacter) {
        JDialog jdMessage = new JDialog();
        JLabel lblMessage = new JLabel();
        JButton jbClose = new JButton("ok");
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        lblMessage.setAlignmentX(Component.CENTER_ALIGNMENT);
        jbClose.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblMessage.setText(message);
        lblMessage.setIconTextGap(15);
        lblMessage.setIcon(aiCharacter);
        lblMessage.setHorizontalTextPosition(JLabel.CENTER);
        lblMessage.setVerticalTextPosition(JLabel.TOP);
        jdMessage.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        jdMessage.setTitle("Titolo");
        jdMessage.setLocation((frame.getWidth() - jdMessage.getWidth()) / 2,
                (frame.getHeight() - jdMessage.getHeight()) / 2);
        jbClose.addActionListener(e -> {
            jdMessage.setVisible(false);
            jdMessage.dispose();
        });
        contentPanel.add(lblMessage);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        contentPanel.add(jbClose);
        jdMessage.add(contentPanel);
        jdMessage.pack();
        jdMessage.setVisible(true);
    }

    @Override
    public void showQuestion(final Question question) {
        int res = JOptionPane.showConfirmDialog(frame, question.getText(), "titolo", JOptionPane.YES_NO_OPTION);
        boolean response = res == 0 ? true : false;
        controller.humanAnswered(question, response);

    }

    @Override
    public void showMessage(final String message) {
        JOptionPane.showMessageDialog(frame, message);
    }

    @Override
    public void rePaint() {
       controller.getHumanCharactersLeft().entrySet().forEach(x -> {
            if (!x.getValue()) {
                characterToButton.get(x.getKey()).addOverlayImage(new ImageIcon(IMAGE_PATH + "cross.png"));
            }
        });
       frame.getMainPanel().revalidate();
       frame.getMainPanel().repaint();
    }
    private int getOptimalGridHeight() {
        return controller.getHumanCharactersLeft().size() / GRID_WIDTH;
    }

}
