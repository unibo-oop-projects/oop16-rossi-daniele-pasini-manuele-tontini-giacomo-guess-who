package model;

import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Definisce la struttura di un giocatore generico.
 */
public abstract class Player {

    private static final int ATTEMPT = 3;

    private Character choosenCharacter;
    private Map<Character, Boolean> characters;
    private Set<Question> questionsLeft;
    private int attemptLeft; //tentativi rimasti per indovinare il personaggio rimasto

    /**
     * @param characters L'insieme dei personaggi del gioco.
     * @param questions Le domande disponibili per la partita corrente.
     */
    public Player(final List<Character> characters, final Set<Question> questions) {
        super();
        this.characters = new LinkedHashMap<>();
        characters.stream().forEach(c -> this.characters.put(c, true));
        this.questionsLeft = new HashSet<>(questions);
        this.attemptLeft = ATTEMPT;
    }

    /**
     * @return L'insieme dei personaggi che non sono stati esclusi tramite le precedenti domande
     */
    public Map<Character, Boolean> getCharacters() {
        return Collections.unmodifiableMap(characters);
    }

    /**
     * @return L'insieme delle domande che non sono ancora state fatte
     * @throws NoMoreQuestionAvailableException 
     */
    public Set<Question> getQuestionsLeft() throws NoMoreQuestionAvailableException {
        if (questionsLeft.size() == 0) {
            throw new NoMoreQuestionAvailableException(this.getClass().getName());
        }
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
        if (answer) {   //se la risposta è vera, significa che devo escludere tutti i personaggi che non rispettano il filtro interno alla domanda
            characters.entrySet().stream().filter(x-> q.getFilter().negate().test(x.getKey())).forEach(y-> characters.replace(y.getKey(), false));
            questionsLeft.removeAll(questionsLeft.stream().filter(x-> x.getType().equals(q.getType())).collect(Collectors.toSet()));
        } else {
            characters.entrySet().stream().filter(x-> q.getFilter().test(x.getKey())).forEach(y-> characters.replace(y.getKey(), false));
        }
    }

    /**
     * Un giocatore ha provato ad indovinare direttamente il personaggio scelto dall'avversario.
     * @param c il personaggio che si pensava fosse quello scelto dall'avversario
     * @param wasHim il personaggio indicato era effettivamente quello scelto?
     */
    public void triedToGuess(final Character c, final boolean wasHim) {
        if (wasHim) {
            this.characters.entrySet().stream().filter(x-> !x.getKey().equals(c)).forEach(x-> characters.replace(x.getKey(), false));
        } else {
            this.characters.replace(c, false);
        }
        this.attemptLeft--;
    }

    /**
     * 
     * @return il numero di tentativi rimasti
     */
    public int getAttemptLeft() {
        return this.attemptLeft;
    }
}
