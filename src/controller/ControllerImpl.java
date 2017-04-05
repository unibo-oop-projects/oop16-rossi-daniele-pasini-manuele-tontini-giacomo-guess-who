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
import view.View;
import view.ViewImpl;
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
    }

    @Override
    public void askQuestion(final Question q) {
        if (myModel.askToAI(q)) {
            myView.showMessage(q.getText() + " Si");
            myView.rePaint();
        } else {
            myView.showMessage(q.getText() + " No");
            myView.rePaint();
        }
    }

    @Override
    public void startGame() {
        this.myView.showView();
    }

    @Override
    public boolean isHumanTurn() {
        return this.myModel.isHumanTurn();
    }

    private boolean checkWin() {
        if (myModel.aiWon()) {
            myView.showWinMessage("<html> Hai vinto!<br></br> Il personaggio dell'avversario era:</html>", getAIPic());
            return true;
        } else if (myModel.humanWon()) {
            myView.showWinMessage("<html>Hai perso...<br></br> Il personaggio dell'avversario era:</html>", getAIPic());
            return true;
        }
        return false;
    }

    private ImageIcon getAIPic() {
        return myModel.getAIchoosenCharacter().getPic();
    }

    @Override
    public Question getAInextQuestion() {
        if (!checkWin()) {
            try {
                return this.myModel.getAInextQuestion();
            } catch (NoMoreQuestionAvailableException e) {
                myView.showMessage(e.getMessage());
            }
        }
        return null;
    }
}
