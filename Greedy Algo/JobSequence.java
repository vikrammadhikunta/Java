import java.util.*;

public class JobSequence {

  public static void main(String[] args) {
    int jobs[][] = {{4, 20}, {1, 10}, {1, 40}, {1, 30}};
    int time = 0;

    int final1 = 0;

    // Sort jobs by profit in descending order (higher profit jobs first)
    Arrays.sort(jobs, Comparator.comparingDouble(o -> o[1]));

    for (int i = 0; i < jobs.length; i++) {
      // Check if the job can be completed within the available time
      if (time + jobs[i][0] <= jobs[i][0]) { // Adjust deadline as needed
        time += jobs[i][0];
        final1 += jobs[i][1];
      }
    }

    System.out.println(final1);
  }
}
