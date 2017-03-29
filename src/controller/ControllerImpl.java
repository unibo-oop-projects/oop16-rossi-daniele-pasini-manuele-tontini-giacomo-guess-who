package controller;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import model.Model;
import model.ModelImpl;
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
    }

    /**
     * @return Lista iniziale di tutti i possibili caratteri
     */
    private List<Character> getStartingCharacters() {
        BufferedReader reader = null;
        Character[] characters;
        try {
            reader = new BufferedReader(new FileReader(PACK_PATH));
            Gson gson = new GsonBuilder().create();
            characters = gson.fromJson(reader, Character[].class);
            return Arrays.asList(characters);
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        }
        return Collections.emptyList();
    }

    @Override
    public Map<Character, Boolean> getAICharactersLeft() {
        return myModel.getAICharacters();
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
    public boolean askQuestion(final Question q) {
        return myModel.askToAI(q);
    }

    @Override
    public void startGame() {
        this.myView = new ViewImpl();
    }
}
