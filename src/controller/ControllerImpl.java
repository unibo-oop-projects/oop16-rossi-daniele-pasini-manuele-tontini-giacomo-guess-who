package controller;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.ImageIcon;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import model.Model;
import model.ModelImpl;
import model.NoMoreQuestionAvailableException;
import model.Question;
import model.UserLiedException;
import view.View;
import view.ViewImpl;
import model.AttemptException;
import model.Character;

/**
 * Gestisce l'interfacciamento tra Model e View.
 *
 */
public class ControllerImpl implements Controller {

    private static final String PACK_PATH = "resources/FirstCharacterPack.json";
    private Model myModel;
    private View myView;

    /**
     * Istanzia le variabili necessarie a svolgere il suo compito.
     */
    public ControllerImpl() {
        this.myModel = new ModelImpl(getStartingCharacters());
        this.myView = new ViewImpl(this);
    }

    @Override
    public Map<Character, Boolean> getHumanCharactersLeft() {
        return myModel.getHumanCharacters();
    }

    @Override
    public Set<Question> getAvailableQuestions() {
        return myModel.getHumanQuestions();
    }

    @Override
    public void setHumanCharacter(final Character c) {
        this.myModel.humanHasChoosenCharacter(c);
        turnManager();

    }

    @Override
    public void askQuestion(final Question q) {
        if (myModel.askToAI(q)) {
            myView.showMessage(q.getText() + "SI");
        } else {
            myView.showMessage(q.getText() + "NO");
        }
        myView.rePaintHumanCharacters();
        turnManager();
    }

    /**
     * @param question
     *            La domanda a cui il giocatore umano deve rispondere.
     * @param answer
     *            la risposta data dall'umano.
     */
    public void humanAnswered(final Question question, final boolean answer) {
        try {
            myModel.humanAnswered(question, answer);
            myView.rePaintAiCharacters();
            turnManager();
        } catch (UserLiedException e) {
            myView.showMessage("Hai mentito!");
            myView.showQuestion(question);
        }
    }

    /**
     * Gestore dei turni, controlla a chi tocca giocare e se qualcuno ha vinto.
     */
    private void turnManager() {
        if (!checkWin()) {
            if (myModel.isHumanTurn()) {
                myView.showMessage("E' il tuo turno, puoi porre una domanda oppure provare ad indovinare");

            } else {
                try {
                    Question q = myModel.getAInextQuestion();
                    myView.showQuestion(q);
                } catch (NoMoreQuestionAvailableException e) {
                    e.printStackTrace();
                }
            }
        }

    }

    @Override
    public void tryToGuess(final Character choosen) {
        try {
            myModel.humanTryToGuess(choosen);
        } catch (AttemptException e) {
            myView.showMessage("Non hai più tentativi!");
        }
        turnManager();
    }

    @Override
    public void startGame() {
        this.myView.showView();
    }

    /* Utility Methods */

    /**
     * Controlla se qualcuno ha vinto la partita
     * 
     * @return true se ha vinto qualcuno, false altrimenti
     */

    private boolean checkWin() {
        if (myModel.humanWon()) {
            myView.showWinMessage("<html> Hai vinto!<br></br> Il personaggio dell'avversario era:</html>", getAIPic());
            return true;
        } else if (myModel.aiWon()) {
            myView.showWinMessage("<html>Hai perso...<br></br> Il personaggio dell'avversario era:</html>", getAIPic());
            return true;
        }
        return false;
    }

    /**
     * 
     * @return l'immagine del personaggio scelto dal computer
     */
    private ImageIcon getAIPic() {
        return myModel.getAIchoosenCharacter().getPic();
    }

    /**
     * @return Lista iniziale di tutti i possibili caratteri
     */
    private List<Character> getStartingCharacters() {
        Character[] characters;
        try (BufferedReader reader = new BufferedReader(new FileReader(PACK_PATH))) {
            Gson gson = new GsonBuilder().create();
            characters = gson.fromJson(reader, Character[].class);
            return Arrays.asList(characters);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        return Collections.emptyList();
    }

}
