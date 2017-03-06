package model;

import java.util.Set;

/**
 * Definisce il giocatore dotato di intelligenza artificiale.
 *
 */
public class AI extends Player {

    /**
     * @param charactersLeft .
     * @param questionsLeft .
     */
    public AI(final Set<Character> charactersLeft, final Set<Question> questionsLeft) {
        super(charactersLeft, questionsLeft);
    }

}
