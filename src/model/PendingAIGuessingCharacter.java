package model;

/**
 * Viene lanciata nel momento in cui l'intelligenza artificiale vuole tentare di indovinare anzichè porre una domanda.
 */
public class PendingAIGuessingCharacter extends Exception {

    /***/
    private static final long serialVersionUID = -1872998197796264040L;

    /***/
    public PendingAIGuessingCharacter() {
        super("AI vuole provare ad indovinare");
    }
}
