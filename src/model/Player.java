package model;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Definisce la struttura di un giocatore generico.
 */
public abstract class Player {

    protected Character choosenCharacter;
    protected Set<Character> charactersLeft;
    protected Set<Question> questionsLeft;

    /**
     * @param charactersLeft .
     * @param questionsLeft .
     */
    public Player(final Set<Character> charactersLeft, final Set<Question> questionsLeft) {
        super();
        this.charactersLeft = new HashSet<>(charactersLeft);
        this.questionsLeft = new HashSet<>(questionsLeft);
    }

    /**
     * @return l'insieme dei personaggi che non sono stati esclusi tramite le precedenti domande
     */
    public Set<Character> getCharactersLeft() {
        return Collections.unmodifiableSet(charactersLeft);
    }

    /**
     * @return l'insieme delle domande che non sono ancora state fatte
     */
    public Set<Question> getQuestionsLeft() {
        return Collections.unmodifiableSet(questionsLeft);
    }

    /**
     * @return il personaggio scelto dal giocatore
     */
    public Character getChoosenCharacter() {
        return choosenCharacter;

    }
}
