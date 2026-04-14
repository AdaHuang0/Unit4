package U4T2ProgrammingChallenge;

public class EnhancedArray {

    private int size;
    private int[] data;

    public EnhancedArray(int size) {
        data = new int[size];
        this.size = size;
    }

    public int size() {
        return size;

    }

    public int getVal(int index) {
        if (index >= 0 && index < size) {
            return data[index];
        }
        return -1;


    }

    public void add(int val) {
        if (size == 0) {
            int[] add = {val};
            data = add;
            size++;
        } else {
            int[] add = new int[size+1];
            for (int i = 0; i < data.length; i++) {
                add[i] = data[i];

            }
            add[data.length] = val;
            size++;
            data = add;

        }


    }

    public void insert(int index, int val) {
        if (index < 0 || index > size) {
            System.out.println("Index invalid");
        } else {
            int[] add = new int[size+1];
            for (int i = 0; i < index; i++) {
                add[i] = data[i];
            }
            add[index] = val;
            size++;
            for (int i = index+1; i < add.length; i++) {
                add[i] = data[i-1];
            }
            data = add;
        }
    }



    public int remove(int index) {
        int ret;
        if (index < size) {
            int[] add = new int[data.length-1];
            for (int i = 0; i < index; i++) {
                add[i] = data[i];
            }
            ret = data[index];
            for (int i = index; i < add.length; i++) {
                add[i] = data[i+1];
            }
            data = add;
            size--;
            return ret;
        } else {
            return -1;
        }
    }


}
