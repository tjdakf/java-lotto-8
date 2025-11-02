package lotto;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoService lottoService = new LottoService(new RandomLottoGenerator());

        LottoController controller = new LottoController(inputView, outputView, lottoService);
        controller.run();
    }
}
