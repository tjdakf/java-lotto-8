package lotto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        Money money = new Money(200000);
        System.out.println(money.getLottoCount() + "개를 구매했습니다.");

        LottoGenerator generator = new RandomLottoGenerator();
        List<Lotto> lottos = generator.generate(money.getLottoCount());

        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }

        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        LottoResult result = new LottoResult(lottos, winningNumbers, money);

        System.out.println("\n당첨 통계\n---");
        System.out.printf("3개 일치 (5,000)원 - %d개\n", result.countOf(Rank.FIFTH));
        System.out.printf("4개 일치 (50,000)원 - %d개\n", result.countOf(Rank.FOURTH));
        System.out.printf("5개 일치 (1,500,000)원 - %d개\n", result.countOf(Rank.THIRD));
        System.out.printf("5개 일치 (30,000,000)원 - %d개\n", result.countOf(Rank.SECOND));
        System.out.printf("6개 일치 (2,000,000,000)원 - %d개\n", result.countOf(Rank.FIRST));
        System.out.printf("총 수익율은 %.1f%%입니다.\n", result.calculateProfitRate());

    }
}
