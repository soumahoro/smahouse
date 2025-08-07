package sma.house.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static sma.house.domain.LocataireTestSamples.*;
import static sma.house.domain.MoiTestSamples.*;
import static sma.house.domain.ReglementTestSamples.*;
import static sma.house.domain.UtilidateurTestSamples.*;

import org.junit.jupiter.api.Test;
import sma.house.web.rest.TestUtil;

class ReglementTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Reglement.class);
        Reglement reglement1 = getReglementSample1();
        Reglement reglement2 = new Reglement();
        assertThat(reglement1).isNotEqualTo(reglement2);

        reglement2.setId(reglement1.getId());
        assertThat(reglement1).isEqualTo(reglement2);

        reglement2 = getReglementSample2();
        assertThat(reglement1).isNotEqualTo(reglement2);
    }

    @Test
    void locataireTest() {
        Reglement reglement = getReglementRandomSampleGenerator();
        Locataire locataireBack = getLocataireRandomSampleGenerator();

        reglement.setLocataire(locataireBack);
        assertThat(reglement.getLocataire()).isEqualTo(locataireBack);

        reglement.locataire(null);
        assertThat(reglement.getLocataire()).isNull();
    }

    @Test
    void moiTest() {
        Reglement reglement = getReglementRandomSampleGenerator();
        Moi moiBack = getMoiRandomSampleGenerator();

        reglement.setMoi(moiBack);
        assertThat(reglement.getMoi()).isEqualTo(moiBack);

        reglement.moi(null);
        assertThat(reglement.getMoi()).isNull();
    }

    @Test
    void utilidateurTest() {
        Reglement reglement = getReglementRandomSampleGenerator();
        Utilidateur utilidateurBack = getUtilidateurRandomSampleGenerator();

        reglement.setUtilidateur(utilidateurBack);
        assertThat(reglement.getUtilidateur()).isEqualTo(utilidateurBack);

        reglement.utilidateur(null);
        assertThat(reglement.getUtilidateur()).isNull();
    }

    @Test
    void locataireRefTest() {
        Reglement reglement = getReglementRandomSampleGenerator();
        Locataire locataireBack = getLocataireRandomSampleGenerator();

        reglement.setLocataireRef(locataireBack);
        assertThat(reglement.getLocataireRef()).isEqualTo(locataireBack);

        reglement.locataireRef(null);
        assertThat(reglement.getLocataireRef()).isNull();
    }

    @Test
    void moiRefTest() {
        Reglement reglement = getReglementRandomSampleGenerator();
        Moi moiBack = getMoiRandomSampleGenerator();

        reglement.setMoiRef(moiBack);
        assertThat(reglement.getMoiRef()).isEqualTo(moiBack);

        reglement.moiRef(null);
        assertThat(reglement.getMoiRef()).isNull();
    }

    @Test
    void utilidateurRefTest() {
        Reglement reglement = getReglementRandomSampleGenerator();
        Utilidateur utilidateurBack = getUtilidateurRandomSampleGenerator();

        reglement.setUtilidateurRef(utilidateurBack);
        assertThat(reglement.getUtilidateurRef()).isEqualTo(utilidateurBack);

        reglement.utilidateurRef(null);
        assertThat(reglement.getUtilidateurRef()).isNull();
    }
}
