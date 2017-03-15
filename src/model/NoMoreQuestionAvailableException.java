package model;

/**
 * Eccezione generata nel caso in cui vengano richieste le domande rimaste ad un giocatore quando in 
 * realtà non ne ha più (gioco terminato).
 */
public class NoMoreQuestionAvailableException extends Exception {

    /***/
    private static final long serialVersionUID = -1165482158183366097L;

    /**
     * @param msg utente/computer
     */
    public NoMoreQuestionAvailableException(final String msg) {
        super("[" + msg + " non ha più domande disponibili ]");
    }
}
