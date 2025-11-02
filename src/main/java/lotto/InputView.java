package lotto;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;

public class InputView {
    public int readPurchaseAmount() {
        try {
            return Integer.parseInt(Console.readLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입금액은 숫자만 입력할 수 있습니다.");
        }
    }

    public List<Integer> readWinningNumbers() {
        try {
            return Arrays.stream(Console.readLine()
                    .split(",", -1)) // -1: 마지막 쉼표 이후 빈 문자열까지 포함하여 반환
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자와 구분자(,)로 입력하여야 합니다.");
        }
    }

    public int readBonusNumber() {
        try {
            return Integer.parseInt(Console.readLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자만 입력할 수 있습니다.");
        }
    }
}
