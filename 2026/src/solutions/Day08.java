package src.solutions;

import src.meta.DayTemplate;

import java.util.Scanner;

public class Day08 extends DayTemplate {

    /** Part 2 reads the password 100 trillion letters further along. */
    private static final long PART2_OFFSET = 100_000_000_000_000L;

    public String solve(boolean part1, Scanner in) {
        String seed = value(in.nextLine());
        long start = Long.parseLong(value(in.nextLine())) - 1; // the input counts from 1
        int length = Integer.parseInt(value(in.nextLine()));
        if (!part1) {
            start += PART2_OFFSET;
        }
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < length; i++) {
            password.append(letterAt(seed, start + i));
        }
        return password.toString();
    }

    /** The text after the colon in a line like "Password start: 1485". */
    private String value(String line) {
        return line.substring(line.indexOf(':') + 1).trim();
    }

    /**
     * The letter at position p (counting from 0) of the extended string, without building it.
     * Step k (counting from 0) appends letters k..2k in reverse, as a block of k + 1 letters
     * starting at position seed.length() + k(k+1)/2. Letter i of that block is a copy of letter
     * 2k - i, which is always earlier in the string, so follow the copies back until p lands
     * in the seed. Each jump takes p to about the square root of 8p, so it takes a handful.
     */
    private char letterAt(String seed, long p) {
        int n = seed.length();
        while (p >= n) {
            // The block holding p: the largest k with n + k(k+1)/2 <= p.
            long k = (long) ((Math.sqrt(8.0 * (p - n) + 1) - 1) / 2);
            while (n + k * (k + 1) / 2 > p) {
                k--; // correct any floating-point rounding
            }
            while (n + (k + 1) * (k + 2) / 2 <= p) {
                k++;
            }
            long i = p - (n + k * (k + 1) / 2);
            p = 2 * k - i;
        }
        return seed.charAt((int) p);
    }
}
