/*
  Test Assignment for Company MultiBank.io
  Author: Edem Seitasanov
  Watermark: Not for distribution
*/
package com.multibank.tests;

import com.multibank.framework.utils.StringFrequency;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

/*
 * This test checks if the character frequency is correct.
 */
public class StringFrequencyTest {

    @Test
    public void testCharFrequency() {
        String s = "hello world";
        Map<Character, Integer> freq = StringFrequency.charFrequency(s);
        Assert.assertEquals((int)freq.get('h'), 1);
        Assert.assertEquals((int)freq.get('e'), 1);
        Assert.assertEquals((int)freq.get('l'), 3);
        Assert.assertEquals((int)freq.get('o'), 2);
        Assert.assertEquals((int)freq.get('w'), 1);
        Assert.assertEquals((int)freq.get('r'), 1);
        Assert.assertEquals((int)freq.get('d'), 1);
    }
}
