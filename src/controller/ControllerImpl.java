package controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.ImageIcon;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import model.Model;
import model.ModelImpl;
import model.NoMoreQuestionAvailableException;
import model.PendingAIGuessingCharacter;
import model.Question;
import model.UserLiedException;
import view.MainView;
import view.View;
import view.ViewImpl;
import model.AttemptException;
import model.Character;

/**
 * This class manages the game and interactions between model and view.
 *
 */
public class ControllerImpl implements Controller {

    private static final String PACK_PATH = "resources/json/";
    private static final int EXT = 5;
    private Model myModel;
    private View myView;

    /**
     * Launches a new window where the player can choose his favourite pack.
     */
    public ControllerImpl() {
        new MainView(this);
    }

    @Override
    public Map<Character, Boolean> getHumanCharactersLeft() {
        return this.myModel.getHumanCharacters();
    }

    @Override
    public Map<Character, Boolean> getAICharactersLeft() {
        return this.myModel.getAICharacters();
    }

    @Override
    public Set<Question> getAvailableQuestions() {
        return this.myModel.getHumanQuestions();
    }

    @Override
    public void setHumanCharacter(final Character c) {
        this.myModel.humanHasChoosenCharacter(c);
        this.turnManager();

    }

    @Override
    public void askQuestion(final Question q) {
        if (this.myModel.askToAI(q)) {
            this.myView.showMessage(q.getText() + " SI");
        } else {
            this.myView.showMessage(q.getText() + " NO");
        }
        this.turnManager();
    }

    @Override
    public void newGame() {
        new MainView(this);
    }

    @Override
    public void humanAnswered(final Question question, final boolean answer) {
        try {
            this.myModel.humanAnswered(question, answer);

        } catch (UserLiedException e) {
            this.myView.showMessage("Hai mentito!");
            this.myView.showQuestion(question);
        }
        this.turnManager();
    }

    @Override
    public List<String> getPackList() {
        File[] packs = new File(PACK_PATH).listFiles();
        List<String> packList = new LinkedList<String>();
        if (packs != null) {
            for (File f : packs) {
                if (f.isFile()) {
                    packList.add(f.getName().substring(0, f.getName().length() - EXT));
                }
            }
        }
        return packList;
    }

    @Override
    public void tryToGuess(final Character choosen) {
        try {
            this.myModel.humanTryToGuess(choosen);
            if (!myModel.humanWon()) {
                myView.showMessage("Peccato, il personaggio dell'avversario non e' " + choosen.getName());
            }
        } catch (AttemptException e) {
            this.myView.showMessage("Non hai piu' tentativi!");
        }
        this.turnManager();
    }

    @Override
    public void aiGuessed(final Character c, final boolean answer) {
        try {
            this.myModel.humanAnswered(c, answer);
            turnManager();
        } catch (UserLiedException e) {
            this.myView.showMessage("Hai mentito!");
            this.myView.showQuestion(c);
        }

    }

    @Override
    public void loadPack(final String s) {
        this.myModel = new ModelImpl(this.getStartingCharacters(PACK_PATH + s + ".json"));
        myView = new ViewImpl(this);
        this.startGame();
    }

    @Override
    public void startGame() {
        this.myView.showView();
    }

    /* Utility Methods */

    /**
     * Turn's handler, understand whose turn is and lets him play. Basically the
     * heart of this class.
     */
    private void turnManager() {
        if (!this.checkWin()) {
            if (this.myModel.isHumanTurn()) {
                this.myView.showMessage("E' il tuo turno, puoi porre una domanda oppure provare ad indovinare");

            } else {
                try {
                    Question q = this.myModel.getAInextQuestion();
                    this.myView.showQuestion(q);
                } catch (NoMoreQuestionAvailableException e) {
                    e.printStackTrace();
                } catch (PendingAIGuessingCharacter e) {
                    this.myView.showQuestion(this.myModel.getAIcharacterGuess().get());
                }
            }
        }
    }

    /**
     * Checks if someone won the game
     * 
     * @return true if someone won, false otherwise
     */

    private boolean checkWin() {
        if (this.myModel.humanWon()) {
            this.myView.showWinMessage(
                    "<html> Hai vinto!<br></br> Il personaggio dell'avversario era:| Vuoi iniziare una nuova partita?</html>",
                    getAIPic());
            return true;
        } else if (this.myModel.aiWon()) {
            this.myView.showWinMessage(
                    "<html>Hai perso...<br></br> Il personaggio dell'avversario era:| Vuoi iniziare una nuova partita?</html>",
                    getAIPic());
            return true;
        }
        return false;
    }

    /**
     * 
     * @return the image of AI's choosen character to be shown when someone wins
     *         the game
     */
    private ImageIcon getAIPic() {
        return this.myModel.getAIchoosenCharacter().getPic();
    }

    /**
     * Loads a list of characters from a json specified by the player.
     * 
     * @return List of characters
     */

    private List<Character> getStartingCharacters(final String path) {
        Character[] characters;
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            Gson gson = new GsonBuilder().create();
            characters = gson.fromJson(reader, Character[].class);
            return Arrays.asList(characters);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        return Collections.emptyList();
    }

}
