import java.util.*;
public class TungTung
{
static String canBeHeard(String p, String s) {
    int i = 0, j = 0;
    while (i < p.length() && j < s.length()) {
        if (s.charAt(j) != p.charAt(i)) {
            return "NO";
        }
        j++;
        if (j < s.length() && s.charAt(j) == p.charAt(i)) {
            j++; 
        }
        i++;
    }
    if (i == p.length() && j == s.length()) {
        return "YES";
    } else {
        return "NO";
    }
}

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = Integer.parseInt(sc.nextLine());
    while (t-- > 0) {
        String p = sc.nextLine();
        String s = sc.nextLine();
        System.out.println(canBeHeard(p, s));
    }
    sc.close();
}
}