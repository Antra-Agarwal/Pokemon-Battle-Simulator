package oak;

import pokemon.*;
import Trainer.Trainer;
import java.util.Scanner;

public class OakJournal {

    private Trainer[] trainers;
    private int tcount; 


    public OakJournal(int size) {
        trainers = new Trainer[size];
        tcount = 0;
    }

    
    public void assignTrainer(Trainer t) {
        if (tcount < trainers.length) {
            trainers[tcount++] = t;
        } else {
            System.out.println("You have maximum number of trainers!");
        }
    }

    public Trainer[] getTrainers() {
        return trainers;
    }

    public int getTcount() {
        return tcount;
    }

    private String battle(Pokemon pok1, Pokemon pok2) {
        String trainer1 = pok1.getType();
        String trainer2 = pok2.getType();

        
        if (trainer1.equals("Fire") && trainer2.equals("Grass")) return pok1.getName();
        if (trainer1.equals("Grass") && trainer2.equals("Water")) return pok1.getName();
        if (trainer1.equals("Water") && trainer2.equals("Fire")) return pok1.getName();
        if (trainer2.equals("Fire") && trainer1.equals("Grass")) return pok2.getName();
        if (trainer2.equals("Grass") && trainer1.equals("Water")) return pok2.getName();
        if (trainer2.equals("Water") && trainer1.equals("Fire")) return pok2.getName();

    
        if (pok1.getHealth() > pok2.getHealth()) return pok1.getName();
        if (pok2.getHealth() > pok1.getHealth()) return pok2.getName();

        return ("It's a Draw!");
    }


    public void runShowdown(Trainer trainer1, Trainer trainer2) {
        System.out.println("\nShowdown: " + trainer1.getName() + " vs. " + trainer2.getName());
        int trainer1Wins = 0, trainer2Wins = 0;

        for (int i = 0; i < 6; i++) {
            Pokemon pok1 = trainer1.getPokemons()[i];
            Pokemon pok2 = trainer2.getPokemons()[i];

            if (pok1 == null || pok2 == null) {
                continue;
            }

            String result = battle(pok1, pok2);
            if (result.equals(pok1.getName())) {
                trainer1Wins++;
                System.out.println("Round " + (i+1) + " (" + pok1.getName() + " vs. " + pok2.getName() + "): Winner is " + trainer1.getName() + "!");
            } else if (result.equals(pok2.getName())) {
                trainer2Wins++;
                System.out.println("Round " + (i+1) + " (" + pok1.getName() + " vs. " + pok2.getName() + "): Winner is " + trainer2.getName() + "!");
            } else {
                System.out.println("Round " + (i+1) + " (" + pok1.getName() + " vs. " + pok2.getName() + "): It's a draw!");
            }
        }

    
        if (trainer1Wins > trainer2Wins) {
            System.out.println("Final Winner: " + trainer1.getName());
            trainer1.MatchesWin();
            trainer2.MatchesLost();
        } else if (trainer2Wins > trainer1Wins) {
            System.out.println("Final Winner: " + trainer2.getName());
            trainer2.MatchesWin();
            trainer1.MatchesLost();
        } else {
            System.out.println("The showdown is a draw!");
        }
    }

    public static void main(String[] args) {
        OakJournal journal = new OakJournal(10); 
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- POKÉMON BATTLE SIMULATOR ---");
            System.out.println("1. Add Trainer");
            System.out.println("2. Add Pokémon to Trainer");
            System.out.println("3. Run Showdown");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1: {
                    System.out.print("Enter Trainer name: ");
                    String name = sc.nextLine();
                    Trainer t = new Trainer(name);
                    journal.assignTrainer(t);
                    System.out.println("Trainer " + name + " added!");
                    break;
                }
                case 2: {
                    if (journal.getTcount() == 0) {
                        System.out.println("No trainers are there. Assign a trainer first!");
                        break;
                    }
                    System.out.println("Choose Trainer index (0 to " + (journal.getTcount()-1) + "): ");
                    int tIndex = sc.nextInt();
                    sc.nextLine();
                    Trainer t = journal.getTrainers()[tIndex];

                    System.out.println("Choose Pokémon: ");
                    System.out.println("1. Charmander\n2. Vulpix\n3. Squirtle\n4. Psyduck\n5. Bulbasaur\n6. Chikorita\n7. Pikachu\n8. Greninja");
                    int pokChoice = sc.nextInt();
                    System.out.print("Enter health: ");
                    int health = sc.nextInt();
                    System.out.print("Enter special move damage: ");
                    int dmg = sc.nextInt();
                    System.out.print("Enter slot (0-5): ");
                    int slot = sc.nextInt();

                    Pokemon pok = null;
                    switch (pokChoice) {
                        case 1: pok = new Charmander(health, dmg); 
                        break;
                        case 2: pok = new Vulpix(health, dmg); 
                        break;
                        case 3: pok = new Squirtle(health, dmg); 
                        break;
                        case 4: pok = new Psyduck(health, dmg); 
                        break;
                        case 5: pok = new Bulbasaur(health, dmg); 
                        break;
                        case 6: pok = new Chikorita(health, dmg); 
                        break;
                        case 7: pok = new Pikachu(health, dmg);
                         break;
                        case 8: pok = new Greninja(health, dmg); 
                        break;
                        default: System.out.println("Invalid choice!");
                         break;
                    }
                    if (pok != null) {
                        t.assignPokemon(pok, slot);
                        System.out.println(pok.getName() + " added to " + t.getName() + " at slot " + slot);
                    }
                    break;
                }
                case 3: {
                    if (journal.getTcount() < 2) {
                        System.out.println("At least 2 trianers are needed to run a showdown!");
                        break;
                    }
                    System.out.println("Enter index of Trainer 1: ");
                    int trainer1 = sc.nextInt();
                    System.out.println("Enter index of Trainer 2: ");
                    int trainer2 = sc.nextInt();

                    journal.runShowdown(journal.getTrainers()[trainer1], journal.getTrainers()[trainer2]);
                    break;
                }
                case 4: {
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                }
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
