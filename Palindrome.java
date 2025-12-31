/** Checks if a given string is a palindrome. */
public class Palindrome {

	public static void main(String[]args) {
    	System.out.println(isPalindrome(args[0]));
    }
	
	/** Checks if the given string is a palindrome. */
	public static boolean isPalindrome(String s) {

		if (s.length() <= 1) {
			return true;
		}
		
		char c1 = s.charAt(0);
		char c2 = s.charAt(s.length() - 1);

		if (c1 == c2) {
			String n = s.substring(1, s.length() - 1);
			return isPalindrome(n);
		}

		return false;
    }
}