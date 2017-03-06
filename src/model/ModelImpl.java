package model;

import java.util.HashSet;
import java.util.Optional;
import java.util.Random;

import model.Character.Hair;
import utilities.Colors;

/**
 * Definisce i meccanismi di gioco e i metodi per colloquiare col controller.
 */
public class ModelImpl {

    private boolean humanTurn;
    private HashSet<Character> characters;
    private HashSet<Question> questions;

    /***/
    public ModelImpl() {
        super();
        characters = new HashSet<>();
        questions = new HashSet<>();
        humanTurn = new Random().nextBoolean();
        initializeAnswers();
    }

    /*
    public Set<Character> getCharacter() {
        return Collections.unmodifiableSet(characters);
    }*/

    /**
     * Aggiunge un personaggio al gioco.
     * @param c .
     */
    public void addCharacter(final Character c) {
        characters.add(c);
    }

    /**
     * @return true se attualmente è il turno del giocatore umano
     */
    public boolean isHumanTurn() {
        return humanTurn;
    }

    private void initializeAnswers() {

        questions.add(new Question("E' un uomo?", x-> x.isMale(), Question.TYPE.GENDER));
        questions.add(new Question("Porta gli occhiali?", x-> x.hasGlasses(), Question.TYPE.GLASSES));
        questions.add(new Question("Ha i capelli neri?", x -> x.getHairColor().equals(Optional.of(Colors.BLACK)), Question.TYPE.HAIR_COLOR));
        questions.add(new Question("Ha i capelli bianchi?", x -> x.getHairColor().equals(Optional.of(Colors.WHITE)), Question.TYPE.HAIR_COLOR));
        questions.add(new Question("Ha i capelli biondi?", x -> x.getHairColor().equals(Optional.of(Colors.YELLOW)), Question.TYPE.HAIR_COLOR));
        questions.add(new Question("Ha i capelli castani?", x -> x.getHairColor().equals(Optional.of(Colors.BROWN)), Question.TYPE.HAIR_COLOR));
        questions.add(new Question("Ha i capelli lisci?", x -> x.getHairType().equals(Hair.STRAIGHT), Question.TYPE.HAIR_TYPE));
        questions.add(new Question("Ha i capelli ricci?", x -> x.getHairType().equals(Hair.CURLY), Question.TYPE.HAIR_TYPE));
        questions.add(new Question("E' calvo?", x -> x.getHairType().equals(Hair.BALD), Question.TYPE.HAIR_TYPE));
        questions.add(new Question("Ha il cappello?", x -> x.hasHat(), Question.TYPE.HAT));
        questions.add(new Question("Ha la barba?", x -> x.hasBeard(), Question.TYPE.BEARD));
        questions.add(new Question("Ha gli occhi marroni?", x-> x.getEyeColor().equals(Colors.BROWN), Question.TYPE.EYE_COLOR));
        questions.add(new Question("Ha gli occhi azzurri?", x-> x.getEyeColor().equals(Colors.BLUE), Question.TYPE.EYE_COLOR));
    }
}
