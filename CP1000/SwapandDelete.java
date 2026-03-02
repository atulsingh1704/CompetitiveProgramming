import java.util.*;
public class SwapandDelete
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int count0=0,count1=0;
            String s=sc.next();
             for(int j=0;j<s.length();j++)
            {
                if(s.charAt(j)=='1')
                {
                    count1++;
                }
                else{
                    count0++;
                }
            }
            int i;
                for( i=0;i<s.length();i++)
                {
                    if(s.charAt(i)=='1')
                    {
                        
                        if(count0>0)
                        {
                            count0--;
                        }else
                        {
                            break;}
                    }
                    else{
                        if(count1>0)
                        {
                            count1--;
                        }else
                        {
                            break;}
                    }
                    
                }
                System.out.println(s.length()-(i));
                
              
                
            
            }
        }

    }
