public class recursionPractice {
    public static void main(String[] args) {
        print(1);
    }
    static void print(int n)
    {
        if(n==10)
        {
            return;
        }
        System.out.println(n);
        print(n+1);
        System.out.println(n);
    }
    
}
