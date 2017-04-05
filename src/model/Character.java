package model;

import java.util.Optional;

import javax.swing.ImageIcon;

import utilities.Colors;

/**
 * Rappresenta i vari personaggi del gioco.
 *
 */
public class Character {
    private final String name;
    private final boolean isMale;
    private final Colors eyeColor;
    private final Optional<Colors> hairColor;
    private final Colors skinColor;
    private final boolean hasBeard;
    private final boolean hasMustache;
    private final boolean hasHat;
    private final boolean hasEarings;
    private final boolean hasGlasses;
    private final Hair hairType;
    private final String picPath;

    /**
     * Tipi di capelli.
     */
    public enum Hair {
        /***/
        STRAIGHT, CURLY, BALD;
    }

    /**
     * @param name nome
     * @param isMale genere
     * @param eyeColor colore degli occhi
     * @param hairColor colore dei capelli
     * @param skinColor colore della pelle
     * @param hasBeard .
     * @param hasMustache .
     * @param hasHat .
     * @param hasEarings .
     * @param hasGlasses .
     * @param hairType .
     * @param picPath .
     */
    public Character(final String name, final boolean isMale, final Colors eyeColor, final Optional<Colors> hairColor, final Colors skinColor,
            final boolean hasBeard, final boolean hasMustache, final boolean hasHat, final boolean hasEarings, final boolean hasGlasses,
            final Hair hairType, final String picPath) {
        super();
        this.name = name;
        this.isMale = isMale;
        this.eyeColor = eyeColor;
        this.hairColor = hairColor;
        this.skinColor = skinColor;
        this.hasBeard = hasBeard;
        this.hasMustache = hasMustache;
        this.hasHat = hasHat;
        this.hasEarings = hasEarings;
        this.hasGlasses = hasGlasses;
        this.hairType = hairType;
        this.picPath = picPath;
    }

    /**
     * @return il nome del personaggio
     */
    public String getName() {
        return name;
    }

    /**
     * @return ritorna true se è maschio
     */
    public boolean isMale() {
        return this.isMale;
    }

    /**
     * @return il colore dei capelli del personaggio (Empty se non li ha).
     */
    public Optional<Colors> getHairColor() {
        return this.hairColor;
    }

    /**
     * @return il colore della pelle del personaggio.
     */
    public Colors getSkinColor() {
        return this.skinColor;
    }

    /**
     * @return true se ha la barba
     */
    public boolean hasBeard() {
        return this.hasBeard;
    }

    /**
     * @return true se ha i baffi
     */
    public boolean hasMustache() {
        return this.hasMustache;
    }

    /**
     * @return true se ha il cappello
     */
    public boolean hasHat() {
        return this.hasHat;
    }

    /**
     * @return true se ha gli orecchini/piercing
     */
    public boolean hasEarings() {
        return this.hasEarings;
    }

    /**
     * @return true se ha gli occhiali
     */
    public boolean hasGlasses() {
        return this.hasGlasses;
    }

    /**
     * @return il tipo di capelli definiti in enum Character.Hair
     */
    public Hair getHairType() {
        return this.hairType;
    }

    /**
     * @return il colore degli occhi del personaggio.
     */
    public Colors getEyeColor() {
        return this.eyeColor;
    }

    /**
     * @return l'immagine che rappresenta il personaggio.
     */
    public ImageIcon getPic() {
        return new ImageIcon(this.picPath);
    }

    @Override
    public String toString() {
        return "Character [name=" + name + ", isMale=" + isMale + ", eyeColor=" + eyeColor + ", hairColor=" + hairColor
                + ", skinColor=" + skinColor + ", hasBeard=" + hasBeard + ", hasMustache=" + hasMustache + ", hasHat="
                + hasHat + ", hasEarings=" + hasEarings + ", hasGlasses=" + hasGlasses + ", hairType=" + hairType + "]";
    }

}
