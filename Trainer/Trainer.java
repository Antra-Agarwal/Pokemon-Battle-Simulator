package Trainer;
import pokemon.Pokemon;

public class Trainer {
    private String name;
    private Pokemon[] pokemons;
    private int badgeCount;
    private int loss_count;

    public Trainer(String name) {
        this.name = name;
        this.pokemons = new Pokemon[6];
        this.badgeCount = 0;
        this.loss_count = 0;
    }

    public String getName() { 
        return name; 
    }
    public Pokemon[] getPokemons() { 
        return pokemons; 
    }
    public int getBadgeCount() { 
        return badgeCount; 
    }

    public void assignPokemon(Pokemon p, int slot) {
        if (slot >= 0 && slot < 6) {
            pokemons[slot] = p;
        }
    }

    public void MatchesWin() { 
        badgeCount++; 
    }
    public void MatchesLost() { 
        loss_count++;
        if (loss_count >= 3) {
            System.out.println(name + " is out of the Pokemon League!");
        }
    }
}
