package model;

import java.util.Optional;

import model.Character.Colors;
import model.Character.Dress;
import model.Character.Hair;

/**
 * Builder for the Character class.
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
     * @param name .
     * @return .
     */
    public CharacterBuilder setName(final String name) {
        this.name = name;
        return this;
    }

    /**
     * @param male .
     * @return .
     */
    public CharacterBuilder setIsMale(final Boolean male) {
        this.isMale = male;
        return this;
    }

    /** 
     * @param eyeColor .
     * @return .
     */
    public CharacterBuilder setEyeColor(final Colors eyeColor) {
        this.eyeColor = eyeColor;
        return this;
    }

    /**
     * @param skinColor .
     * @return .
     */
    public CharacterBuilder setSkinColor(final Colors skinColor) {
        this.skinColor = skinColor;
        return this;
    }

    /**
     * @param hairColor .
     * @return .
     */
    public CharacterBuilder setHairColor(final Colors hairColor) {
        this.hairColor = Optional.of(hairColor);
        return this;
    }

    /**
     * 
     * @param beardColor .
     * @return .
     */
    public CharacterBuilder setBeardColor(final Colors beardColor) {
        this.beardColor = Optional.of(beardColor);
        return this;
    }

    /**
     * @param mustacheColor .
     * @return .
     */
    public CharacterBuilder setMustacheColor(final Colors mustacheColor) {
        this.mustacheColor = Optional.of(mustacheColor);
        return this;
    }

    /**
     * @param hasHat .
     * @return .
     */
    public CharacterBuilder setHasHat(final Boolean hasHat) {
        this.hasHat = hasHat;
        return this;
    }

    /**
     * @param hasEarrings .
     * @return .
     */
    public CharacterBuilder setHasEarrings(final Boolean hasEarrings) {
        this.hasEarrings = hasEarrings;
        return this;
    }

    /**
     * @param hasGlasses .
     * @return .
     */
    public CharacterBuilder setHasGlasses(final Boolean hasGlasses) {
        this.hasGlasses = hasGlasses;
        return this;
    }

    /**
     * @param hairType .
     * @return .
     */
    public CharacterBuilder setHairType(final Hair hairType) {
        this.hairType = hairType;
        return this;
    }

    /**
     * 
     * @param dressType .
     * @return .
     */
    public CharacterBuilder setDressType(final Dress dressType) {
        this.dressType = dressType;
        return this;
    }

    /**
     * @param picPath .
     * @return .
     */
    public CharacterBuilder setPicPath(final String picPath) {
        this.picPath = picPath;
        return this;
    }

    /**
     * @return The character with all properties setted
     * @throws IllegalStateException thrown when parameters are not properly setted
     */
    public Character build() throws IllegalStateException {
        if (name == null || eyeColor == null || skinColor == null || hairType == null || dressType == null
                || picPath == null) {
            throw new IllegalArgumentException();
        }
        return new Character(name, isMale, eyeColor, skinColor, hairColor, beardColor, mustacheColor, hasHat,
                hasEarrings, hasGlasses, hairType, dressType, picPath);
    }

}
