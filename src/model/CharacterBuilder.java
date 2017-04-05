package model;

import java.util.Optional;

import model.Character.Dress;
import model.Character.Hair;
import utilities.Colors;

/**
 * Builder per la classe Characters.
 */
public class CharacterBuilder {

    private String name;
    private boolean isMale;
    private Colors eyeColor;
    private Colors skinColor;
    private Optional<Colors> hairColor;
    private Optional<Colors> beardColor;
    private Optional<Colors> mustacheColor;
    private boolean hasHat;
    private boolean hasEarrings;
    private boolean hasGlasses;
    private Hair hairType;
    private Dress dressType;
    private String picPath;

    /**
     * 
     */
    public CharacterBuilder() {
        super();
    }

    /**
     * @param name .
     * @return .
     */
    public CharacterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    /**
     * @param male .
     * @return .
     */
    public CharacterBuilder isMale(final Boolean male) {
        this.isMale = male;
        return this;
    }

    /** 
     * @param eyeColor .
     * @return .
     */
    public CharacterBuilder eyeColor(final Colors eyeColor) {
        this.eyeColor = eyeColor;
        return this;
    }

    /**
     * @param skinColor .
     * @return .
     */
    public CharacterBuilder skinColor(final Colors skinColor) {
        this.skinColor = skinColor;
        return this;
    }

    /**
     * @param hairColor .
     * @return .
     */
    public CharacterBuilder hairColor(final Colors hairColor) {
        this.hairColor = Optional.of(hairColor);
        return this;
    }

    /**
     * 
     * @param beardColor .
     * @return .
     */
    public CharacterBuilder beardColor(final Colors beardColor) {
        this.beardColor = Optional.of(beardColor);
        return this;
    }

    /**
     * @param mustacheColor .
     * @return .
     */
    public CharacterBuilder mustacheColor(final Colors mustacheColor) {
        this.mustacheColor = Optional.of(mustacheColor);
        return this;
    }

    /**
     * @param hasHat .
     * @return .
     */
    public CharacterBuilder hasHat(final Boolean hasHat) {
        this.hasHat = hasHat;
        return this;
    }

    /**
     * @param hasEarrings .
     * @return .
     */
    public CharacterBuilder hasEarrings(final Boolean hasEarrings) {
        this.hasEarrings = hasEarrings;
        return this;
    }

    /**
     * @param hasGlasses .
     * @return .
     */
    public CharacterBuilder hasGlasses(final Boolean hasGlasses) {
        this.hasGlasses = hasGlasses;
        return this;
    }

    /**
     * @param hairType .
     * @return .
     */
    public CharacterBuilder hairType(final Hair hairType) {
        this.hairType = hairType;
        return this;
    }

    /**
     * 
     * @param dressType .
     * @return .
     */
    public CharacterBuilder dressType(final Dress dressType) {
        this.dressType = dressType;
        return this;
    }

    /**
     * @param picPath .
     * @return .
     */
    public CharacterBuilder picPath(final String picPath) {
        this.picPath = picPath;
        return this;
    }

    /**
     * @return Il personaggio con tutte le proprietà necessarie.
     * @throws IllegalStateException Lanciata nel caso in cui i parametri non siano corretti.
     */
    public Character build() throws IllegalStateException {
        if (name == null || eyeColor == null || skinColor == null || hairType == null || dressType == null || picPath == null) {
            throw new IllegalArgumentException();
        }
        return new Character(name, isMale, eyeColor, skinColor, hairColor, beardColor, mustacheColor, hasHat, hasEarrings, hasGlasses, hairType, dressType, picPath);
    }

}
