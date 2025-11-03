
package test;
import numberrangesummarizer.NumberRangeSummarizer;
import numberrangesummarizer.NumberRangeSummarizerImpl;

import org.junit.Test;
import java.util.*;

import static org.junit.Assert.*;

public class NumberRangeSummarizerImplTest {

    private final NumberRangeSummarizer summarizer = new NumberRangeSummarizerImpl();

    @Test
    public void testCollectValidInput() {
        Collection<Integer> result = summarizer.collect("1,3,6,7,8");
        assertEquals(Arrays.asList(1,3,6,7,8), new ArrayList<>(result));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCollectEmptyInput() {
        summarizer.collect("");
    }

    @Test
    public void testSummarizeCollection() {
        Collection<Integer> input = Arrays.asList(1,3,6,7,8,12,13,14,15,21,22,23,24,31);
        String result = summarizer.summarizeCollection(input);
        assertEquals("1, 3, 6-8, 12-15, 21-24, 31", result);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSummarizeEmptyCollection() {
        summarizer.summarizeCollection(Collections.emptyList());
    }
}
