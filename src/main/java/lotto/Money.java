package lotto;

public class Money {
    private final int purchaseAmount;

    public Money(int purchaseAmount) {
        validate(purchaseAmount);
        this.purchaseAmount = purchaseAmount;
    }

    private void validate(int purchasePrice) {
        if ((purchasePrice % 1000) != 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1,000원 단위로 입력하여야 합니다.");
        }
    }
}
