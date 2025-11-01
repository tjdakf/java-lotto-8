package lotto;

public enum Rank {
    FIRST(6, 2000000000, false),
    SECOND(5, 30000000, true),
    THIRD(5, 1500000, false),
    FOURTH(4, 50000, false),
    FIFTH(3, 5000, false),
    NONE(0, 0, false);

    private final int matchedCount;
    private final int prize;
    private final boolean isBonusMatched;

    Rank(int matchedCount, int prize, boolean isBonusMatched) {
        this.matchedCount = matchedCount;
        this.prize = prize;
        this.isBonusMatched = isBonusMatched;
    }

    public static Rank of(int matchCount, boolean isBonusMatched) {
        if (matchCount == 6) return FIRST;
        if (matchCount == 5 && isBonusMatched) return SECOND;
        if (matchCount == 5) return THIRD;
        if (matchCount == 4) return FOURTH;
        if (matchCount == 3) return FIFTH;
        return NONE;
    }

    public String bonusText() {
        if (isBonusMatched) {
            return ", 보너스 볼 일치";
        }
        return "";
    }

    public int getMatchedCount() {
        return matchedCount;
    }

    public int getPrize() {
        return prize;
    }

    public boolean getBonusMatched() {
        return isBonusMatched;
    }
}
