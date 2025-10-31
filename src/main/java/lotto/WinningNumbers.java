package lotto;

import java.util.HashSet;
import java.util.List;

public class WinningNumbers {
    private final List<Integer> numbers;
    private final int bonusNumber;

    public WinningNumbers(List<Integer> numbers, int bonusNumber) {
        validateNumbers(numbers);
        validateBonusNumber(numbers, bonusNumber);
        this.numbers = numbers;
        this.bonusNumber = bonusNumber;
    }

    public int countMatches(Lotto lotto) {
        return (int) numbers.stream()
                .filter(lotto.getNumbers()::contains)
                .count();
    }

    public boolean isBonusMatched(Lotto lotto) {
        return lotto.getNumbers()
                .contains(bonusNumber);
    }

    private void validateNumbers(List<Integer> numbers) {
        validateSize(numbers);
        validateDuplication(numbers);
        validateNumberScope(numbers);
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
    }

    private void validateDuplication(List<Integer> numbers) {
        if (numbers.size() != new HashSet<>(numbers).size()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        }
    }

    private void validateNumberScope(List<Integer> numbers) {
        for (Integer number : numbers) {
            validateValueInRange(number);
        }
    }

    private void validateValueInRange(int number) {
        if (number < 1 || number > 45) {
            throw new IllegalArgumentException("[ERROR] 1~45 사이의 숫자만 유효합니다.");
        }
    }

    private void validateBonusNumber(List<Integer> numbers, int bonusNumber) {
        validateValueInRange(bonusNumber);
        validateDuplicationWithNumbers(numbers, bonusNumber);
    }

    private void validateDuplicationWithNumbers(List<Integer> numbers, int bonusNumber) {
        if (numbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
