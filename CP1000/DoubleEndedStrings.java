import java.util.*;
public class DoubleEndedStrings {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            String s1=sc.next();
            String s2=sc.next();
            int count=s1.length() + s2.length() ;
            int[][] dp = new int[s1.length() + 1][s2.length() + 1];
            int maxLen = 0;
            int endIndex = 0;

        // Build the DP table
        for (int i = 1; i <= s1.length(); i++) {
            for (int j = 1; j <= s2.length(); j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;

                    if (dp[i][j] > maxLen) {
                        maxLen = dp[i][j];
                        endIndex = i;
                    }
                }
            }
        }
        
        //   // Extract the longest common substring
        //  String ans= s1.substring(endIndex - maxLen, endIndex);
        //  count-=2*ans.length();
          System.out.println(count-maxLen);
        }
    }
}
    

