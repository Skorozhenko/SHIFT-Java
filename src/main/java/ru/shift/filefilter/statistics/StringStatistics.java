package ru.shift.filefilter.statistics;

public final class StringStatistics {

    private long count = 0;
    private Integer minLen = null;
    private Integer maxLen = null;

    public void accept(String s) {
        if (s == null) return;

        count++;
        int len = s.length();

        if (minLen == null || len < minLen) minLen = len;
        if (maxLen == null || len > maxLen) maxLen = len;
    }

    public long count() {
        return count;
    }

    public Integer minLen() {
        return minLen;
    }

    public Integer maxLen() {
        return maxLen;
    }
}