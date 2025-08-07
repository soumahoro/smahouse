package sma.house.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static sma.house.domain.MoiTestSamples.*;
import static sma.house.domain.ReglementTestSamples.*;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;
import sma.house.web.rest.TestUtil;

class MoiTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Moi.class);
        Moi moi1 = getMoiSample1();
        Moi moi2 = new Moi();
        assertThat(moi1).isNotEqualTo(moi2);

        moi2.setId(moi1.getId());
        assertThat(moi1).isEqualTo(moi2);

        moi2 = getMoiSample2();
        assertThat(moi1).isNotEqualTo(moi2);
    }

    @Test
    void reglementsTest() {
        Moi moi = getMoiRandomSampleGenerator();
        Reglement reglementBack = getReglementRandomSampleGenerator();

        moi.addReglements(reglementBack);
        assertThat(moi.getReglements()).containsOnly(reglementBack);
        assertThat(reglementBack.getMoiRef()).isEqualTo(moi);

        moi.removeReglements(reglementBack);
        assertThat(moi.getReglements()).doesNotContain(reglementBack);
        assertThat(reglementBack.getMoiRef()).isNull();

        moi.reglements(new HashSet<>(Set.of(reglementBack)));
        assertThat(moi.getReglements()).containsOnly(reglementBack);
        assertThat(reglementBack.getMoiRef()).isEqualTo(moi);

        moi.setReglements(new HashSet<>());
        assertThat(moi.getReglements()).doesNotContain(reglementBack);
        assertThat(reglementBack.getMoiRef()).isNull();
    }
}
