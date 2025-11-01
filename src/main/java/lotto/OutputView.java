package lotto;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class OutputView {
    public void printPurchaseAmountMessage() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public void printLottoCount(int count) {
        System.out.printf("\n%d개를 구매했습니다.\n", count);
    }

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
        System.out.println();
    }

    public void printWinningNumbersMessage() {
        System.out.println("당첨 번호를 입력해 주세요.");
    }

    public void printBonusNumberMessage() {
        System.out.println("보너스 번호를 입력해 주세요.");
    }

    public void printExceptionMessage(String message) {
        System.out.println(message);
    }

    public void printStatistics(LottoResult result) {
        System.out.println("\n당첨 통계\n---");
        printResult(result);
        printProfitRate(result);
    }

    private void printResult(LottoResult result) {
        Arrays.stream(Rank.values())
                .filter(rank -> rank != Rank.NONE)
                .sorted(Comparator.comparingInt(Rank::getMatchedCount)
                        .thenComparing(Rank::getBonusMatched))
                .forEach(rank -> System.out.printf("%d개 일치%s (%,d원) - %d개%n",
                        rank.getMatchedCount(),
                        rank.bonusText(),
                        rank.getPrize(),
                        result.countOf(rank)
                ));
    }

    private void printProfitRate(LottoResult result) {
        System.out.printf("총 수익률은 %,.1f%%입니다.\n", result.calculateProfitRate());
    }
}
