package lotto;

public class WinningNumbers {
    private final LottoNumbers numbers;
    private final BonusNumber bonus;

    public WinningNumbers(LottoNumbers numbers, BonusNumber bonus) {
        validateDuplication(numbers, bonus);
        this.numbers = numbers;
        this.bonus = bonus;
    }

    public int countMatches(Lotto lotto) {
        return (int) numbers.getNumbers().stream()
                .filter(lotto.getNumbers()::contains)
                .count();
    }

    public boolean isBonusMatched(Lotto lotto) {
        return lotto.getNumbers()
                .contains(bonus.getNumber());
    }

    private void validateDuplication(LottoNumbers numbers, BonusNumber bonus) {
        if (numbers.getNumbers()
                .contains(bonus.getNumber())) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
