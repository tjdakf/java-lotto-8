package lotto;

import java.util.List;

public class Lotto {
    private final LottoNumbers numbers;

    private Lotto(LottoNumbers numbers) {
        this.numbers = numbers;
    }

    public static Lotto from(List<Integer> numbers) {
        return new Lotto(new LottoNumbers(numbers));
    }

    public List<Integer> getNumbers() {
        return numbers.getNumbers();
    }
}
