import java.util.*;
public class Divisibleby25 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); 
        int t=sc.nextInt();
        while(t-->0){
            long n=sc.nextLong();
            String s=String.valueOf(n);
            int countMovesfor0=0;
            int countMovesfor5=0;
            
           boolean flag=false;
           boolean check0=false;
           boolean check5=false;
           int len=s.length();
           for(int i=s.length()-1;i>=0;i--)
           {
            if(s.charAt(i)=='0'&&check0==false)
               {
                
                for(int j=i-1;j>=0;j--)
                {
                    
                    if(s.charAt(j)=='0'||s.charAt(j)=='5')
                    {
                        check0=true;
                        countMovesfor0=len-j-2;
                        break;
                    } 
                   
                }
               
            }
            
            if(s.charAt(i)=='5'&&check5==false)
               {
                for(int j=i-1;j>=0;j--)
                {
                    if(s.charAt(j)=='2'||s.charAt(j)=='7')
                    {
                        countMovesfor5=len-j-2;
                        check5=true;
                        break;
                    }
                    
                }
            }
            if(check0==true&&check5==true)
            {
                break;
            }
        }
            
            if(check0==false){
                System.out.println(countMovesfor5);
            }
            else if(check5==false)
            {
                System.out.println(countMovesfor0);
            }
            else{
                System.out.println(Math.min(countMovesfor0,countMovesfor5 ));
            }
        }
       
}
    }

           
                
                    
                
               
 

