package U4T4;
public class HorseBarn {

    /** The stalls in the barn. Each array element holds a reference to the Horse

     * that is currently occupying the stall. A null value indicates an empty stall.

     */

    private Horse[] stalls;



    /** Initializes stalls to an array with a length equal to numStalls

     * (all elements remain null initially)

     *

     * @param numStalls the number of stalls in the barn

     */

    public HorseBarn(int numStalls) {

        /* to be implemented in part (a) */
        stalls = new Horse[numStalls];

    }



    /** Assigns stalls to reference sampleHorses

     */

    public HorseBarn(Horse[] sampleStalls) {

        /* to be implemented in part (a) */
        stalls = sampleStalls;

    }



    /** Getter/accessor method for stalls

     *

     * @return a references to the stalls array

     */

    // to be added in part (a)

    public Horse[] getStalls() {
        return stalls;
    }

    public void setStalls(Horse[] stalls) {
        this.stalls = stalls;
    }

    /** Returns a string that shows which horses are in which stalls

     */

    public String horseBarnInfo() {

        /* to be implemented in part (b) */

        String info = "";
        for (int i =0; i < stalls.length; i++) {
            if (stalls[i] == null) {
                info += "Stall " + i + ": " + "empty \n";
            } else {
                info += "Stall " + i + ": " + stalls[i].horseInfo() + "\n";
            }

        }
        return info;

    }


    public void placeHorse(Horse horse, int stall) {

        /* to be implemented in part (c) */
        if (stall < stalls.length) {
            stalls[stall] = horse;
        }

    }

    public int findHorseStall(String name) {

        /* to be implemented in part (d) */
        int id =-1;
        for (int i =0; i < stalls.length; i++) {
            if (stalls[i] != null) {
                if (stalls[i].getName().equals(name)) {
                    id = i;
                    break;
                }
            }

        }

        return id;

    }



    /** Consolidates the barn by moving horses so that the horses are in adjacent

     * stalls, starting at index 0, with no empty stall between any two horses.

     *

     * POSTCONDITION: The order of the horses is the same as before the consolidation.

     */

    public void consolidate() {

        /* to be implemented in part (e) */
        Horse[] copy = new Horse[stalls.length];
        int num = 0;
        for (int i =0; i < stalls.length; i++) {
            if (!(stalls[i] == null)) {
                copy[num] = stalls[i];
                num++;
            }
        }
        stalls = copy;

    }

}