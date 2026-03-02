import java.util.*;

public class DivanNewProject {
    static class Building {
        int visits, index;

        Building(int visits, int index) {
            this.visits = visits;
            this.index = index;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            Building[] buildings = new Building[n];

            for (int i = 0; i < n; i++) {
                int ai = sc.nextInt();
                buildings[i] = new Building(ai, i + 1); 
            }

           
            Arrays.sort(buildings, (a, b) -> Integer.compare(b.visits, a.visits));
            int[] coordinates = new int[n + 1]; 
            //  coordinates[0]=(n+1)/2;
            long totalTime = 0;
            int pos = 1; 
            boolean checkT = true;

            for (int i = 0; i < n; i++) {
                int coord = checkT ? pos : -pos;
                coordinates[buildings[i].index] =coord ;
                totalTime += 2L * buildings[i].visits * Math.abs(coord);

                if (!checkT) pos++; 
                checkT = !checkT;
            }

           
            System.out.println(totalTime);
            for (int x : coordinates) System.out.print(x + " ");
            System.out.println();
        }
    }
}