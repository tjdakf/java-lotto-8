package lotto;

public enum Rank {
    FIRST(2000000000),
    SECOND(30000000),
    THIRD(1500000),
    FOURTH(50000),
    FIFTH(5000),
    NONE(0);

    private final int prize;

    Rank(int prize) {
        this.prize = prize;
    }

    public static Rank of(int matchCount, boolean isBonusMatched) {
        if (matchCount == 6) return FIRST;
        if (matchCount == 5 && isBonusMatched) return SECOND;
        if (matchCount == 5) return THIRD;
        if (matchCount == 4) return FOURTH;
        if (matchCount == 3) return FIFTH;
        return NONE;
    }

    public int getPrize() {
        return prize;
    }
}
