package MultiCooks;

import java.util.concurrent.atomic.AtomicBoolean;

public class CookingStation {
    private final String name;
    private Chef currentChef = null;

    // =========================================================================
    // DO NOT MODIFY ANY CODE ABOVE THIS COMMENT!
    // Things you may do in this section
    // - Add additional member variables
    // - modify the CookingStation constructor potentially initializing
    //      additional member variables
    // - modify the body of `occuptStation()` and `releaseStation()`
    AtomicBoolean open;
    public CookingStation(String name, AtomicBoolean open) {
        this.name = name;
        this.open = open;
    }

    /**
     * Attempts to have the provided chef occupy the current station. Checks
     * if the station is available (i.e. currentChef == null), and if so will
     * set the given chef as the current chef. This function should do so in a
     * threadsafe manner. Will return a boolean of whether or not the chef
     * was succesful. THE CHEF SHOULD NOT WAIT HERE. THIS FUNCTION SHOULD RETURN
     * IMMEDIATELY.
     *
     * @param chef Chef attempting to occupy the station
     * @return true if the chef is able to occupy the station, false if it's
     * already occupied.
     */
    public boolean occupyStation(Chef chef) {
        synchronized (this) {
            if (currentChef != null) {
                return false;
            }
            currentChef = chef;
            open.set(true);
            return open.get();
        }
    }

    /**
     * Make the station available for use. Safely set the currentChef
     * to null and do any additional cleanup for thread functionality.
     */
    public void releaseStation() {
        synchronized (this) {
            currentChef = null;
            open.set(false);
        }
    }

    // DO NOT MODIFY ANY CODE BELOW THIS COMMENT!
    // =========================================================================

    public void useStation(Recipe recipe, Chef chef) throws InterruptedException {
        if(chef != currentChef){
            throw new IllegalArgumentException(chef + " does not occupy " + this);
        }

        Thread.sleep(recipe.cookTime());
    }

    public String getName(){
        return this.name;
    }

    @Override
    public String toString() {
        return "CookingStation{" +
                "name='" + name + '\'' + "," +
                "currentChef=" + currentChef +
                '}';
    }
}
