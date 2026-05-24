package algorithmProblems;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class IsPalindromeTest {

    public final IsPalindrome isPalindrome = new IsPalindrome();

    @Test
    void shouldReturnTrueForPalindrome(){
        Assertions.assertTrue(isPalindrome.isPalindrome(121));
    }

    @Test
    void shouldReturnFalseForNotPalindrome(){
        Assertions.assertFalse(isPalindrome.isPalindrome(123));
        Assertions.assertFalse(isPalindrome.isPalindrome(-121));
    }
}