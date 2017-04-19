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

    private static final int GUESS_LOWER_THRESHOLD = 5;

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

        final Random r = new Random();

        if (pendingCharacter.isPresent() || getAttemptLeft() >= 0 && charactersLeft.size() < AI.GUESS_LOWER_THRESHOLD && r.nextBoolean()) {
            chooseGuessCharacter(charactersLeft);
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
        final Optional<Character> c = pendingCharacter;
        pendingCharacter = Optional.empty();
        return c;
    }

    private void chooseGuessCharacter(final Set<Character> set) {
        if (!pendingCharacter.isPresent()) {
            pendingCharacter = Optional.of((Character) set.toArray()[set.size() -  1]);
        }
    }
}
