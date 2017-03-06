package model;

import java.util.Set;

/**
 * Definisce il giocatore umano.
 *
 */
public class Human extends Player {

    /**
     * @param charactersLeft Tutti i personaggi del gioco.
     * @param questionsLeft Tutte le domande possibili inizialmente.
     */
    public Human(final Set<Character> charactersLeft, final Set<Question> questionsLeft) {
        super(charactersLeft, questionsLeft);
    }

    /**
     * @param c Il personaggio scelto
     */
    public void setChoosenCharacter(final Character c) {
        this.choosenCharacter = c;
    }
}
