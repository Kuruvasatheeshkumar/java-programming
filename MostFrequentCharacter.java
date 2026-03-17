import java.util.*;

class MostFrequentCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        String S = sc.next().toLowerCase(); // handle uppercase

        int[] freq = new int[26];

        // count frequency
        for (int i = 0; i < S.length(); i++) {
            char ch = S.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                freq[ch - 'a']++;
            }
        }

        int maxFreq = 0;
        char result = 'a';

        // find most frequent (with tie handling)
        for (int i = 0; i < 26; i++) {
            if (freq[i] > maxFreq) {
                maxFreq = freq[i];
                result = (char)(i + 'a');
            }
        }

        System.out.println(result);
        sc.close();
    }
}