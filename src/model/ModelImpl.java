package model;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;

import model.Character.Dress;
import model.Character.Hair;
import utilities.Colors;
import utilities.Log;

/**
 * Definisce i meccanismi di gioco e i metodi per colloquiare col controller.
 */
public class ModelImpl implements Model {

    private boolean humanTurn;
    private Player human;
    private Player computer;
    private boolean gameStarted;
    private final Log log;

    private final List<Character> inizialCharacter;

    /**
     * 
     * @param characters
     *            costituisce l'insieme dei personaggi con i quali si vuole
     *            giocare
     */
    public ModelImpl(final List<Character> characters) {
        super();
        this.log = Log.getSingleton();
        this.inizialCharacter = characters;
        resetGame();
    }

    @Override
    public void resetGame() {
        final Random r = new Random();
        this.humanTurn = r.nextBoolean();
        final Set<Question> questions = initializeAnswers();
        this.human = new Human(inizialCharacter, questions);
        this.computer = new AI(inizialCharacter, questions);
        this.gameStarted = false;

        log.write("STATUS: Nuova partita");
    }

    // GETTER

    @Override
    public Map<Character, Boolean> getHumanCharacters() {
        return Collections.unmodifiableMap(human.getCharacters());
    }

    @Override
    public Set<Question> getHumanQuestions() {
        try {
            return Collections.unmodifiableSet(human.getQuestionsLeft());
        } catch (NoMoreQuestionAvailableException e) {
            return Collections.emptySet();
        }
    }

    @Override
    public Map<Character, Boolean> getAICharacters() {
        return Collections.unmodifiableMap(computer.getCharacters());
    }

    @Override
    public Character getAIchoosenCharacter() {
        return computer.getChoosenCharacter();
    }

    // MATCH STATE CHECK

    @Override
    public boolean isHumanTurn() {
        return humanTurn;
    }

    @Override
    public boolean humanWon() {
        gameStarted = (human.getCharacters().entrySet().stream().filter(x -> x.getValue()).count() == 1) ^ true;
        return gameStarted ^ true;
    }

    @Override
    public boolean aiWon() {
        gameStarted = (computer.getCharacters().entrySet().stream().filter(x -> x.getValue()).count() == 1) ^ true;
        return gameStarted ^ true;
    }

    // SETTER

    @Override
    public void humanHasChoosenCharacter(final Character c) {
        if (!gameStarted) {
            human.setChoosenCharacter(c);
            gameStarted = true;
            log.write("Umano ha scelto " + c.getName());
            log.write("Computer ha scelto " + computer.getChoosenCharacter().getName());
            log.write("Inizia la partita");
        } else {
            throw new IllegalStateException(
                    "Non è possibile impostare il personaggio una volta che il gioco è iniziato");
        }
    }

    // AI INTERACTION

    @Override
    public void humanTryToGuess(final Character c) throws AttemptException {
        if (!gameStarted) {
            throw new IllegalStateException("Gioco non iniziato");
        } else if (!isHumanTurn()) {
            throw new IllegalStateException("Non è il turno del giocatore umano");
        } else if (human.getAttemptLeft() <= 0) {
            throw new AttemptException();
        }

        boolean answer = computer.getChoosenCharacter().equals(c);
        human.triedToGuess(c, answer);
        humanTurn ^= true;
        log.write("UMANO: prova ad indovinare: " + c.getName());
        log.write("COMPUTER: " + answer);
        log.write("STATUS: " + (this.isHumanTurn() ? "turno umano" : "turno computer"));
    }

    @Override
    public boolean askToAI(final Question q) {
        if (!gameStarted) {
            throw new IllegalStateException("Gioco non iniziato");
        } else if (!isHumanTurn()) {
            throw new IllegalStateException("Non è il turno del giocatore umano");
        }
        boolean answer = computer.answerQuestion(q);
        human.questionAsked(q, answer);
        humanTurn ^= true;

        log.write("UMANO: " + q.getText());
        log.write("COMPUTER: " + answer);
        log.write("STATUS: " + (this.isHumanTurn() ? "turno umano" : "turno computer"));

        return answer;
    }

    @Override
    public Question getAInextQuestion() throws NoMoreQuestionAvailableException, PendingAIGuessingCharacter {
        if (!gameStarted) {
            throw new IllegalStateException("Gioco non iniziato");
        } else if (isHumanTurn()) {
            throw new IllegalStateException("Non è il turno del computer");
        }
        return ((AI) computer).nextQuestion();
    }

    @Override
    public Optional<Character> getAIcharacterGuess() {
        return ((AI) computer).getAIpendingGuess();
    }


    @Override
    public void humanAnswered(final Question q, final boolean answer) throws UserLiedException {
        if (!gameStarted) {
            throw new IllegalStateException("Gioco non iniziato");
        } else if (isHumanTurn()) {
            throw new IllegalStateException("Non è il turno del giocatore umano");
        }

        boolean answerCheck = human.answerQuestion(q);
        if (answerCheck != answer) { // l'utente ha mentito!
            log.write("STATUS: Utente ha mentito");
            throw new UserLiedException(q.getText());
        } else {
            computer.questionAsked(q, answer);
            humanTurn ^= true;
            log.write("COMPUTER: " + q.getText());
            log.write("UMANO: " + answer);
            log.write("STATUS: " + (this.isHumanTurn() ? "turno umano" : "turno computer"));
        }
    }

    @Override
    public void humanAnswered(final Character c, final boolean answer) throws UserLiedException {
        if (!gameStarted) {
            throw new IllegalStateException("Gioco non iniziato");
        } else if (isHumanTurn()) {
            throw new IllegalStateException("Non è il turno del giocatore umano");
        }

        boolean answerCheck = human.getChoosenCharacter().equals(c);
        if (answerCheck != answer) { // l'utente ha mentito!
            log.write("STATUS: Utente ha mentito");
            throw new UserLiedException(c.getName());
        } else {
               computer.triedToGuess(c, answerCheck);
               humanTurn ^= true;
               log.write("COMPUTER: prova ad indovinare: " + c.getName());
               log.write("UMANO: " + answer);
               log.write("STATUS: " + (this.isHumanTurn() ? "turno umano" : "turno computer"));
        }
    }

    //QUESTION

    private HashSet<Question> initializeAnswers() {
        final HashSet<Question> questions = new HashSet<>();

        // sesso
        questions.add(
                new Question("E' un uomo?", x -> x.isMale(), Question.TYPE.GENDER));

        // colore capelli
        questions.add(
                new Question("Ha i capelli neri?", x -> x.getHairColor().equals(Optional.of(Colors.BLACK)), Question.TYPE.HAIR_COLOR));
        questions.add(
                new Question("Ha i capelli bianchi?", x -> x.getHairColor().equals(Optional.of(Colors.WHITE)), Question.TYPE.HAIR_COLOR));
        questions.add(
                new Question("Ha i capelli biondi?", x -> x.getHairColor().equals(Optional.of(Colors.YELLOW)), Question.TYPE.HAIR_COLOR));
        questions.add(
                new Question("Ha i capelli castani?", x -> x.getHairColor().equals(Optional.of(Colors.BROWN)), Question.TYPE.HAIR_COLOR));

        // colore occhi
        questions.add(
                new Question("Ha gli occhi marroni?", x -> x.getEyeColor().equals(Colors.BROWN), Question.TYPE.EYE_COLOR));
        questions.add(
                new Question("Ha gli occhi azzurri?", x -> x.getEyeColor().equals(Colors.BLUE), Question.TYPE.EYE_COLOR));

        // colore barba
        questions.add(
                new Question("Ha la barba marrone?", x -> x.getBeardColor().equals(Optional.of(Colors.BROWN)), Question.TYPE.BEARD_COLOR));
        questions.add(
                new Question("Ha la barba nera?", x -> x.getBeardColor().equals(Optional.of(Colors.BLACK)), Question.TYPE.BEARD_COLOR));
        questions.add(
                new Question("Ha la barba?", x -> !x.getBeardColor().equals(Optional.empty()), Question.TYPE.BEARD_COLOR));

        //colore baffi
        questions.add(
                new Question("Ha i baffi marroni?", x -> x.getMustacheColor().equals(Optional.of(Colors.BROWN)), Question.TYPE.MUSTACHE_COLOR));
        questions.add(
                new Question("Ha i baffi neri?", x -> x.getMustacheColor().equals(Optional.of(Colors.BLACK)), Question.TYPE.MUSTACHE_COLOR));
        questions.add(
                new Question("Ha i baffi?", x -> !x.getMustacheColor().equals(Optional.empty()), Question.TYPE.MUSTACHE_COLOR));

        //accessori
        questions.add(
                new Question("Ha il cappello?", x -> x.hasHat(), Question.TYPE.HAT));

        questions.add(
                new Question("Porta gli orecchini?", x -> x.hasEarrings(), Question.TYPE.EARINGS));

        questions.add(
                new Question("Porta gli occhiali?", x -> x.hasGlasses(), Question.TYPE.GLASSES));

        // tipo capelli
        questions.add(
                new Question("Ha i capelli lisci?", x -> x.getHairType().equals(Hair.STRAIGHT), Question.TYPE.HAIR_TYPE));
        questions.add(
                new Question("Ha i capelli mossi?", x -> x.getHairType().equals(Hair.CURLY), Question.TYPE.HAIR_TYPE));
        questions.add(
                new Question("E' calvo?", x -> x.getHairType().equals(Hair.BALD), Question.TYPE.HAIR_TYPE));

        // tipo vestiti
        questions.add(
                new Question("Indossa la felpa?", x -> x.getDressType().equals(Dress.SWEATSHIRT), Question.TYPE.DRESS_TYPE));
        questions.add(
                new Question("Indossa la camicia?", x -> x.getDressType().equals(Dress.SHIRT), Question.TYPE.DRESS_TYPE));
        questions.add(
                new Question("Indossa la tshirt?", x -> x.getDressType().equals(Dress.TSHIRT), Question.TYPE.DRESS_TYPE));
        questions.add(
                new Question("Indossa la giacca?", x -> x.getDressType().equals(Dress.JACKET), Question.TYPE.DRESS_TYPE));

        return questions;
    }

}