,Integer
import java.util.HashMap;
import java.util.Scanner;

public class Main {

    public static void findFirstNonRepeating(String s) {
        HashMap<Character, Integer> freqMap = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            freqMap.put(ch, freqMap.getOrDefault(ch, 0) + 1);
        }
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (freqMap.get(ch) == 1) {
                System.out.println("First non-repeating character: '" + ch + "' at index " + i);
                return;
            }
        }

        System.out.println("No non-repeating character found.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        findFirstNonRepeating(input);
    }
}