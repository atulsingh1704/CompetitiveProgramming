import java.util.Scanner;

public class MoveBrackets {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
            int t=sc.nextInt();
            while(t-->0)
            {
                int len=sc.nextInt();
                String s=sc.next();
                //Variables that are hgoing to be used
                int counter=0,countMoves=0;
                for(int i=0;i<len;i++)
                {
                    if(s.charAt(i)=='(')
                    {
                        counter++;
                    }
                    else
                    {
                        counter--;
                    }
                    if(counter<0)
                    {
                        countMoves++;
                        counter++;
                    }
                }
                System.out.println(countMoves);
            }
    }
}
