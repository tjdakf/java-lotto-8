package lotto;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class OutputView {
    public void printLottoCount(int count) {
        System.out.printf("\n%d개를 구매했습니다.\n", count);
    }

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printStatistics(LottoResult result) {
        System.out.println("\n당첨 통계\n---");
        Arrays.stream(Rank.values())
                .filter(rank -> rank != Rank.NONE)
                .sorted(Comparator.comparingInt(Rank::getMatchedCount))
                .forEach(rank -> System.out.printf("%d개 일치%s (%,d원) - %d개%n",
                        rank.getMatchedCount(),
                        rank.bonusText(),
                        rank.getPrize(),
                        result.countOf(rank)
                ));
    }
}
