package lotto;

public enum Rank {
    FIRST, SECOND, THIRD, FOURTH, FIFTH, NONE;

    public static Rank of(int matchCount, boolean isBonusMatched) {
        if (matchCount == 6) return FIRST;
        if (matchCount == 5 && isBonusMatched) return SECOND;
        if (matchCount == 5) return THIRD;
        if (matchCount == 4) return FOURTH;
        if (matchCount == 3) return FIFTH;
        return NONE;
    }
}
