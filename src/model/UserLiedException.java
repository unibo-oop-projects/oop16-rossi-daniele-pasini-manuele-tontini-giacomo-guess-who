package model;

/**
 * Costituisce l'eccezione generata nel caso in cui l'utente risponda in maniera non corretta ad una domanda posta dall'intelligenza artificiale.
 */
public class UserLiedException extends Exception {

    /***/
    private static final long serialVersionUID = 1597238098820152648L;

    /**
     * @param msg Il testo della domanda alla quale l'utente ha mentito
     */
    public UserLiedException(final String msg) {
        super("[L'utente ha mentito alla domanda: '" + msg + "']");
    }
}
