package lotto;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoGenerator generator;

    public LottoController(InputView inputView, OutputView outputView, LottoGenerator generator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.generator = generator;
    }

    public void run() {
        Money money = readMoney();
        outputView.printLottoCount(money.getLottoCount());

        List<Lotto> lottos = generator.generate(money.getLottoCount());
        outputView.printLottos(lottos);

        WinningNumbers winningNumbers = createWinningNumbers();
        LottoResult result = new LottoResult(lottos, winningNumbers, money);
        outputView.printStatistics(result, getRanksForDisplay());
    }

    private Money readMoney() {
        outputView.printPurchaseAmountMessage();
        while (true) {
            try {
                return new Money(inputView.readPurchaseAmount());
            } catch (IllegalArgumentException e) {
                outputView.printExceptionMessage(e.getMessage());
            }
        }
    }

    private WinningNumbers createWinningNumbers() {
        return readBonusNumber(readWinningNumbers());
    }

    private LottoNumbers readWinningNumbers() {
        outputView.printWinningNumbersMessage();
        while (true) {
            try {
                return new LottoNumbers(inputView.readWinningNumbers());
            } catch (IllegalArgumentException e) {
                outputView.printExceptionMessage(e.getMessage());
            }
        }
    }

    private WinningNumbers readBonusNumber(LottoNumbers numbers) {
        outputView.printBonusNumberMessage();
        while (true) {
            try {
                return new WinningNumbers(numbers, new BonusNumber(inputView.readBonusNumber()));
            } catch (IllegalArgumentException e) {
                outputView.printExceptionMessage(e.getMessage());
            }
        }
    }

    private List<Rank> getRanksForDisplay() {
        return Arrays.stream(Rank.values())
                .filter(rank -> rank != Rank.NONE)
                .sorted(Comparator.comparingInt(Rank::getMatchedCount)
                        .thenComparing(Rank::getBonusMatched))
                .toList();
    }
}
