package lotto;

public enum Rank {
    FIRST, SECOND, THIRD, FOURTH, FIFTH, NONE;

    public static Rank of(int matchCount) {
        return FIRST;
    }
}
