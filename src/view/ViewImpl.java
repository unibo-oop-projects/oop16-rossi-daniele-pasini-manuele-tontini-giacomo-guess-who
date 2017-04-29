package view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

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
import utilities.Audio;
import utilities.ResourceLoader;
import utilities.ScreenResolution;
import utilities.Audio.Song;

/**
 * 
 * Defines methods to show the game states and interact with the user.
 *
 */
public class ViewImpl implements View {
    private static final String TITLE = "Guess Who?";
    private static final double UTILITYPAN_WIDTHPROP = 0.24;
    private static final double UTILITYIMG_WIDTHPROP = 0.30;
    private static final double UTILITYCOMP_HEIGHTPROP = 0.25;
    private static final double UTILITYSPACE_HEIGHTPROP = 0.020;
    private static final double FONT_PROP = 0.2;
    private static final double LOGO_HEIGHTPROP = 0.15;
    private static final double QUESTIONPAN_WSPACEPROP = 0.03;
    private static final double QUESTIONPAN_HEIGHTPROP = 0.12;
    private static final double BTNASK_PROP = 0.50;
    private static final double BTNAUDIO_PROP = 0.09;
    private static final int GRID_WIDTH = 6;
    private static final int DEFAULT_GRID_HEIGHT = 4;
    private static final String IMAGE_PATH = "/images/";
    private static final String FONT = "/font/DoctorJekyllNF.ttf";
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
    private final ComponentButton jbtnAsk;
    private final ComponentButton jbtnAudio;
    private final JPanel aiCharactersLeft;
    private final int utilityPanelWidth;
    private final int utilityPanelImageWidth;
    private final int questionsPanelHeight;

    /**
     * @param observer
     *            istanza del controller
     */
    public ViewImpl(final Controller observer) {
        this.controller = observer;
        this.frame = new MyFrame(TITLE,
                Optional.of(new ImageIcon(ResourceLoader.loadImage(IMAGE_PATH + "Background.png"))),
                new BorderLayout());
        this.utilityPanelWidth = (int) (frame.getSize().getWidth() * UTILITYPAN_WIDTHPROP);
        this.utilityPanelImageWidth = (int) (frame.getSize().getWidth() * UTILITYIMG_WIDTHPROP);
        this.questionsPanelHeight = (int) (frame.getSize().getHeight() * QUESTIONPAN_HEIGHTPROP);
        this.charactersPanel = new JPanel(new GridLayout(getOptimalGridHeight(), GRID_WIDTH, GRID_HGAP, GRID_VGAP));
        this.questionsPanel = new JPanel(new GridBagLayout());
        this.utilityPanel = new JPanel();
        this.utilityPanel.setBorder(new EmptyBorder(0, BL_LGAP, 0, BL_RGAP));
        this.playerCharcater = new MyLabel(
                new ImageIcon(ResourceLoader.loadImage(IMAGE_PATH + "charactersBackground.png")));
        this.questionsCmb = new JComboBox<>();
        this.logo = new MyLabel(new ImageIcon(ResourceLoader.loadImage(IMAGE_PATH + "logo.png")));
        this.gridContainer = new JScrollPane(charactersPanel);
        this.aiCharactersLeft = new JPanel(new GridLayout(getOptimalGridHeight(), GRID_WIDTH));
        this.buttonToCharacter = new HashMap<>();
        this.characterToButton = new HashMap<>();
        this.textToQuestion = new HashMap<>();
        this.aiCharacterToLabel = new HashMap<>();
        this.jbtnAsk = new ComponentButton(new ImageIcon(ResourceLoader.loadImage(IMAGE_PATH + "AskButton.png")),
                (int) (questionsPanelHeight * BTNASK_PROP), (int) (questionsPanelHeight * BTNASK_PROP));
        this.jbtnAudio = new ComponentButton(new ImageIcon(ResourceLoader.loadImage(IMAGE_PATH + "AudioEnabled.png")),
                (int) (utilityPanelImageWidth * BTNAUDIO_PROP), (int) (utilityPanelImageWidth * BTNAUDIO_PROP));
        this.utilityPanel.setOpaque(false);
        this.questionsPanel.setOpaque(false);
        this.charactersPanel.setOpaque(false);
        this.gridContainer.setBorder(null);
        this.gridContainer.getViewport().setOpaque(false);
        this.gridContainer.setOpaque(false);
        this.aiCharactersLeft.setOpaque(false);
        try {
            for (final LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void showView() {
        setComponentsSize();
        inizializeComponents();
        utilityPanel.add(jbtnAudio);
        utilityPanel.add(Box.createRigidArea(new Dimension(0, (int) (frame.getHeight() * UTILITYSPACE_HEIGHTPROP))));
        utilityPanel.add(logo);
        utilityPanel.add(Box.createRigidArea(new Dimension(0, (int) (frame.getHeight() * UTILITYSPACE_HEIGHTPROP))));
        utilityPanel.add(playerCharcater);
        utilityPanel.add(Box.createRigidArea(new Dimension(0, (int) (frame.getHeight() * UTILITYSPACE_HEIGHTPROP))));
        utilityPanel.add(aiCharactersLeft);
        frame.getMainPanel().add(gridContainer, BorderLayout.CENTER);
        frame.getMainPanel().add(utilityPanel, BorderLayout.EAST);
        frame.getMainPanel().add(questionsPanel, BorderLayout.SOUTH);
        frame.pack();
        frame.setLocation((ScreenResolution.getScreenWidth() - frame.getWidth()) / 2,
                (ScreenResolution.getScreenHeight() - frame.getHeight()) / 2);
        frame.setVisible(true);
    }

    @Override
    public void showWinMessage(final String message, final ImageIcon aiCharacter) {
        final JDialog jdMessage = new JDialog();
        final JLabel lblMessage = new JLabel();
        final JButton jbClose = new JButton("no");
        final JButton jbPlay = new JButton("si");
        final JPanel contentPanel = new JPanel();
        final JPanel buttonsPanel = new JPanel();
        final JPanel rePlayPanel = new JPanel(new BorderLayout());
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
            System.exit(0);
        });
        jbPlay.addActionListener(e -> {
            buttonToCharacter.keySet().forEach(button -> {
                button.resetIconImg();
                button.removeActionListener(button.getActionListeners()[0]);
            });
            Audio.stopSound(Song.END_MATCH);
            Audio.resumeSong(Song.BACKGROUND);
            setSelectCharacterAL();
            jbtnAudio.changeIcon(new ImageIcon(ResourceLoader.loadImage(IMAGE_PATH + "AudioEnabled.png")));
            playerCharcater.resetIcon();
            aiCharacterToLabel.values().forEach(lbl -> lbl.resetIcon());
            frame.getMainPanel().revalidate();
            frame.getMainPanel().repaint();
            jdMessage.dispose();
            controller.restartGame();
        });
        contentPanel.add(lblMessage);
        contentPanel.add(Box.createRigidArea(new Dimension(0, DIALOG_HEIGHT_GAP)));
        buttonsPanel.add(jbPlay);
        buttonsPanel.add(jbClose);
        rePlayPanel.add(new JLabel("Desideri iniziare una nuova partita?"), BorderLayout.NORTH);
        rePlayPanel.add(buttonsPanel, BorderLayout.CENTER);
        contentPanel.add(rePlayPanel);
        jdMessage.add(contentPanel);
        jdMessage.pack();
        jdMessage.setLocationRelativeTo(frame);
        Audio.pauseSound(Song.BACKGROUND);
        Audio.playSound(Song.END_MATCH, false);
        jdMessage.setVisible(true);
    }

    @Override
    public void showQuestion(final Question question) {
        int res;
        do {
            res = JOptionPane.showConfirmDialog(frame, question.getText(), "", JOptionPane.YES_NO_OPTION);
        } while (res == -1);
        final boolean response = res == 0 ? true : false;
        controller.humanAnswered(question, response);
        rePaintAiCharacters();

    }

    @Override
    public void showQuestion(final Character character) {
        int res;
        final String question = character.getName() + " è il tuo personaggio?";
        do {
            res = JOptionPane.showConfirmDialog(frame, question, "", JOptionPane.YES_NO_OPTION);
        } while (res == -1);
        final boolean response = res == 0 ? true : false;
        controller.aiGuessed(character, response);
        rePaintAiCharacters();
    }

    @Override
    public void showMessage(final String message) {
        JOptionPane.showMessageDialog(frame, message);
        rePaintHumanCharacters();
    }

    private void rePaintHumanCharacters() {
        controller.getHumanCharactersLeft().entrySet().forEach(x -> {
            if (!x.getValue()) {
                characterToButton.get(x.getKey()).addOverlayImage();
            }
        });
        frame.getMainPanel().revalidate();
        frame.getMainPanel().repaint();
    }

    private void rePaintAiCharacters() {
        controller.getAICharactersLeft().entrySet().forEach(x -> {
            if (!x.getValue()) {
                aiCharacterToLabel.get(x.getKey())
                        .addOverlayImage(new ImageIcon(ResourceLoader.loadImage(IMAGE_PATH + "cross.png")));
            }
        });
        frame.getMainPanel().revalidate();
        frame.getMainPanel().repaint();
    }

    private int getOptimalGridHeight() {
        return controller.getHumanCharactersLeft().size() / GRID_WIDTH;
    }

    private void setComponentsSize() {
        gridContainer.setPreferredSize(
                new Dimension((frame.getWidth() - utilityPanelWidth), (frame.getHeight() - questionsPanelHeight)));
        questionsPanel.setPreferredSize(new Dimension((frame.getWidth()), questionsPanelHeight));
        utilityPanel.setPreferredSize(new Dimension(utilityPanelWidth, frame.getHeight() - questionsPanelHeight));
        logo.setPreferredSize(
                new Dimension(utilityPanelImageWidth, (int) (frame.getSize().getHeight() * LOGO_HEIGHTPROP)));
        playerCharcater.setPreferredSize(
                new Dimension(utilityPanelImageWidth, (int) (frame.getSize().getHeight() * UTILITYCOMP_HEIGHTPROP)));
        jbtnAudio.setAlignmentX(Component.CENTER_ALIGNMENT);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        aiCharactersLeft.setMaximumSize(
                new Dimension(utilityPanelImageWidth, (int) (frame.getHeight() * UTILITYCOMP_HEIGHTPROP)));
        aiCharactersLeft.setPreferredSize(
                new Dimension(utilityPanelImageWidth, (int) (frame.getHeight() * UTILITYCOMP_HEIGHTPROP)));
        playerCharcater.setAlignmentX(Component.CENTER_ALIGNMENT);
        utilityPanel.setLayout(new BoxLayout(utilityPanel, BoxLayout.Y_AXIS));
    }

    private void inizializeComponents() {
        final double fontSize = questionsPanel.getPreferredSize().getHeight() * FONT_PROP;
        try {
            final Font font = Font.createFont(Font.TRUETYPE_FONT, ResourceLoader.load(FONT))
                    .deriveFont((float) fontSize);
            questionsCmb.setFont(font);
        } catch (FontFormatException | IOException ex) {
            questionsCmb.setFont(new Font("Times New Roman", Font.PLAIN, (int) fontSize));
        }
        /* Inizialize characters buttons */
        controller.getHumanCharactersLeft().keySet().forEach(character -> {
            final CharacterButton btn = new CharacterButton(character.getPic(),
                    new ImageIcon(ResourceLoader.loadImage(IMAGE_PATH + "cross.png")), gridContainer.getPreferredSize(),
                    GRID_WIDTH, DEFAULT_GRID_HEIGHT);
            buttonToCharacter.put(btn, character);
            characterToButton.put(character, btn);
            charactersPanel.add(btn);
        });
        /* Inizialize question combobox */
        controller.getAvailableQuestions().forEach(a -> {
            questionsCmb.addItem(a.getText());
            textToQuestion.put(a.getText(), a);
        });
        /* Inizialize AI characters left grid */
        controller.getAICharactersLeft().entrySet().forEach(a -> {
            final MyLabel tmp = new MyLabel(
                    new ImageIcon(ResourceLoader.loadImage(IMAGE_PATH + "AnonymousCharacter.png")));
            aiCharacterToLabel.put(a.getKey(), tmp);
            aiCharactersLeft.add(tmp);
        });
        /*
         * Create audio button actionlistener: when button is clicked button
         * image and audio state are changed
         */
        final ActionListener audio = new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                if (Audio.isEnabled()) {
                    jbtnAudio.changeIcon(new ImageIcon(ResourceLoader.loadImage(IMAGE_PATH + "AudioDisabled.png")));
                    Audio.enableSound(false);
                } else {
                    jbtnAudio.changeIcon(new ImageIcon(ResourceLoader.loadImage(IMAGE_PATH + "AudioEnabled.png")));
                    Audio.enableSound(true);
                }
            }
        };
        /*
         * Create ask button actionlistener:when button is clicked the selected
         * question is passed to controller and the question combobox is
         * refreshed
         */
        final ActionListener ask = new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                Audio.playSound(Song.BUTTON_CLICK, false);
                controller.askQuestion(textToQuestion.get(questionsCmb.getSelectedItem().toString()));
                questionsCmb.removeAllItems();
                controller.getAvailableQuestions().forEach(x -> questionsCmb.addItem(x.getText()));
            }
        };
        /* Add actionlisteners to buttons */
        setSelectCharacterAL();
        jbtnAudio.addActionListener(audio);
        jbtnAsk.addActionListener(ask);

    }

    private void setSelectCharacterAL() {
        /*
         * Create select character actionlistener: when button is clicked
         * confirm dialog appears,if the user confirm is choice the controller
         * is notified and the GUI is refreshed
         */
        final ActionListener selectCharacter = new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                Audio.playSound(Song.BUTTON_CLICK, false);
                JButton jb = (JButton) e.getSource();
                String characterName = buttonToCharacter.get(jb).getName();

                int res = JOptionPane.showConfirmDialog(frame,
                        "Vuoi utilizzare " + characterName + " come personaggio per la partita?", "",
                        JOptionPane.YES_NO_OPTION);
                if (res == 0) {
                    playerCharcater.addOverlayImage(buttonToCharacter.get(jb).getPic());
                    buttonToCharacter.keySet().forEach(a -> a.removeActionListener(this));
                    setPossibleAICharacterAL();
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
        buttonToCharacter.keySet().forEach(button -> button.addActionListener(selectCharacter));
    }

    private void setPossibleAICharacterAL() {
        /*
         * Create try to guess actionlistener: when button is clicked confirm
         * dialog appears,if the user confirm is choice the controller is
         * notified
         */
        final ActionListener possibleAICharacter = new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                Audio.playSound(Song.BUTTON_CLICK, false);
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
        buttonToCharacter.keySet().forEach(f -> f.addActionListener(possibleAICharacter));
    }

}
