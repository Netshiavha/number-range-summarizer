package numberrangesummarizer;

import java.util.*;
import java.util.stream.Collectors;

public class NumberRangeSummarizerImpl implements NumberRangeSummarizer {

    @Override
    public Collection<Integer> collect(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Input string cannot be null or empty.");
        }

        try {
            return Arrays.stream(input.split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .map(Integer::parseInt)
                    .distinct()
                    .sorted()
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Input must contain only valid integers separated by commas.", e);
        }
    }

    @Override
    public String summarizeCollection(Collection<Integer> input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("Input collection cannot be null or empty.");
        }

        List<Integer> numbers = new ArrayList<>(input);
        Collections.sort(numbers);

        StringBuilder result = new StringBuilder();
        int start = numbers.get(0);
        int prev = start;

        for (int i = 1; i < numbers.size(); i++) {
            int current = numbers.get(i);
            if (current != prev + 1) {
                appendRange(result, start, prev);
                start = current;
            }
            prev = current;
        }
        appendRange(result, start, prev);

        return result.toString();
    }

    private void appendRange(StringBuilder sb, int start, int end) {
        if (sb.length() > 0) sb.append(", ");
        if (start == end) sb.append(start);
        else sb.append(start).append("-").append(end);
    }
}
