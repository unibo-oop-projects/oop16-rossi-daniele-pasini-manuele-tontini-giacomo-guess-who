package model;

import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Defines the structure of a generic player.
 */
public abstract class Player {

    private static final int ATTEMPT = 3;

    private Character chosenCharacter;
    private Map<Character, Boolean> characters;
    private Set<Question> questionsLeft;
    private int attemptLeft; //tentativi rimasti per indovinare il personaggio rimasto

    /**
     * @param characters the character used for this match by this player
     * @param questions the question used by this player for the current match
     */
    public Player(final List<Character> characters, final Set<Question> questions) {
        super();
        this.characters = new LinkedHashMap<>();
        characters.stream().forEach(c -> this.characters.put(c, true));
        this.questionsLeft = new HashSet<>(questions);
        this.attemptLeft = ATTEMPT;
    }

    /**
     * @return a map in which every character has a corrisponding marker (true if it's stil a potenzial AI's chosen character, false otherwise)
     */
    public Map<Character, Boolean> getCharacters() {
        return Collections.unmodifiableMap(characters);
    }

    /**
     * @return the set of question that could be posed to the opponent by this player
     * @throws NoMoreQuestionAvailableException 
     */
    public Set<Question> getQuestionsLeft() throws NoMoreQuestionAvailableException {
        if (questionsLeft.size() == 0) {
            throw new NoMoreQuestionAvailableException(this.getClass().getName());
        }
        return questionsLeft;
    }

    /**
     * Get the character chosen by this player.
     * @return the character chosen by this player
     */
    public Character getChosenCharacter() {
        return chosenCharacter;
    }

    /**
     * Set the character chosen by this player.
     * @param chosenCharacter the character chosen by this player
     */
    protected void setChosenCharacter(final Character chosenCharacter) {
        this.chosenCharacter = chosenCharacter;
    }

    /**
     * Answer to a question posed by the oppenent.
     * @param q the question this player should answer
     * @return the answer to the posed question
     */
    public boolean answerQuestion(final Question q) {
        return q.getFilter().test(chosenCharacter);
    }

    /**
     * Eliminates potential opponent characters based on the response to the question passed as argument.
     * @param q the question that this player asked
     * @param answer the answer of the question q gaved by the opponent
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
     * Put in place the characters left to this player based on the success of guessing attempt.
     * @param c the character that this player though to be chosen by the opponent
     * @param wasHim was the character c the character chosen by the opponent?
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
     * @return the number of guessing attempt left by this player
     */
    public int getAttemptLeft() {
        return this.attemptLeft;
    }
}
