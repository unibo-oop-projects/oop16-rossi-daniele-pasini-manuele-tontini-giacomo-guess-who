package model;

import java.util.List;
import java.util.Random;
import java.util.Set;

/**
 * Definisce il giocatore dotato di intelligenza artificiale.
 *
 */
public class AI extends Player {

    /**
     * @param characters L'insieme dei personaggi del gioco.
     * @param questions Le domande disponibili per la partita corrente.
     */
    public AI(final List<Character> characters, final Set<Question> questions) {
        super(characters, questions);
        chooseCharacter();
    }

    private void chooseCharacter() {
        final int r = new Random().nextInt(this.getCharacters().keySet().size());
        this.setChoosenCharacter((Character) this.getCharacters().keySet().toArray()[r]); 
    }

    /**
     * Determina la prossima domanda che verrà posta al giocatore umano.
     * @return la domanda scelta dalla AI
     * @throws NoMoreQuestionAvailableException 
     */
    public Question nextQuestion() throws NoMoreQuestionAvailableException {
        //TODO AI DA DEFINIRE
        return (Question) this.getQuestionsLeft().toArray() [0];
    }

}
