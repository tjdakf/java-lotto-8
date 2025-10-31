package lotto;

public enum Rank {
    FIRST, SECOND, THIRD, FOURTH, FIFTH, NONE;

    public static Rank of(int matchCount) {
        if (matchCount == 5) {
            return THIRD;
        }
        return FIRST;
    }
}
