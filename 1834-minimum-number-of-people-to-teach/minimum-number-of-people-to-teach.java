import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class Solution {
    public int minimumTeachings(int n, int[][] languages, int[][] friendships) {
        int m = languages.length;
        Map<Integer, Set<Integer>> userLangs = new HashMap<>();

        for (int i = 0; i < m; i++) {
            Set<Integer> set = new HashSet<>();
            for (int lang : languages[i]) {
                set.add(lang);
            }
            userLangs.put(i, set);
        }

        Set<Integer> needTeach = new HashSet<>();
        for (int[] f : friendships) {
            int u = f[0] - 1;
            int v = f[1] - 1;
            if (!sharesLanguage(userLangs.get(u), userLangs.get(v))) {
                needTeach.add(u);
                needTeach.add(v);
            }
        }

        if (needTeach.isEmpty()) {
            return 0;
        }

        int[] langCount = new int[n + 1];
        int maxKnown = 0;

        for (int user : needTeach) {
            for (int lang : userLangs.get(user)) {
                langCount[lang]++;
                if (langCount[lang] > maxKnown) {
                    maxKnown = langCount[lang];
                }
            }
        }

        return needTeach.size() - maxKnown;
    }

    private boolean sharesLanguage(Set<Integer> a, Set<Integer> b) {
        if (a.size() > b.size()) {
            Set<Integer> tmp = a;
            a = b;
            b = tmp;
        }
        for (int lang : a) {
            if (b.contains(lang)) {
                return true;
            }
        }
        return false;
    }
}