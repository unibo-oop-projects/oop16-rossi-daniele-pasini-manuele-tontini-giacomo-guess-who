package controller;

import java.util.List;

/**
 * Interfaccia del Controller.
 *
 */

public interface Controller {

    /**
     * @return lista di personaggi estratti da un json.
     */
    List<Character> getCharacters();
}
