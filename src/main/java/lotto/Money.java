package lotto;

public class Money {
    private static final int LOTTO_TICKET_PRICE = 1000;
    private final int purchaseAmount;

    public Money(int purchaseAmount) {
        validate(purchaseAmount);
        this.purchaseAmount = purchaseAmount;
    }

    public int getLottoCount() {
        return purchaseAmount / LOTTO_TICKET_PRICE;
    }

    private void validate(int purchaseAmount) {
        validateNonNegative(purchaseAmount);
        validateMinPurchaseAmount(purchaseAmount);
        validateThousandUnit(purchaseAmount);
    }

    private void validateNonNegative(int purchaseAmount) {
        if (purchaseAmount < 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 음수일 수 없습니다.");
        }
    }

    private void validateMinPurchaseAmount(int purchaseAmount) {
        if (purchaseAmount < LOTTO_TICKET_PRICE) {
            throw new IllegalArgumentException("[ERROR] 최소 구입 금액은 1,000원입니다.");
        }
    }

    private void validateThousandUnit(int purchaseAmount) {
        if (purchaseAmount % LOTTO_TICKET_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1,000원 단위로 입력하여야 합니다.");
        }
    }
}
