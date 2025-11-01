package lotto;

import java.util.EnumMap;
import java.util.List;

public class LottoResult {
    private final EnumMap<Rank, Integer> results = new EnumMap<>(Rank.class);

    public LottoResult(List<Lotto> lottos, WinningNumbers winningNumbers) {
        initializeResults();
        accumulateResults(lottos, winningNumbers);
    }

    public int countOf(Rank rank) {
        return results.get(rank);
    }

    private void initializeResults() {
        for (Rank rank : Rank.values()) {
            results.put(rank, 0);
        }
    }

    private void accumulateResults(List<Lotto> lottos, WinningNumbers winningNumbers) {
        for (Lotto lotto : lottos) {
            Rank rank = Rank.of(winningNumbers.countMatches(lotto), winningNumbers.isBonusMatched(lotto));
            results.merge(rank, 1, Integer::sum);
        }
    }
}
