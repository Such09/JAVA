package Problem_Basic_consept;

import java.util.ArrayList;
import java.util.Collections;   // perform diffrant operation on collection - sort, max, min, ect.

public class Remove_dublicate {
    
    public static void main(String[] args) {
        ArrayList<Integer> data = new ArrayList<>();

        data.add(10);
        data.add(10);
        data.add(30);
        data.add(10);
        data.add(20);
        data.add(30);
        
        
       IO.println("Before: " + data);

       Collections.sort(data);          // sort data

       for(int i = 1; i < data.size(); i++) {
            if (data.get(i-1) == data.get(i)) {
                data.remove(i);
                i--;
            }
       }

       IO.println("After: " + data);
    }
}
