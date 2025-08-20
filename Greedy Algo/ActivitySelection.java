import java.util.*;

public class ActivitySelection {
    public static void main(String[] args) {
        int start[] = {1,3,0,5,8,5};
        int end[] = {2,4,6,7,9,9};

        //sorting 
        int activities[][] = new int[start.length][3];

        for (int i = 0; i < start.length; i++) {
            activities[0][i] = i;
            activities[1][i] = start[i];
            activities[2][i] = end[i];
        }

        // lamda function
        Arrays.sort(activities,Comparator.comparingDouble(o -> o[2]));

        int maxAct = 1;
        int j = 0;
        for (int i = 0; i < start.length; i++) {
            if(end[j] <= start[i]){
                maxAct++;
                j = i;
            }
        }
        System.out.println(maxAct);
    }
}