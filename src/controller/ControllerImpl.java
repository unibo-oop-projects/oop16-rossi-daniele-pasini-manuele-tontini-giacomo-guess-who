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
 * Gestisce l'interfacciamento tra Model e View.
 *
 */
public class ControllerImpl implements Controller {

    private static final String PACK_PATH = "resources/json/";
    private static final int EXT = 5;
    private Model myModel;
    private View myView;

    /**
     * Istanzia le variabili necessarie a svolgere il suo compito.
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
            this.myView.showMessage(q.getText() + "SI");
        } else {
            this.myView.showMessage(q.getText() + "NO");
        }
        this.turnManager();
    }

    /**
     * @param question
     *            La domanda a cui il giocatore umano deve rispondere.
     * @param answer
     *            la risposta data dall'umano.
     */
    public void humanAnswered(final Question question, final boolean answer) {
        try {
            this.myModel.humanAnswered(question, answer);

        } catch (UserLiedException e) {
            this.myView.showMessage("Hai mentito!");
            this.myView.showQuestion(question);
        }
    }

    @Override
    public void tryToGuess(final Character choosen) {
        try {
            this.myModel.humanTryToGuess(choosen);
            if (!myModel.humanWon()) {
                myView.showMessage("Peccato, il personaggio dell'avversario non è " + choosen.getName());
            }
        } catch (AttemptException e) {
            this.myView.showMessage("Non hai piu' tentativi!");
        }
        // test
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
     * Gestore dei turni, controlla a chi tocca giocare e se qualcuno ha vinto.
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

    /**
     * Controlla se qualcuno ha vinto la partita
     * 
     * @return true se ha vinto qualcuno, false altrimenti
     */

    private boolean checkWin() {
        if (this.myModel.humanWon()) {
            this.myView.showWinMessage("<html> Hai vinto!<br></br> Il personaggio dell'avversario era:</html>",
                    getAIPic());
            return true;
        } else if (this.myModel.aiWon()) {
            this.myView.showWinMessage("<html>Hai perso...<br></br> Il personaggio dell'avversario era:</html>",
                    getAIPic());
            return true;
        }
        return false;
    }

    /**
     * 
     * @return l'immagine del personaggio scelto dal computer
     */
    private ImageIcon getAIPic() {
        return this.myModel.getAIchoosenCharacter().getPic();
    }

    /**
     * @return Lista iniziale di tutti i possibili caratteri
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
