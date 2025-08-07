package sma.house.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static sma.house.domain.ProprietaireTestSamples.*;
import static sma.house.domain.ResidenceTestSamples.*;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;
import sma.house.web.rest.TestUtil;

class ProprietaireTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Proprietaire.class);
        Proprietaire proprietaire1 = getProprietaireSample1();
        Proprietaire proprietaire2 = new Proprietaire();
        assertThat(proprietaire1).isNotEqualTo(proprietaire2);

        proprietaire2.setId(proprietaire1.getId());
        assertThat(proprietaire1).isEqualTo(proprietaire2);

        proprietaire2 = getProprietaireSample2();
        assertThat(proprietaire1).isNotEqualTo(proprietaire2);
    }

    @Test
    void residencesTest() {
        Proprietaire proprietaire = getProprietaireRandomSampleGenerator();
        Residence residenceBack = getResidenceRandomSampleGenerator();

        proprietaire.addResidences(residenceBack);
        assertThat(proprietaire.getResidences()).containsOnly(residenceBack);
        assertThat(residenceBack.getProprietaireRef()).isEqualTo(proprietaire);

        proprietaire.removeResidences(residenceBack);
        assertThat(proprietaire.getResidences()).doesNotContain(residenceBack);
        assertThat(residenceBack.getProprietaireRef()).isNull();

        proprietaire.residences(new HashSet<>(Set.of(residenceBack)));
        assertThat(proprietaire.getResidences()).containsOnly(residenceBack);
        assertThat(residenceBack.getProprietaireRef()).isEqualTo(proprietaire);

        proprietaire.setResidences(new HashSet<>());
        assertThat(proprietaire.getResidences()).doesNotContain(residenceBack);
        assertThat(residenceBack.getProprietaireRef()).isNull();
    }
}
