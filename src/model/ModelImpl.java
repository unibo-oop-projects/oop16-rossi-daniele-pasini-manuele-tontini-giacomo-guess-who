package model;

import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import model.Character.Hair;
import utilities.Colors;

/**
 * Definisce i meccanismi di gioco e i metodi per colloquiare col controller.
 */
public class ModelImpl {

    private boolean humanTurn;
    private final Player human;
    private final Player computer;

    /**
     * 
     * @param characters
     *            costituisce l'insieme dei personaggi con i quali si vuole
     *            giocare
     */
    public ModelImpl(final Set<Character> characters) {
        super();
        this.humanTurn = new SecureRandom().nextBoolean();
        HashSet<Question> questions = initializeAnswers();
        this.human = new Human(characters, questions);
        this.computer = new AI(characters, questions);
    }

    /**
     * @return l'insieme dei personaggi rimasti del giocatore giocatore umano
     */
    public Set<Character> getHumanCharacter() {
        return Collections.unmodifiableSet(human.getCharactersLeft());
    }

    /**
     * @return l'insieme dei personaggi rimasti del giocatore giocatore umano
     */
    public Set<Character> getAICharacter() {
        return Collections.unmodifiableSet(computer.getCharactersLeft());
    }

    /**
     * @return true se attualmente è il turno del giocatore umano
     */
    public boolean isHumanTurn() {
        return humanTurn;
    }

    /**
     * @param q La domanda da porre al computer
     * @return La risposta alla domanda posta
     */
    public boolean askToAI(final Question q) {
        if (!isHumanTurn()) {
            throw new IllegalStateException("Non è il turno dell'utente");
        }
        boolean answer = computer.answerQuestion(q);
        human.questionAsked(q, answer);
        humanTurn ^= true;
        return answer;
    }

    /**
     * @return la prossima domanda che il computer vuole porre all'utente
     */
    public Question getAInextQuestion() {
        if (isHumanTurn()) {
            throw new IllegalStateException();
        }
        return ((AI) computer).nextQuestion();
    }

    /**
     * 
     * @param q la domanda alla quale l'utente ha risposto.
     * @param answer la risposta alla domanda posta dal computer(AI)
     * @throws UserLiedException nel caso in cui l'utente menta
     */
    public void humanAnswered(final Question q, final boolean answer) throws UserLiedException {
        boolean answerCheck = human.answerQuestion(q);
        if (answerCheck != answer) { // l'utente ha mentito!
            throw new UserLiedException(q.getText());
        } else {
            computer.questionAsked(q, answer);
            humanTurn ^= true;
        }
    }

    /**
     * Imposta il personaggio scelto dal player umano.
     * @param c il personaggio scelto
     */
    public void humanHasChoosenCharacter(final Character c) {
        human.setChoosenCharacter(c);
    }

    private HashSet<Question> initializeAnswers() {
        final HashSet<Question> questions = new HashSet<>();
        questions.add(new Question("E' un uomo?", x -> x.isMale(), Question.TYPE.GENDER));
        questions.add(new Question("Porta gli occhiali?", x -> x.hasGlasses(), Question.TYPE.GLASSES));
        questions.add(new Question("Ha i capelli neri?", x -> x.getHairColor().equals(Optional.of(Colors.BLACK)),
                Question.TYPE.HAIR_COLOR));
        questions.add(new Question("Ha i capelli bianchi?", x -> x.getHairColor().equals(Optional.of(Colors.WHITE)),
                Question.TYPE.HAIR_COLOR));
        questions.add(new Question("Ha i capelli biondi?", x -> x.getHairColor().equals(Optional.of(Colors.YELLOW)),
                Question.TYPE.HAIR_COLOR));
        questions.add(new Question("Ha i capelli castani?", x -> x.getHairColor().equals(Optional.of(Colors.BROWN)),
                Question.TYPE.HAIR_COLOR));
        questions.add(new Question("Ha i capelli lisci?", x -> x.getHairType().equals(Hair.STRAIGHT),
                Question.TYPE.HAIR_TYPE));
        questions.add(
                new Question("Ha i capelli ricci?", x -> x.getHairType().equals(Hair.CURLY), Question.TYPE.HAIR_TYPE));
        questions.add(new Question("E' calvo?", x -> x.getHairType().equals(Hair.BALD), Question.TYPE.HAIR_TYPE));
        questions.add(new Question("Ha il cappello?", x -> x.hasHat(), Question.TYPE.HAT));
        questions.add(new Question("Ha la barba?", x -> x.hasBeard(), Question.TYPE.BEARD));
        questions.add(new Question("Ha gli occhi marroni?", x -> x.getEyeColor().equals(Colors.BROWN),
                Question.TYPE.EYE_COLOR));
        questions.add(new Question("Ha gli occhi azzurri?", x -> x.getEyeColor().equals(Colors.BLUE),
                Question.TYPE.EYE_COLOR));
        return questions;
    }
}