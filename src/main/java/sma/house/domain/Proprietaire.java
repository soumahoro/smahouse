package sma.house.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Proprietaire.
 */
@Entity
@Table(name = "proprietaire")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Proprietaire implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "idpro", nullable = false)
    private String idpro;

    @Column(name = "date")
    private Instant date;

    @Column(name = "nom")
    private String nom;

    @Column(name = "residence_name")
    private String residenceName;

    @Column(name = "tel")
    private String tel;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "proprietaireRef")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "appartements", "proprietaire", "proprietaireRef" }, allowSetters = true)
    private Set<Residence> residences = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Proprietaire id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIdpro() {
        return this.idpro;
    }

    public Proprietaire idpro(String idpro) {
        this.setIdpro(idpro);
        return this;
    }

    public void setIdpro(String idpro) {
        this.idpro = idpro;
    }

    public Instant getDate() {
        return this.date;
    }

    public Proprietaire date(Instant date) {
        this.setDate(date);
        return this;
    }

    public void setDate(Instant date) {
        this.date = date;
    }

    public String getNom() {
        return this.nom;
    }

    public Proprietaire nom(String nom) {
        this.setNom(nom);
        return this;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getResidenceName() {
        return this.residenceName;
    }

    public Proprietaire residenceName(String residenceName) {
        this.setResidenceName(residenceName);
        return this;
    }

    public void setResidenceName(String residenceName) {
        this.residenceName = residenceName;
    }

    public String getTel() {
        return this.tel;
    }

    public Proprietaire tel(String tel) {
        this.setTel(tel);
        return this;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public Set<Residence> getResidences() {
        return this.residences;
    }

    public void setResidences(Set<Residence> residences) {
        if (this.residences != null) {
            this.residences.forEach(i -> i.setProprietaireRef(null));
        }
        if (residences != null) {
            residences.forEach(i -> i.setProprietaireRef(this));
        }
        this.residences = residences;
    }

    public Proprietaire residences(Set<Residence> residences) {
        this.setResidences(residences);
        return this;
    }

    public Proprietaire addResidences(Residence residence) {
        this.residences.add(residence);
        residence.setProprietaireRef(this);
        return this;
    }

    public Proprietaire removeResidences(Residence residence) {
        this.residences.remove(residence);
        residence.setProprietaireRef(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Proprietaire)) {
            return false;
        }
        return getId() != null && getId().equals(((Proprietaire) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Proprietaire{" +
            "id=" + getId() +
            ", idpro='" + getIdpro() + "'" +
            ", date='" + getDate() + "'" +
            ", nom='" + getNom() + "'" +
            ", residenceName='" + getResidenceName() + "'" +
            ", tel='" + getTel() + "'" +
            "}";
    }
}
