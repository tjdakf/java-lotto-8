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
        Money money = new Money(inputView.readPurchaseAmount());
        outputView.printLottoCount(money.getLottoCount());

        List<Lotto> lottos = generator.generate(money.getLottoCount());
        outputView.printLottos(lottos);

        WinningNumbers winningNumbers = new WinningNumbers(inputView.readWinningNumbers(), inputView.readBonusNumber());
        LottoResult result = new LottoResult(lottos, winningNumbers, money);
        outputView.printStatistics(result);
    }
}
