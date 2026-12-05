import java.util.*;


class Scrambled_String{
   static Map<String, Boolean> map = new HashMap<>();
    static boolean isScramble(String a,String b)
    {
        if(a.equals(b)) return true;

        if(a.length() == 0 && b.length() == 0) return true;

        return Solve(a, b, map);
    }

    static boolean Solve(String a, String b, Map<String, Boolean> map)
    {
        if(a.equals(b))return true;

        if(a.length() <= 1)return false;

        String key = a + " " + b;
        if(map.containsKey(key)) return map.get(key);


        int n = a.length();
        boolean ans = false;

        for(int i=1;i<n;i++)
        {
            boolean swapped = (Solve(a.substring(0, i), b.substring(n - i, n), map) 
            && Solve(a.substring(i, n), b.substring(0, n - i), map));

            boolean notSwapped = (Solve(a.substring(0, i), b.substring(0, i), map) 
            && Solve(a.substring(i, n), b.substring(i, n), map));

            if(swapped || notSwapped)
            {
                ans = true;
                break;
            }
        }
        map.put(key, ans);
        return ans; 
    }
}