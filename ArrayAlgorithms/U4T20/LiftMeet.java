package U4T20;

import U4T20.Lifter;

public class LiftMeet
{
    private Lifter[] lifters;


    public LiftMeet(Lifter[] l)
    {
        lifters = l;
    }


    /** Returns the index of the Lifter with the highest total volume.
     * Volume is defined as weight * reps.
     * If multiple lifters have the same volume, return the index of the first one.
     * Precondition: lifters contains at least one Lifter object.
     */
    public int highestVolume()
    {
        // Implement this method
        int maxVol = lifters[0].getWeight() *  lifters[0].getReps();
        int maxIdx = 0;
        for (int  i =1; i < lifters.length; i++) {
            if ((lifters[i].getWeight() *  lifters[i].getReps()) < maxVol) {
                maxIdx = i;
            }
        }
        return maxIdx;
    }


    /**Returns the initials of the Lifter with the highest volume.
     * For example, "John Doe" -> "JD".
     * You may assume each lifter's name has exactly two words separated by a single space.
     * Precondition: lifters contains at least one Lifter object.
     */
    public String getInitialsOfHighest()
    {
        int highestL = highestVolume();
        String name = lifters[highestL].getName();
        String[] split = name.split(" ");
        String intitials = name.substring(0,1) + split[1].substring(0,1);
        return "";
    }
}
