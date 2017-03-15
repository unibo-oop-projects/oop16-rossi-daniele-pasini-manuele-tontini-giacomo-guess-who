package model;

import java.util.List;
import java.util.Set;

/**
 * Definisce il giocatore umano.
 *
 */
public class Human extends Player {

    /**
     * @param characters Tutti i personaggi del gioco.
     * @param questionsLeft Tutte le domande possibili inizialmente.
     */
    public Human(final List<Character> characters, final Set<Question> questionsLeft) {
        super(characters, questionsLeft);
    }
}
