package sma.house.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static sma.house.domain.AppartementTestSamples.*;
import static sma.house.domain.LocataireTestSamples.*;
import static sma.house.domain.ResidenceTestSamples.*;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;
import sma.house.web.rest.TestUtil;

class AppartementTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Appartement.class);
        Appartement appartement1 = getAppartementSample1();
        Appartement appartement2 = new Appartement();
        assertThat(appartement1).isNotEqualTo(appartement2);

        appartement2.setId(appartement1.getId());
        assertThat(appartement1).isEqualTo(appartement2);

        appartement2 = getAppartementSample2();
        assertThat(appartement1).isNotEqualTo(appartement2);
    }

    @Test
    void locatairesTest() {
        Appartement appartement = getAppartementRandomSampleGenerator();
        Locataire locataireBack = getLocataireRandomSampleGenerator();

        appartement.addLocataires(locataireBack);
        assertThat(appartement.getLocataires()).containsOnly(locataireBack);
        assertThat(locataireBack.getAppartementRef()).isEqualTo(appartement);

        appartement.removeLocataires(locataireBack);
        assertThat(appartement.getLocataires()).doesNotContain(locataireBack);
        assertThat(locataireBack.getAppartementRef()).isNull();

        appartement.locataires(new HashSet<>(Set.of(locataireBack)));
        assertThat(appartement.getLocataires()).containsOnly(locataireBack);
        assertThat(locataireBack.getAppartementRef()).isEqualTo(appartement);

        appartement.setLocataires(new HashSet<>());
        assertThat(appartement.getLocataires()).doesNotContain(locataireBack);
        assertThat(locataireBack.getAppartementRef()).isNull();
    }

    @Test
    void residenceTest() {
        Appartement appartement = getAppartementRandomSampleGenerator();
        Residence residenceBack = getResidenceRandomSampleGenerator();

        appartement.setResidence(residenceBack);
        assertThat(appartement.getResidence()).isEqualTo(residenceBack);

        appartement.residence(null);
        assertThat(appartement.getResidence()).isNull();
    }

    @Test
    void residenceRefTest() {
        Appartement appartement = getAppartementRandomSampleGenerator();
        Residence residenceBack = getResidenceRandomSampleGenerator();

        appartement.setResidenceRef(residenceBack);
        assertThat(appartement.getResidenceRef()).isEqualTo(residenceBack);

        appartement.residenceRef(null);
        assertThat(appartement.getResidenceRef()).isNull();
    }
}
