package algorithmProblems;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class IsPalindrome {

    public boolean isPalindrome(int x){
        if (x < 0) return false;
        if (x == 0) return true;

        String number = Integer.valueOf(x).toString();
        String reversedNumber = new StringBuilder(number).reverse().toString();
        return number.equals(reversedNumber);
    }
}
