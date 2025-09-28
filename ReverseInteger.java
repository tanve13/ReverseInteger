class Solution {
    public int reverse(int x) {
        long rev = 0;  // long use karenge overflow check ke liye
        while (x != 0) {
            int digit = x % 10;   // last digit nikalo
            rev = rev * 10 + digit; 
            x /= 10;  // last digit hata do

            // overflow check
            if (rev > Integer.MAX_VALUE || rev < Integer.MIN_VALUE) {
                return 0;
            }
        }
        return (int) rev;
    }
}

public class ReverseInteger {
    public static void main(String[] args) {
        Solution sol = new Solution();

        System.out.println(sol.reverse(123));      
        System.out.println(sol.reverse(-123));     
        System.out.println(sol.reverse(120));    
        System.out.println(sol.reverse(1534236469));
    }
}
