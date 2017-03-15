package model;

/**
 * Eccezione lanciata quando un giocatore prova ad indovinare direttamente il personaggio avversario ma non dispone più di tentativi.
 */
public class AttemptException extends Exception {

    /***/
    private static final long serialVersionUID = 7242048537449091356L;

    /***/
    public AttemptException() {
        super("Tentativi per indovinare terminati");
    }
}
