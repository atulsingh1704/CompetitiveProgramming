import java.util.*;
public class TrianglesonaRectangle {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int w=sc.nextInt();
            int h=sc.nextInt();
            
            long maxArea=0;
            int k1 = sc.nextInt();
            int[] bottom = new int[k1];
            for (int i = 0; i < k1; i++) bottom[i] = sc.nextInt();
            long base1 = bottom[k1 - 1] - bottom[0];
            maxArea = Math.max(maxArea, base1 * h);

           
            int k2 = sc.nextInt();
            int[] top = new int[k2];
            for (int i = 0; i < k2; i++) top[i] = sc.nextInt();
            long base2 = top[k2 - 1] - top[0];
            maxArea = Math.max(maxArea, base2 * h);

           
            int k3 = sc.nextInt();
            int[] left = new int[k3];
            for (int i = 0; i < k3; i++) left[i] = sc.nextInt();
            long base3 = left[k3 - 1] - left[0];
            maxArea = Math.max(maxArea, base3 * w);

           
            int k4 = sc.nextInt();
            int[] right = new int[k4];
            for (int i = 0; i < k4; i++) right[i] = sc.nextInt();
            long base4 = right[k4 - 1] - right[0];
            maxArea = Math.max(maxArea, base4 * w);
            System.out.println(maxArea);
    }
}
}
