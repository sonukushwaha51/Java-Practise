package complexity;

import java.util.Arrays;

public class TotalAlternateHit {

    public static void main(String[] args) {
        int totalRange = 10;
        int totalHits = findTotalHits(totalRange);
        System.out.println(totalHits);
    }

    static int findTotalHits(int totalRange) {
        int remaining = totalRange;
        boolean[] hit = new boolean[totalRange + 1];
        Arrays.fill(hit, true);
        hit[0] = false;

        int totalHit = 0;

        while (remaining > 1) {
            boolean skip = false;
            for (int i = 1; i <= totalRange; i++) {
                if(hit[i]) {
                    if (!skip) {
                        totalHit += i;
                        remaining--;
                        hit[i] = false;
                    }
                    skip = !skip;
                }
            }
        }

        return totalHit;
    }
}
