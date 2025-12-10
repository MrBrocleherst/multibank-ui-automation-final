/*
  Test Assignment for Company MultiBank.io
  Author: Edem Seitasanov
  Watermark: Not for distribution
*/
package com.multibank.framework.utils;

import java.util.LinkedHashMap;
import java.util.Map;

public class StringFrequency {

    /**
     * Counts characters in a string and returns them
     * in order of their first appearance.
     *
     * Example:
     *   Input:  "hello world"
     *   Output: {h=1, e=1, l=3, o=2, w=1, r=1, d=1}
     *
     * Assumptions:
     * - Case sensitive
     * - Spaces are ignored
     */
    public static Map<Character, Integer> countCharacters(String input) {
        Map<Character, Integer> freq = new LinkedHashMap<>();

        if (input == null) return freq;

        for (char ch : input.toCharArray()) {
            if (ch == ' ') continue; // ignore spaces

            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }
        return freq;
    }

    public static Map<Character, Integer> charFrequency(String s) {
        return countCharacters(s);
    }
}
