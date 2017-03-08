package model;

import java.util.Random;
import java.util.Set;

/**
 * Definisce il giocatore dotato di intelligenza artificiale.
 *
 */
public class AI extends Player {

    /**
     * @param charactersLeft .
     * @param questionsLeft .
     */
    public AI(final Set<Character> charactersLeft, final Set<Question> questionsLeft) {
        super(charactersLeft, questionsLeft);
        chooseCharacter();
    }

    private void chooseCharacter() {
        final int r = new Random().nextInt(this.getCharactersLeft().size());
        this.setChoosenCharacter((Character) this.getCharactersLeft().toArray()[r]); 
    }

    /**
     * Determina la prossima domanda che verrà posta al giocatore umano.
     * @return la domanda scelta dalla AI
     */
    public Question nextQuestion() {
        //TODO AI DA DEFINIRE
        return (Question) this.getQuestionsLeft().toArray() [0];
    }

}
