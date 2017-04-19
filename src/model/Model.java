package model;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Espone i metodi per il controllo e l'avanzamento del gioco.
 */
public interface Model {

    /**
     * Permette di iniziare una nuova partita con la stessa configurazione precedente.
     */
    void resetGame();

    /**
     * Definisce quali personaggi sono rimasti al giocatore umano e quali sono già stati scartati per effetto di 
     * domande precedentemente poste.
     * @return una mappa in cui ad ogni personaggio è associato true se il personaggio è ancora potenzialmente vincitore, false altrimenti
     */
    Map<Character, Boolean> getHumanCharacters();

    /**
     * Raccolta delle domande rimaste al giocatore umano.
     * @return l'insieme delle domande rimaste al giocatore umano 
     */
    Set<Question> getHumanQuestions();

    /**
    * Definisce quali personaggi sono rimasti al computer e quali sono già stati scartati per effetto di 
    * domande precedentemente poste.
    * @return una mappa in cui ad ogni personaggio è associato true se il personaggio è ancora potenzialmente vincitore, false altrimenti
    */
    Map<Character, Boolean> getAICharacters();

    /**
     * 
     * @return il personaggio scelto dall'AI
     */
    Character getAIchoosenCharacter();

    /**
     * E' il turno del giocatore umano?
     * @return true se attualmente è il turno del giocatore umano
     */
    boolean isHumanTurn();

    /**
     * 
     * @return true se il giocatore umano ha vinto
     */
    boolean humanWon();

    /**
     * 
     * @return true se il computer ha vinto
     */
    boolean aiWon();

    /**
     * Imposta il personaggio scelto dal player umano.
     * @param c il personaggio scelto
     */
    void humanHasChoosenCharacter(Character c);

    /**
     * Consente di porre una domanda al computer (nel caso sia il proprio turno).
     * @param q La domanda da porre al computer
     * @return La risposta alla domanda posta
     */
    boolean askToAI(Question q);

    /**
     * Permette al giocatore umano di provare ad indovinare il personaggio dell'avversario.
     * @param c il personaggio che il giocatore umano ritiene sia stato scelto dal computer
     * @throws AttemptException 
     */
    void humanTryToGuess(Character c) throws AttemptException;

    /**
     * Permette di conoscere la domanda che il computer vuole porre al giocatore umano.
     * @return la prossima domanda che il computer vuole porre all'utente
     * @throws NoMoreQuestionAvailableException 
     * @throws PendingAIGuessingCharacter 
     */
    Question getAInextQuestion() throws NoMoreQuestionAvailableException, PendingAIGuessingCharacter;

    /**
     * 
     * @return il personaggio che l'AI ritiene sia stato scelto dal giocatore umano
     */
    Optional<Character> getAIcharacterGuess();

    /**
     * Permette di notificare al player computer la risposta alla domanda da lui posta al player umano.
     * @param q la domanda alla quale l'utente ha risposto.
     * @param answer la risposta alla domanda posta dal computer(AI)
     * @throws UserLiedException nel caso in cui l'utente menta
     */
    void humanAnswered(Question q, boolean answer) throws UserLiedException;

    /**
     * Fornisce la risposta da parte del giocatore umano all'AI relativamente al suo tentativo di indovinamento.
     * @param c il personaggio che l'AI ritiene sia stato scelto dal giocatore umano
     * @param answer la risposta fornita dal giocatore umano
     * @throws UserLiedException 
     */
    void humanAnswered(Character c, boolean answer) throws UserLiedException;
}