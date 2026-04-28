package U4T20;

public class Lifter
{
    private String name;  // Always exactly two words: first and last
    private int weight;   // weight lifted in pounds
    private int reps;     // number of repetitions

    public Lifter(String n, int w, int r)
    {
        name = n;
        weight = w;
        reps = r;
    }

    public String getName()
    {
        return name;
    }
    public int getWeight()
    {
        return weight;
    }
    public int getReps()
    {
        return reps;
    }
}