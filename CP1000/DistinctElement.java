import java.util.*;
public class DistinctElement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int l=sc.nextInt();
        String s=sc.next();
        int maxSum=0,sum=0;
        
        HashSet<Character>ch1=new HashSet<>();
        HashSet<Character>ch2=new HashSet<>();
        int maxCount1[]=new int[l];
        int maxCount2[]=new int[l];
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            ch1.add(ch);
            maxCount1[i]=ch1.size();
            }
            for (int i = s.length()-1;i>=0; i--) {
                char ch = s.charAt(i);
                ch2.add(ch);
                maxCount2[i]=ch2.size();
            }
            maxSum=2;
            for(int i=1;i<=l-1;i++)
              {  sum=maxCount1[i-1]+maxCount2[i];
                maxSum=Math.max(maxSum, sum);
               // System.out.print(maxSum+" ");
              }


                System.out.println(maxSum);
                }


        }
    
    }
