package controller;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/**
 * Gestisce l'interfacciamento tra Model e View.
 *
 */
public class ControllerImpl implements Controller {
    private final String packPath = "resources/FirstCharacterPack.json";

    @Override
    public List<Character> getCharacters() {
        BufferedReader reader = null;
        Character[] characters;
        try {
            reader = new BufferedReader(new FileReader(packPath));
            Gson gson = new GsonBuilder().create();
            characters = gson.fromJson(reader, Character[].class);
            return Arrays.asList(characters);
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        }
        return Collections.emptyList();
    }

}
