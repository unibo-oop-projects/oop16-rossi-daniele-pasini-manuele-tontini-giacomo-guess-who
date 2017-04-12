package controller;

import java.util.Map;
import java.util.Set;

import model.Character;
import model.Question;

/**
 * Interfaccia del Controller.
 *
 */

public interface Controller {

    /**
     * @return Mappa di personaggi rimasti tra cui l'utente deve indovinare
     *         quello dell'avversario.
     */
    Map<Character, Boolean> getHumanCharactersLeft();

    /**
     * @param q
     *            la domanda che si vuole porre all'AI
     */
    void askQuestion(Question q);

    /**
     * Setta il personaggio scelto dal giocatore.
     * 
     * @param c
     *            il personaggio scelto dal giocatore tramite GUI
     */

    void setHumanCharacter(Character c);

    /**
     * @param q
     *            La domanda a cui il giocatore umano ha risposto
     * @param answer
     *            la risposta data dal giocatore.
     */
    void humanAnswered(Question q, boolean answer);

    /**
     * @return Le domande che l'utente non ha ancora posto all'AI
     */
    Set<Question> getAvailableQuestions();

    /**
     * Permette di far iniziare il gioco.
     */
    void startGame();
    
    void tryToGuess(Character choosen);

}
