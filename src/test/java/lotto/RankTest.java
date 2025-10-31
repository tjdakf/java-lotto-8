package lotto;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {
    @Test
    void 일치_개수가_6개면_1등을_반환한다() {
        assertThat(Rank.of(6)).isEqualTo(Rank.FIRST);
    }
}