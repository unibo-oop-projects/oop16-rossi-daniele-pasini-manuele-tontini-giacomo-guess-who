package controller;

import java.util.List;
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
     * 
     * @param s
     *            choosen pack to be loaded
     */
    void loadPack(String s);

    /**
     * 
     * @return la mappa dei personaggi del giocatore umano tra cui l'AI deve
     *         indovinare.
     */
    Map<Character, Boolean> getAICharactersLeft();

    /**
     * @param q
     *            la domanda che si vuole porre all'AI
     */
    void askQuestion(Question q);

    /**
     * @param c
     *            a
     * @param answer
     *            a
     */
    void aiGuessed(Character c, boolean answer);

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
     * @param pack
     *            il pacco di personaggi scelto dal giocatore
     */
    void choosePack(String pack);
    
    /**
     * 
     * @return All possible packages to be choosen
     */
    List<String> getPackList();

    /**
     * Permette di far iniziare il gioco.
     */
    void startGame();

    /**
     * Permette al giocatore di provare ad indovinare il personaggio scelto.
     * dall'AI
     * 
     * @param choosen
     *            Il personaggio che l'umano creda sia scelto dall'AI
     */
    void tryToGuess(Character choosen);

}
