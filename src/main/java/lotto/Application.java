package lotto;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoGenerator generator = new RandomLottoGenerator();

        LottoController controller = new LottoController(inputView, outputView, generator);
        controller.run();
    }
}
