package view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GraphicsEnvironment;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;
import javax.swing.border.EmptyBorder;

import controller.Controller;
import model.Character;
import model.Question;
import utilities.ResourceLoader;

/**
 * Definisce i metodi per mostrare gli stati del gioco ed interagire con
 * l'utente.
 *
 */
public class ViewImpl implements View {
    private static final String TITLE = "Guess Who?";
    private static final double UTILITYPAN_WIDTHPROP = 0.24;
    private static final double UTILITYIMG_WIDTHPROP = 0.30;
    private static final double UTILITYCOMP_HEIGHTPROP = 0.25;
    private static final double UTILITYSPACE_HEIGHTPROP = 0.050;
    private static final double LOGO_HEIGHTPROP = 0.15;
    private static final double QUESTIONPAN_WSPACEPROP = 0.05;
    private static final double QUESTIONPAN_HEIGHTPROP = 0.12;
    private static final int BTN_DIM = 65;
    private static final int GRID_WIDTH = 6;
    private static final int DEFAULT_GRID_HEIGHT = 4;
    private static final String IMAGE_PATH = "/images/";
    private static final int BL_RGAP = 20;
    private static final int BL_LGAP = 16;
    private static final int GRID_HGAP = 4;
    private static final int GRID_VGAP = 4;
    private static final int ICON_TEXT_GAP = 15;
    private static final int DIALOG_HEIGHT_GAP = 25;

    private final MyFrame frame;
    private final JPanel charactersPanel;
    private final JPanel questionsPanel;
    private final JPanel utilityPanel;
    private final Map<CharacterButton, Character> buttonToCharacter;
    private final Map<Character, CharacterButton> characterToButton;
    private final Map<Character, MyLabel> aiCharacterToLabel;
    private final Map<String, Question> textToQuestion;
    private final MyLabel playerCharcater;
    private final JComboBox<String> questionsCmb;
    private final MyLabel logo;
    private final JScrollPane gridContainer;
    private final Controller controller;
    private final JButton jbtnAsk;
    private final JPanel aiCharactersLeft;
    private final Rectangle screen;

    /**
     * @param observer
     *            istanza del controller
     */
    public ViewImpl(final Controller observer) {
        this.controller = observer;
        this.frame = new MyFrame(TITLE,new ImageIcon(ResourceLoader.loadImage(IMAGE_PATH+"Background.png")),new BorderLayout());
        this.charactersPanel = new JPanel(new GridLayout(getOptimalGridHeight(), GRID_WIDTH, GRID_HGAP, GRID_VGAP));
        this.questionsPanel = new JPanel(new GridBagLayout());
        this.utilityPanel = new JPanel();
        utilityPanel.setBorder(new EmptyBorder(0, BL_LGAP, 0, BL_RGAP));
        this.playerCharcater = new MyLabel(new ImageIcon(ResourceLoader.loadImage(IMAGE_PATH + "charactersBackground.png")));
        this.questionsCmb = new JComboBox<>();
        this.logo = new MyLabel(new ImageIcon(ResourceLoader.loadImage(IMAGE_PATH + "logo.png")));
        this.gridContainer = new JScrollPane(charactersPanel);
        this.aiCharactersLeft = new JPanel(new GridLayout(getOptimalGridHeight(), GRID_WIDTH));
        this.buttonToCharacter = new HashMap<>();
        this.characterToButton = new HashMap<>();
        this.textToQuestion = new HashMap<>();
        this.aiCharacterToLabel = new HashMap<>();
        this.jbtnAsk = new JButton();
        this.jbtnAsk.setBorderPainted(false);
        this.jbtnAsk.setOpaque(false);
        this.jbtnAsk.setContentAreaFilled(false);
        this.screen = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        try {
            for (LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
        }
    }

    @Override
    public void showView() {
        int utilityPanelWidth = (int) (frame.getSize().getWidth() * UTILITYPAN_WIDTHPROP);
        int utilityPanelImageWidth = (int) (frame.getSize().getWidth() * UTILITYIMG_WIDTHPROP);
        int questionsPanelHeight = (int) (frame.getSize().getHeight() * QUESTIONPAN_HEIGHTPROP);
        charactersPanel.setPreferredSize(
                new Dimension((frame.getWidth() - utilityPanelWidth), (frame.getHeight() - questionsPanelHeight)));
        questionsPanel.setPreferredSize(new Dimension((frame.getWidth()), questionsPanelHeight));
        utilityPanel.setPreferredSize(new Dimension(utilityPanelWidth, frame.getHeight() - questionsPanelHeight));
        logo.setPreferredSize(
                new Dimension(utilityPanelImageWidth, (int) (frame.getSize().getHeight() * LOGO_HEIGHTPROP)));
        playerCharcater.setPreferredSize(
                new Dimension(utilityPanelImageWidth, (int) (frame.getSize().getHeight() * UTILITYCOMP_HEIGHTPROP)));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        aiCharactersLeft.setMaximumSize(
                new Dimension(utilityPanelImageWidth, (int) (frame.getHeight() * UTILITYCOMP_HEIGHTPROP)));
        aiCharactersLeft.setPreferredSize(
                new Dimension(utilityPanelImageWidth, (int) (frame.getHeight() * UTILITYCOMP_HEIGHTPROP)));
        playerCharcater.setAlignmentX(Component.CENTER_ALIGNMENT);
        utilityPanel.setLayout(new BoxLayout(utilityPanel, BoxLayout.Y_AXIS));
        jbtnAsk.setPreferredSize(new Dimension(BTN_DIM, BTN_DIM));
        ImageScaler.scaleButtonImage(jbtnAsk, new ImageIcon(IMAGE_PATH + "AskButton.png").getImage());
        controller.getHumanCharactersLeft().keySet().forEach(a -> {
            final CharacterButton btn = new CharacterButton(a.getPic(), new ImageIcon(IMAGE_PATH + "cross.png"),
                    charactersPanel.getPreferredSize(), GRID_WIDTH, DEFAULT_GRID_HEIGHT);
            buttonToCharacter.put(btn, a);
            characterToButton.put(a, btn);
            charactersPanel.add(btn);
        });
        ActionListener possibleAICharacter = new ActionListener() {
            public void actionPerformed(final ActionEvent e) {
                JButton jb = (JButton) e.getSource();
                String characterName = buttonToCharacter.get(jb).getName();
                int res = JOptionPane.showConfirmDialog(frame,
                        "Pensi che " + characterName + " sia il personaggio dell'avversario?", "",
                        JOptionPane.YES_NO_OPTION);
                if (res == 0) {
                    controller.tryToGuess(buttonToCharacter.get(jb));
                }

            }
        };

        ActionListener selectCharacter = new ActionListener() {
            public void actionPerformed(final ActionEvent e) {
                JButton jb = (JButton) e.getSource();
                String characterName = buttonToCharacter.get(jb).getName();

                int res = JOptionPane.showConfirmDialog(frame,
                        "Vuoi utilizzare " + characterName + " come personaggio per la partita?", "",
                        JOptionPane.YES_NO_OPTION);
                if (res == 0) {
                    playerCharcater.addOverlayImage(buttonToCharacter.get(jb).getPic());
                    buttonToCharacter.keySet().forEach(a -> a.removeActionListener(this));
                    buttonToCharacter.keySet().forEach(f -> f.addActionListener(possibleAICharacter));
                    questionsPanel.add(questionsCmb);
                    questionsPanel.add(Box.createRigidArea(
                            new Dimension((int) (frame.getSize().getWidth() * QUESTIONPAN_WSPACEPROP), 0)));
                    questionsPanel.add(jbtnAsk);
                    frame.getMainPanel().revalidate();
                    frame.getMainPanel().repaint();
                    SwingUtilities.updateComponentTreeUI(questionsPanel);
                    controller.setHumanCharacter(buttonToCharacter.get(jb));
                }
            }
        };
        jbtnAsk.addActionListener(a -> {
            controller.askQuestion(textToQuestion.get(questionsCmb.getSelectedItem().toString()));
            questionsCmb.removeAllItems();
            controller.getAvailableQuestions().forEach(x -> questionsCmb.addItem(x.getText()));
        });

        buttonToCharacter.keySet().forEach(e -> e.addActionListener(selectCharacter));
        controller.getAvailableQuestions().forEach(a -> {
            questionsCmb.addItem(a.getText());
            textToQuestion.put(a.getText(), a);
        });

        controller.getAICharactersLeft().entrySet().forEach(a -> {
            MyLabel tmp = new MyLabel(new ImageIcon(ResourceLoader.loadImage(IMAGE_PATH + "AnonymousCharacter.png")));
            aiCharacterToLabel.put(a.getKey(), tmp);
            aiCharactersLeft.add(tmp);
        });
        utilityPanel.add(logo);
        utilityPanel.add(Box.createRigidArea(new Dimension(0, (int) (frame.getHeight() * UTILITYSPACE_HEIGHTPROP))));
        utilityPanel.add(playerCharcater);
        utilityPanel.add(Box.createRigidArea(new Dimension(0, (int) (frame.getHeight() * UTILITYSPACE_HEIGHTPROP))));
        utilityPanel.add(aiCharactersLeft);
        utilityPanel.setOpaque(false);
        questionsPanel.setOpaque(false);
        charactersPanel.setOpaque(false);
        gridContainer.setOpaque(false);
        aiCharactersLeft.setOpaque(false);
        frame.getMainPanel().add(gridContainer, BorderLayout.CENTER);
        frame.getMainPanel().add(utilityPanel, BorderLayout.EAST);
        frame.getMainPanel().add(questionsPanel, BorderLayout.SOUTH);
        frame.pack();
        frame.setLocation((int) (screen.width - frame.getWidth()) / 2, (int) (screen.height - frame.getHeight()) / 2);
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
        lblMessage.setIconTextGap(ICON_TEXT_GAP);
        lblMessage.setIcon(aiCharacter);
        lblMessage.setHorizontalTextPosition(JLabel.CENTER);
        lblMessage.setVerticalTextPosition(JLabel.TOP);
        jdMessage.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        jdMessage.setLocation((frame.getWidth() - jdMessage.getWidth()) / 2,
                (frame.getHeight() - jdMessage.getHeight()) / 2);
        jbClose.addActionListener(e -> {
            jdMessage.setVisible(false);
            jdMessage.dispose();
        });
        contentPanel.add(lblMessage);
        contentPanel.add(Box.createRigidArea(new Dimension(0, DIALOG_HEIGHT_GAP)));
        contentPanel.add(jbClose);
        jdMessage.add(contentPanel);
        jdMessage.pack();
        jdMessage.setVisible(true);
    }

    @Override
    public void showQuestion(final Question question) {
        int res;
        do {
            res = JOptionPane.showConfirmDialog(frame, question.getText(), "", JOptionPane.YES_NO_OPTION);
        } while (res == -1);
        boolean response = res == 0 ? true : false;
        controller.humanAnswered(question, response);
        rePaintAiCharacters();

    }

    @Override
    public void showQuestion(final Character character) {
        int res;
        String question = character.getName() + " è il tuo personaggio?";
        do {
            res = JOptionPane.showConfirmDialog(frame, question, "", JOptionPane.YES_NO_OPTION);
        } while (res == -1);
        boolean response = res == 0 ? true : false;
        controller.aiGuessed(character, response);
        rePaintAiCharacters();
    }

    @Override
    public void showMessage(final String message) {
        JOptionPane.showMessageDialog(frame, message);
        rePaintHumanCharacters();
    }

    // @Override
    private void rePaintHumanCharacters() {
        controller.getHumanCharactersLeft().entrySet().forEach(x -> {
            if (!x.getValue()) {
                characterToButton.get(x.getKey()).addOverlayImage();
            }
        });
        frame.getMainPanel().revalidate();
        frame.getMainPanel().repaint();
    }

    // @Override
    private void rePaintAiCharacters() {
        controller.getAICharactersLeft().entrySet().forEach(x -> {
            if (!x.getValue()) {
                aiCharacterToLabel.get(x.getKey()).addOverlayImage(new ImageIcon(ResourceLoader.loadImage(IMAGE_PATH + "cross.png")));
            }
        });
        frame.getMainPanel().revalidate();
        frame.getMainPanel().repaint();
    }

    private int getOptimalGridHeight() {
        return controller.getHumanCharactersLeft().size() / GRID_WIDTH;
    }

}
