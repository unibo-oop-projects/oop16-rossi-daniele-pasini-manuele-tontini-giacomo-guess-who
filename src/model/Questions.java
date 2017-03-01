package model;

import java.util.Optional;
import java.util.function.Predicate;

import model.Charatcter.Hair;
import utilities.Colors;

public enum Questions {

    MALE("E' un uomo?", x-> x.isMale()),
    GLASSES("Porta gli occhiali?", x-> x.hasGlasses()),
    HAIR_BLACK("Ha i capelli neri?", x -> x.getHairColor().equals(Optional.of(Colors.BLACK))),
    HAIR_WHITE("Ha i capelli bianchi?", x -> x.getHairColor().equals(Optional.of(Colors.WHITE))),
    HAIR_BLOND("Ha i capelli biondi?", x -> x.getHairColor().equals(Optional.of(Colors.YELLOW))),
    HAIR_BROW("Ha i capelli castani?", x -> x.getHairColor().equals(Optional.of(Colors.BROWN))),
    HAIR_STRAIGHT("Ha i capelli lisci?", x -> x.getHairType().equals(Hair.STRAIGHT)),
    HAIR_CURLY("Ha i capelli ricci?", x -> x.getHairType().equals(Hair.CURLY)),
    HAIR_BALD("E' calvo?", x -> x.getHairType().equals(Hair.BALD)),
    HAS_HAT("Ha il cappello?", x -> x.hasHat()),
    HAS_BEARD("Ha la barba?", x -> x.hasBeard()),
    EYE_BROWN("Ha gli occhi marroni?", x-> x.getEyeColor().equals(Colors.BROWN)),
    EYE_BLUE("Ha gli occhi azzurri?", x-> x.getEyeColor().equals(Colors.BLUE));

    private final String text;
    private final Predicate<Charatcter> filter;

    private Questions(String text, Predicate<Charatcter> filter) {
        this.text = text;
        this.filter = filter;
    }

    public String getText() {
        return text;
    }

    public Predicate<Charatcter> getFilter() {
        return filter;
    }

}
