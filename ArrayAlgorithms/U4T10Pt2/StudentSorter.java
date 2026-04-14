package U4T10Pt2;

import java.util.ArrayList;
import java.util.Collections;

public class StudentSorter {

    public static ArrayList<Student> sortStudents(ArrayList<Student> studentsToSort) {
        int count = 1;
        while (count != 0) {
            count = 0;
            for (int i = 0; i < studentsToSort.size()-1; i++) {
                for (int j = i+1; j< studentsToSort.size()-1; j++ ) {
                    String last1 = studentsToSort.get(j).getLastName();
                    String last2 = studentsToSort.get(j+1).getLastName();
                    if (last1.compareTo(last2) > 0) {
                        Collections.swap(studentsToSort, j, j+1);
                        count++;
                    } else if (last1.compareTo(last2) == 0) {
                        String first1 = studentsToSort.get(j).getFirstName();
                        String first2 = studentsToSort.get(j+1).getFirstName();
                        if (first1.compareTo(first2) > 0) {
                            Collections.swap(studentsToSort, j, j+1);
                            count++;
                        } else if (first1.compareTo(first2) == 0) {
                            double gpa1 = studentsToSort.get(j).getGpa();
                            double gpa2 = studentsToSort.get(j+1).getGpa();
                            if (gpa2 > gpa1) {
                                Collections.swap(studentsToSort, j, j+1);
                                count++;
                            }
                        }
                    }

                }
            }
        }
            return studentsToSort;
    }

    public void swap (int fToS, int sToF, String temp) {

    }


}
