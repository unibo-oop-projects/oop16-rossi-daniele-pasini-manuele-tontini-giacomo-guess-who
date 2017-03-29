package model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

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
        // Associa ad ogni domanda quanti possibili personaggi verrebbero esclusi in caso di risposta affermativa 
        final Map<Question, Integer> m = new HashMap<>();
        final Set<Character> charactersLeft = this.getCharacters().entrySet().stream()
                                                                             .filter(x-> x.getValue()).map(x-> x.getKey())
                                                                             .collect(Collectors.toSet());
        this.getQuestionsLeft().forEach(
                q-> m.put(q, ((Long) charactersLeft.stream().filter(c -> !q.getFilter().test(c)).count()).intValue()));

        return m.entrySet().stream().sorted((e1, e2) -> e1.getValue().compareTo(e2.getValue()))
                .map(x-> x.getKey())
                .findFirst()
                .orElseThrow(()-> new NoMoreQuestionAvailableException(this.getClass().getName()));
    }

}
