package model;

import java.util.function.Predicate;

/**
 *  Rappresenta le domande che vengono poste all'interno del gioco fra il giocatore umano e l'AI.
 */
public class Question {

    private final String text;
    private final Predicate<Character> filter;
    private final Question.TYPE type;

    /**
     * @param text testo della domanda
     * @param filter filtro della domanda
     * @param type classe di appartenenza della domanda
     */
    public Question(final String text, final Predicate<Character> filter, final TYPE type) {
        this.text = text;
        this.filter = filter;
        this.type = type;
    }

    /**
     * @return Testo della domanda.
     */
    public String getText() {
        return text;
    }

    /**
     * @return Il filtro necessario per ottenere i personaggi che rispecchiano le caratteristiche fisiche volute.
     */
    public Predicate<Character> getFilter() {
        return filter;
    }

    /**
     * @return la classe di appartenenza della domanda.
     */
    public TYPE getType() { 
        return this.type;
    }

    /**
     * Definisce le classi di appartenenza delle domande, viene utilizzato per escludere le domande che hanno relazioni fra loro.
     */
    public enum TYPE {
        /***/
        GENDER, EYE_COLOR, SKIN_COLOR, HAIR_COLOR, BEARD_COLOR, MUSTACHE_COLOR, HAT, EARINGS, GLASSES, HAIR_TYPE, DRESS_TYPE;
    }

    @Override
    public String toString() {
        return "Question [text=" + text + "]";
    }
}
