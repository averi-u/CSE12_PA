/**
 * This file makes a application for a wildlife sanctuary. 
 * It can perform basic data operations for the number
 * of animals and their species. 
 * 
 * Name: Zhizhen Yu
 * Email: zhy008@ucsd.edu
 * References: 
 * https://docs.oracle.com/javase/8/docs/api/java/util/HashMap.html
 */
import java.util.HashMap;
import java.util.Set;

/**
 * This class holds the data for the sanctuary. 
 * It can performs basic methods like adding and 
 * removing animals of certains species. 
 * 
 * Instance variables:
 * sanctuary - the hashset to hold the animals of cetain species
 * maxAnimals - the maximum number of animals that sanctuary can support
 * maxSpecies - the maximum number of species that sanctuary can support
 */
public class Sanctuary {
    /** Constants */
    private static final String ARGUMENT_EXCEPTION 
        = "threw illegal argument exception";
    
    /** Instance variables */
    HashMap<String, Integer> sanctuary;
    int maxAnimals;
    int maxSpecies;

    /**
     * This constructor initializes the sanctuary 
     * with the given parameters. 
     * 
     * @param maxAnimals the maximum number of animals
     * @param maxSpecies the maximum number of species 
     */
    public Sanctuary(int maxAnimals, int maxSpecies) {
        if(maxAnimals < 0 || maxSpecies < 0) 
            throw new IllegalArgumentException(ARGUMENT_EXCEPTION);
        this.maxAnimals = maxAnimals;
        this.maxSpecies = maxSpecies;
        this.sanctuary = new HashMap<>();
    }

    /**
     * This method returns the number for animals at the
     * sanctuary for the given species. 
     * 
     * @param species given species to count 
     * the number of animals
     * @return the number of animals for the given species
     */
    public int getNum(String species) {
        if (species == null) return 0;
        //checking if the hashset contains the spcies
        if (!this.sanctuary.containsKey(species)) 
            return 0;
        return this.sanctuary.get(species);
    }

    /**
     * This method returns the total number 
     * of animals at the sanctuary.
     * 
     * @return the total number of animals
     */
    public int getTotal() {
        int sum = 0;
        //summing the animals for all the species
        for (Integer numAnimals: this.sanctuary.values())
            sum += numAnimals;
        return sum;
    }

    /**
     * This method adds as many as possible number of
     * the animals of the given species to the sanctuary. 
     * @param species the species of the animal
     * @param num the number of animanls to add
     * @return the number of animals that could not be added
     */
    public int rescue(String species, int num) {
        if(species == null || num < 0)
            throw new IllegalArgumentException(ARGUMENT_EXCEPTION);
        
        //checking if can add to the sanctuary
        boolean ableToAdded = false;
        if (num == 0) {}
        else if (this.sanctuary.containsKey(species)) {
            if (this.getTotal() <= this.maxAnimals) {
                ableToAdded = true;
            }
        }
        else {
            if (this.sanctuary.keySet().size()+1 <= this.maxSpecies 
                    && this.getTotal() <= this.maxAnimals) {
                        ableToAdded = true;
            }
        }

        if (ableToAdded) {
            if(this.getTotal()+num <= this.maxAnimals) {
                //if can add all the number given in the parameter    
                this.sanctuary.put(species, num+this.getNum(species));
                return 0;
            }
            else {
                //the maximum number of animals that can be added
                int numAdded = this.maxAnimals - this.getTotal();

                this.sanctuary.put(species, numAdded+this.getNum(species));
                //returning the number that could not be removed
                return num - numAdded;
            }
        }
        //return all the number of animals if cannot added in all cases
        return num; 
    }

    /**
     * This method removes the given number of animals 
     * of species from the sanctuary.
     * @param species the species to remove the animals
     * @param num the number of animals to remove from
     */
    public void release(String species, int num) {
        if(num < 0 || num > this.getNum(species))
            throw new IllegalArgumentException(ARGUMENT_EXCEPTION);

        if (species != null) {
            this.sanctuary.put(species, this.getNum(species)-num);
        }
    }
}



