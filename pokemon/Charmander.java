package pokemon;

public class Charmander extends Fire {
    private int specialMoveDamage;

    public Charmander(int health, int specialMoveDamage) {
        super("Charmander", health);
        this.specialMoveDamage = specialMoveDamage;
    }

    public int getSpecialMoveDamage() { 
        return specialMoveDamage; 
    }
}
