package sma.house.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static sma.house.domain.AppartementTestSamples.*;
import static sma.house.domain.LocataireTestSamples.*;
import static sma.house.domain.ReglementTestSamples.*;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;
import sma.house.web.rest.TestUtil;

class LocataireTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Locataire.class);
        Locataire locataire1 = getLocataireSample1();
        Locataire locataire2 = new Locataire();
        assertThat(locataire1).isNotEqualTo(locataire2);

        locataire2.setId(locataire1.getId());
        assertThat(locataire1).isEqualTo(locataire2);

        locataire2 = getLocataireSample2();
        assertThat(locataire1).isNotEqualTo(locataire2);
    }

    @Test
    void reglementsTest() {
        Locataire locataire = getLocataireRandomSampleGenerator();
        Reglement reglementBack = getReglementRandomSampleGenerator();

        locataire.addReglements(reglementBack);
        assertThat(locataire.getReglements()).containsOnly(reglementBack);
        assertThat(reglementBack.getLocataireRef()).isEqualTo(locataire);

        locataire.removeReglements(reglementBack);
        assertThat(locataire.getReglements()).doesNotContain(reglementBack);
        assertThat(reglementBack.getLocataireRef()).isNull();

        locataire.reglements(new HashSet<>(Set.of(reglementBack)));
        assertThat(locataire.getReglements()).containsOnly(reglementBack);
        assertThat(reglementBack.getLocataireRef()).isEqualTo(locataire);

        locataire.setReglements(new HashSet<>());
        assertThat(locataire.getReglements()).doesNotContain(reglementBack);
        assertThat(reglementBack.getLocataireRef()).isNull();
    }

    @Test
    void appartementTest() {
        Locataire locataire = getLocataireRandomSampleGenerator();
        Appartement appartementBack = getAppartementRandomSampleGenerator();

        locataire.setAppartement(appartementBack);
        assertThat(locataire.getAppartement()).isEqualTo(appartementBack);

        locataire.appartement(null);
        assertThat(locataire.getAppartement()).isNull();
    }

    @Test
    void appartementRefTest() {
        Locataire locataire = getLocataireRandomSampleGenerator();
        Appartement appartementBack = getAppartementRandomSampleGenerator();

        locataire.setAppartementRef(appartementBack);
        assertThat(locataire.getAppartementRef()).isEqualTo(appartementBack);

        locataire.appartementRef(null);
        assertThat(locataire.getAppartementRef()).isNull();
    }
}
