package lotto;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {
    @Test
    void 일치_개수가_6개면_1등을_반환한다() {
        assertThat(Rank.of(6, false)).isEqualTo(Rank.FIRST);
    }

    @Test
    void 일치_개수가_5개이고_보너스_번호도_일치하면_2등을_반환한다() {
        assertThat(Rank.of(5, true)).isEqualTo(Rank.SECOND);
    }

    @Test
    void 일치_개수가_5개면_3등을_반환한다() {
        assertThat(Rank.of(5, false)).isEqualTo(Rank.THIRD);
    }
}