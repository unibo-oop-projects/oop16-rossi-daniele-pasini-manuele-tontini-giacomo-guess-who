package model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Definisce il giocatore dotato di intelligenza artificiale.
 *
 */
public class AI extends Player {

    private Optional<Character> pendingCharacter;

    /**
     * @param characters L'insieme dei personaggi del gioco.
     * @param questions Le domande disponibili per la partita corrente.
     */
    public AI(final List<Character> characters, final Set<Question> questions) {
        super(characters, questions);
        pendingCharacter = Optional.empty();
        chooseCharacter();
    }

    private void chooseCharacter() {
        final int r = new Random().nextInt(this.getCharacters().keySet().size());
        this.setChoosenCharacter((Character) this.getCharacters().keySet().toArray()[r]); 
    }

    /**
     * Determina la prossima domanda che verrà posta al giocatore umano (O notifica che si vuole provare ad indovinare un personaggio).
     * @return la domanda scelta dalla AI
     * @throws NoMoreQuestionAvailableException 
     * @throws PendingAIGuessingCharacter 
     */
    public Question nextQuestion() throws NoMoreQuestionAvailableException, PendingAIGuessingCharacter {

        final Map<Question, Double> m = new HashMap<>();
        final Set<Character> charactersLeft = this.getCharacters().entrySet().stream()
                                                                             .filter(x-> x.getValue()).map(x-> x.getKey())
                                                                             .collect(Collectors.toSet());

        if (getAttemptLeft() >= 0) {
            pendingCharacter = Optional.of((Character) charactersLeft.toArray()[0]);
            throw new PendingAIGuessingCharacter();
        }

        // Associa ad ogni domanda il rapporto fra i personaggi che corrispondono fisicamente alla domanda sul totale dei personaggi rimasti
        this.getQuestionsLeft().forEach(
                q-> m.put(q, ((Long) charactersLeft.stream().filter(c -> q.getFilter().test(c)).count()).doubleValue() / charactersLeft.size()));


        //Viene prelevata la domanda con il valore corrispondente più vicino al 50% (si utilizza quindi un approccio di distribuzione 50 e 50)
        return m.entrySet().stream().sorted((e1, e2) -> ((Double) (Math.abs(0.5 - e1.getValue()))).compareTo((Double) (Math.abs(0.5 - e2.getValue()))))
       .map(x-> x.getKey())
                .findFirst()
                .orElseThrow(()-> new NoMoreQuestionAvailableException(this.getClass().getName()));
    }

    /**
     * 
     * @return se c'è, il personaggio che l'ai pensa sia quello dell'avversario
     */
    public Optional<Character> getAIpendingGuess() {
        return this.pendingCharacter;
    }
}
