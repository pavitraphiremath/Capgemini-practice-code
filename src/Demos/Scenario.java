package Demos;
import java.util.*;


public class Scenario {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter main string: ");
        String S = sc.nextLine();

        System.out.print("Enter number of patterns: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        String[] P = new String[n];
        System.out.println("Enter patterns:");
        for (int i = 0; i < n; i++) {
            P[i] = sc.nextLine();
        }

        String result = findShortestWindow(S, P);
        System.out.println("Shortest window: " + result);
    }

    static String findShortestWindow(String s, String[] patterns) {
        int n = s.length();
        int minLen = Integer.MAX_VALUE;
        String ans = "-1";

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
                String sub = s.substring(i, j);
                if (containsAll(sub, patterns)) {
                    if (sub.length() < minLen) {
                        minLen = sub.length();
                        ans = sub;
                    }
                }
            }
        }
        return ans;
    }

    static boolean containsAll(String sub, String[] patterns) {
        for (String p : patterns) {
            if (!sub.contains(p)) {
                return false;
            }
        }
        return true;
    }
}
