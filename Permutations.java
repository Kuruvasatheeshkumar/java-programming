import java.util.*;

class Permutations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.next().toLowerCase();
        char[] chars = str.toCharArray();
        Arrays.sort(chars);

        permute(chars, new boolean[chars.length], "");
    }

    static void permute(char[] chars, boolean[] used, String result) {
        if (result.length() == chars.length) {
            System.out.println(result);
            return;
        }

        for (int i = 0; i < chars.length; i++) {

            // skip used characters
            if (used[i]) continue;

            // skip duplicates
            if (i > 0 && chars[i] == chars[i - 1] && !used[i - 1]) continue;

            used[i] = true;
            permute(chars, used, result + chars[i]);
            used[i] = false;
        }
    }
}