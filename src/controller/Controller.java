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
    Map<Character, Boolean> getAICharactersLeft();

    /**
     * @param q
     *            la domanda che si vuole porre all'AI
     * @return la risposta alla domanda posta all'AI
     */
    boolean askQuestion(Question q);

    /**
     * 
     * @return la prossima domanda che l'AI fa al giocatore
     */
    Question getAInextQuestion();

    /**
     * Setta il personaggio scelto dal giocatore.
     * 
     * @param c
     *            il personaggio scelto dal giocatore tramite GUI
     */

    void setHumanCharacter(Character c);

    /**
     * @return Le domande che l'utente non ha ancora posto all'AI
     */
    Set<Question> getAvailableQuestions();

    /**
     * Permette di far iniziare il gioco.
     */
    void startGame();

    /**
     * 
     * @return se è il turno del giocatore o meno
     */
    boolean isHumanTurn();
}
