package sma.house.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static sma.house.domain.ReglementTestSamples.*;
import static sma.house.domain.UtilidateurTestSamples.*;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;
import sma.house.web.rest.TestUtil;

class UtilidateurTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Utilidateur.class);
        Utilidateur utilidateur1 = getUtilidateurSample1();
        Utilidateur utilidateur2 = new Utilidateur();
        assertThat(utilidateur1).isNotEqualTo(utilidateur2);

        utilidateur2.setId(utilidateur1.getId());
        assertThat(utilidateur1).isEqualTo(utilidateur2);

        utilidateur2 = getUtilidateurSample2();
        assertThat(utilidateur1).isNotEqualTo(utilidateur2);
    }

    @Test
    void reglementsTest() {
        Utilidateur utilidateur = getUtilidateurRandomSampleGenerator();
        Reglement reglementBack = getReglementRandomSampleGenerator();

        utilidateur.addReglements(reglementBack);
        assertThat(utilidateur.getReglements()).containsOnly(reglementBack);
        assertThat(reglementBack.getUtilidateurRef()).isEqualTo(utilidateur);

        utilidateur.removeReglements(reglementBack);
        assertThat(utilidateur.getReglements()).doesNotContain(reglementBack);
        assertThat(reglementBack.getUtilidateurRef()).isNull();

        utilidateur.reglements(new HashSet<>(Set.of(reglementBack)));
        assertThat(utilidateur.getReglements()).containsOnly(reglementBack);
        assertThat(reglementBack.getUtilidateurRef()).isEqualTo(utilidateur);

        utilidateur.setReglements(new HashSet<>());
        assertThat(utilidateur.getReglements()).doesNotContain(reglementBack);
        assertThat(reglementBack.getUtilidateurRef()).isNull();
    }
}
