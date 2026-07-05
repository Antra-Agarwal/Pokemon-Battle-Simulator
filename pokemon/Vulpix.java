package pokemon;

public class Vulpix extends Fire {
    private int specialMoveDamage;

    public Vulpix(int health, int specialMoveDamage) {
        super("Vulpix", health);
        this.specialMoveDamage = specialMoveDamage;
    }

    public int getSpecialMoveDamage() { 
        return specialMoveDamage; 
    }
}
