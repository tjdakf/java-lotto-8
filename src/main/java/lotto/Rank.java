package lotto;

public enum Rank {
    FIRST, SECOND, THIRD, FOURTH, FIFTH, NONE;

    public static Rank of(int matchCount, boolean isBonusMatched) {
        if (matchCount == 5 && isBonusMatched) return SECOND;
        if (matchCount == 5) return THIRD;
        if (matchCount == 4) return FOURTH;
        return FIRST;
    }
}
