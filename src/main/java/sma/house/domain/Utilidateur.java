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
import sma.house.domain.enumeration.Role;

/**
 * A Utilidateur.
 */
@Entity
@Table(name = "utilidateur")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Utilidateur implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "iduser", nullable = false)
    private String iduser;

    @NotNull
    @Column(name = "login", nullable = false, unique = true)
    private String login;

    @Column(name = "nom")
    private String nom;

    @Column(name = "prenom")
    private String prenom;

    @Column(name = "date_de_naissance")
    private Instant dateDeNaissance;

    @Column(name = "motdepasse")
    private String motdepasse;

    @Column(name = "email")
    private String email;

    @Column(name = "photo")
    private String photo;

    @Column(name = "pwd")
    private String pwd;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private Role role;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "utilidateurRef")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "locataire", "moi", "utilidateur", "locataireRef", "moiRef", "utilidateurRef" }, allowSetters = true)
    private Set<Reglement> reglements = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Utilidateur id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIduser() {
        return this.iduser;
    }

    public Utilidateur iduser(String iduser) {
        this.setIduser(iduser);
        return this;
    }

    public void setIduser(String iduser) {
        this.iduser = iduser;
    }

    public String getLogin() {
        return this.login;
    }

    public Utilidateur login(String login) {
        this.setLogin(login);
        return this;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getNom() {
        return this.nom;
    }

    public Utilidateur nom(String nom) {
        this.setNom(nom);
        return this;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return this.prenom;
    }

    public Utilidateur prenom(String prenom) {
        this.setPrenom(prenom);
        return this;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Instant getDateDeNaissance() {
        return this.dateDeNaissance;
    }

    public Utilidateur dateDeNaissance(Instant dateDeNaissance) {
        this.setDateDeNaissance(dateDeNaissance);
        return this;
    }

    public void setDateDeNaissance(Instant dateDeNaissance) {
        this.dateDeNaissance = dateDeNaissance;
    }

    public String getMotdepasse() {
        return this.motdepasse;
    }

    public Utilidateur motdepasse(String motdepasse) {
        this.setMotdepasse(motdepasse);
        return this;
    }

    public void setMotdepasse(String motdepasse) {
        this.motdepasse = motdepasse;
    }

    public String getEmail() {
        return this.email;
    }

    public Utilidateur email(String email) {
        this.setEmail(email);
        return this;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoto() {
        return this.photo;
    }

    public Utilidateur photo(String photo) {
        this.setPhoto(photo);
        return this;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getPwd() {
        return this.pwd;
    }

    public Utilidateur pwd(String pwd) {
        this.setPwd(pwd);
        return this;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public Role getRole() {
        return this.role;
    }

    public Utilidateur role(Role role) {
        this.setRole(role);
        return this;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Set<Reglement> getReglements() {
        return this.reglements;
    }

    public void setReglements(Set<Reglement> reglements) {
        if (this.reglements != null) {
            this.reglements.forEach(i -> i.setUtilidateurRef(null));
        }
        if (reglements != null) {
            reglements.forEach(i -> i.setUtilidateurRef(this));
        }
        this.reglements = reglements;
    }

    public Utilidateur reglements(Set<Reglement> reglements) {
        this.setReglements(reglements);
        return this;
    }

    public Utilidateur addReglements(Reglement reglement) {
        this.reglements.add(reglement);
        reglement.setUtilidateurRef(this);
        return this;
    }

    public Utilidateur removeReglements(Reglement reglement) {
        this.reglements.remove(reglement);
        reglement.setUtilidateurRef(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Utilidateur)) {
            return false;
        }
        return getId() != null && getId().equals(((Utilidateur) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Utilidateur{" +
            "id=" + getId() +
            ", iduser='" + getIduser() + "'" +
            ", login='" + getLogin() + "'" +
            ", nom='" + getNom() + "'" +
            ", prenom='" + getPrenom() + "'" +
            ", dateDeNaissance='" + getDateDeNaissance() + "'" +
            ", motdepasse='" + getMotdepasse() + "'" +
            ", email='" + getEmail() + "'" +
            ", photo='" + getPhoto() + "'" +
            ", pwd='" + getPwd() + "'" +
            ", role='" + getRole() + "'" +
            "}";
    }
}
