package pokemon;

public class Chikorita extends Grass {
    private int specialMoveDamage;

    public Chikorita(int health, int specialMoveDamage) {
        super("Chikorita", health);
        this.specialMoveDamage = specialMoveDamage;
    }

    public int getSpecialMoveDamage() { 
        return specialMoveDamage; 
    }
}
