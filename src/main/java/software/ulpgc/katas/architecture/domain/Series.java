package software.ulpgc.katas.architecture.domain;

import java.util.Arrays;

public record Series(int[] values) {
    public Series put(int x) {
        int[] newValues = Arrays.copyOf(values, values.length + 1);
        newValues[values.length] = x;
        return new Series(newValues);
    }

    public int last() {
        return values[values.length - 1];
    }
}
