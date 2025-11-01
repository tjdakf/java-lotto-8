package lotto;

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

        WinningNumbers winningNumbers = new WinningNumbers(readWinningNumbers(), readBonusNumber());
        LottoResult result = new LottoResult(lottos, winningNumbers, money);
        outputView.printStatistics(result);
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

    private List<Integer> readWinningNumbers() {
        outputView.printWinningNumbersMessage();
        while (true) {
            try {
                return inputView.readWinningNumbers();
            } catch (IllegalArgumentException e) {
                outputView.printExceptionMessage(e.getMessage());
            }
        }
    }

    private int readBonusNumber() {
        outputView.printBonusNumberMessage();
        while (true) {
            try {
                return inputView.readBonusNumber();
            } catch (IllegalArgumentException e) {
                outputView.printExceptionMessage(e.getMessage());
            }
        }
    }
}
