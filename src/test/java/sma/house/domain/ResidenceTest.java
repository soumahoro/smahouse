package sma.house.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static sma.house.domain.AppartementTestSamples.*;
import static sma.house.domain.ProprietaireTestSamples.*;
import static sma.house.domain.ResidenceTestSamples.*;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;
import sma.house.web.rest.TestUtil;

class ResidenceTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Residence.class);
        Residence residence1 = getResidenceSample1();
        Residence residence2 = new Residence();
        assertThat(residence1).isNotEqualTo(residence2);

        residence2.setId(residence1.getId());
        assertThat(residence1).isEqualTo(residence2);

        residence2 = getResidenceSample2();
        assertThat(residence1).isNotEqualTo(residence2);
    }

    @Test
    void appartementsTest() {
        Residence residence = getResidenceRandomSampleGenerator();
        Appartement appartementBack = getAppartementRandomSampleGenerator();

        residence.addAppartements(appartementBack);
        assertThat(residence.getAppartements()).containsOnly(appartementBack);
        assertThat(appartementBack.getResidenceRef()).isEqualTo(residence);

        residence.removeAppartements(appartementBack);
        assertThat(residence.getAppartements()).doesNotContain(appartementBack);
        assertThat(appartementBack.getResidenceRef()).isNull();

        residence.appartements(new HashSet<>(Set.of(appartementBack)));
        assertThat(residence.getAppartements()).containsOnly(appartementBack);
        assertThat(appartementBack.getResidenceRef()).isEqualTo(residence);

        residence.setAppartements(new HashSet<>());
        assertThat(residence.getAppartements()).doesNotContain(appartementBack);
        assertThat(appartementBack.getResidenceRef()).isNull();
    }

    @Test
    void proprietaireTest() {
        Residence residence = getResidenceRandomSampleGenerator();
        Proprietaire proprietaireBack = getProprietaireRandomSampleGenerator();

        residence.setProprietaire(proprietaireBack);
        assertThat(residence.getProprietaire()).isEqualTo(proprietaireBack);

        residence.proprietaire(null);
        assertThat(residence.getProprietaire()).isNull();
    }

    @Test
    void proprietaireRefTest() {
        Residence residence = getResidenceRandomSampleGenerator();
        Proprietaire proprietaireBack = getProprietaireRandomSampleGenerator();

        residence.setProprietaireRef(proprietaireBack);
        assertThat(residence.getProprietaireRef()).isEqualTo(proprietaireBack);

        residence.proprietaireRef(null);
        assertThat(residence.getProprietaireRef()).isNull();
    }
}
