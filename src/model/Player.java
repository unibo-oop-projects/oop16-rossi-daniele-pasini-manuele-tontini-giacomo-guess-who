package model;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Definisce la struttura di un giocatore generico.
 */
public abstract class Player {

    private Character choosenCharacter;
    private Set<Character> charactersLeft;
    private Set<Question> questionsLeft;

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
     * @return L'insieme dei personaggi che non sono stati esclusi tramite le precedenti domande
     */
    public Set<Character> getCharactersLeft() {
        return charactersLeft;
    }

    /**
     * @return L'insieme delle domande che non sono ancora state fatte
     */
    public Set<Question> getQuestionsLeft() {
        return questionsLeft;
    }

    /**
     * @return Il personaggio scelto dal giocatore
     */
    public Character getChoosenCharacter() {
        return choosenCharacter;
    }

    /**
     * @param choosenCharacter Il personaggio scelto dal giocatore
     */
    protected void setChoosenCharacter(final Character choosenCharacter) {
        this.choosenCharacter = choosenCharacter;
    }

    /**
     * 
     * @param q Costituisce la domanda posta
     * @return La risposta alla domanda passata come argomento
     */
    public boolean answerQuestion(final Question q) {
        return q.getFilter().test(choosenCharacter);
    }

    /**
     * Elimina i potenziali personaggi dell'avversario in base alla risposta relativa alla domanda passata come argomento.
     * @param q La domanda posta dal player
     * @param answer La risposta fornita alla domanda dal player avversario
     */
    public void questionAsked(final Question q, final boolean answer) {
        questionsLeft.remove(q);
        if (answer) {
            charactersLeft = charactersLeft.stream().filter(q.getFilter()).collect(Collectors.toSet());
            questionsLeft.removeAll(questionsLeft.stream().filter(x-> x.getType().equals(q.getType())).collect(Collectors.toSet()));
        } else {
            charactersLeft = charactersLeft.stream().filter(q.getFilter().negate()).collect(Collectors.toSet());
        }
    }

}
