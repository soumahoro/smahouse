package sma.house.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static sma.house.domain.UtilidateurAsserts.*;
import static sma.house.web.rest.TestUtil.createUpdateProxyForBean;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import sma.house.IntegrationTest;
import sma.house.domain.Utilidateur;
import sma.house.domain.enumeration.Role;
import sma.house.repository.UtilidateurRepository;

/**
 * Integration tests for the {@link UtilidateurResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class UtilidateurResourceIT {

    private static final String DEFAULT_IDUSER = "AAAAAAAAAA";
    private static final String UPDATED_IDUSER = "BBBBBBBBBB";

    private static final String DEFAULT_LOGIN = "AAAAAAAAAA";
    private static final String UPDATED_LOGIN = "BBBBBBBBBB";

    private static final String DEFAULT_NOM = "AAAAAAAAAA";
    private static final String UPDATED_NOM = "BBBBBBBBBB";

    private static final String DEFAULT_PRENOM = "AAAAAAAAAA";
    private static final String UPDATED_PRENOM = "BBBBBBBBBB";

    private static final Instant DEFAULT_DATE_DE_NAISSANCE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_DE_NAISSANCE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_MOTDEPASSE = "AAAAAAAAAA";
    private static final String UPDATED_MOTDEPASSE = "BBBBBBBBBB";

    private static final String DEFAULT_EMAIL = "AAAAAAAAAA";
    private static final String UPDATED_EMAIL = "BBBBBBBBBB";

    private static final String DEFAULT_PHOTO = "AAAAAAAAAA";
    private static final String UPDATED_PHOTO = "BBBBBBBBBB";

    private static final String DEFAULT_PWD = "AAAAAAAAAA";
    private static final String UPDATED_PWD = "BBBBBBBBBB";

    private static final Role DEFAULT_ROLE = Role.ADMIN;
    private static final Role UPDATED_ROLE = Role.USER;

    private static final String ENTITY_API_URL = "/api/utilidateurs";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private UtilidateurRepository utilidateurRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restUtilidateurMockMvc;

    private Utilidateur utilidateur;

    private Utilidateur insertedUtilidateur;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Utilidateur createEntity() {
        return new Utilidateur()
            .iduser(DEFAULT_IDUSER)
            .login(DEFAULT_LOGIN)
            .nom(DEFAULT_NOM)
            .prenom(DEFAULT_PRENOM)
            .dateDeNaissance(DEFAULT_DATE_DE_NAISSANCE)
            .motdepasse(DEFAULT_MOTDEPASSE)
            .email(DEFAULT_EMAIL)
            .photo(DEFAULT_PHOTO)
            .pwd(DEFAULT_PWD)
            .role(DEFAULT_ROLE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Utilidateur createUpdatedEntity() {
        return new Utilidateur()
            .iduser(UPDATED_IDUSER)
            .login(UPDATED_LOGIN)
            .nom(UPDATED_NOM)
            .prenom(UPDATED_PRENOM)
            .dateDeNaissance(UPDATED_DATE_DE_NAISSANCE)
            .motdepasse(UPDATED_MOTDEPASSE)
            .email(UPDATED_EMAIL)
            .photo(UPDATED_PHOTO)
            .pwd(UPDATED_PWD)
            .role(UPDATED_ROLE);
    }

    @BeforeEach
    void initTest() {
        utilidateur = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedUtilidateur != null) {
            utilidateurRepository.delete(insertedUtilidateur);
            insertedUtilidateur = null;
        }
    }

    @Test
    @Transactional
    void createUtilidateur() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Utilidateur
        var returnedUtilidateur = om.readValue(
            restUtilidateurMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilidateur)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            Utilidateur.class
        );

        // Validate the Utilidateur in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertUtilidateurUpdatableFieldsEquals(returnedUtilidateur, getPersistedUtilidateur(returnedUtilidateur));

        insertedUtilidateur = returnedUtilidateur;
    }

    @Test
    @Transactional
    void createUtilidateurWithExistingId() throws Exception {
        // Create the Utilidateur with an existing ID
        utilidateur.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restUtilidateurMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilidateur)))
            .andExpect(status().isBadRequest());

        // Validate the Utilidateur in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkIduserIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        utilidateur.setIduser(null);

        // Create the Utilidateur, which fails.

        restUtilidateurMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilidateur)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLoginIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        utilidateur.setLogin(null);

        // Create the Utilidateur, which fails.

        restUtilidateurMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilidateur)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRoleIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        utilidateur.setRole(null);

        // Create the Utilidateur, which fails.

        restUtilidateurMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilidateur)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllUtilidateurs() throws Exception {
        // Initialize the database
        insertedUtilidateur = utilidateurRepository.saveAndFlush(utilidateur);

        // Get all the utilidateurList
        restUtilidateurMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(utilidateur.getId().intValue())))
            .andExpect(jsonPath("$.[*].iduser").value(hasItem(DEFAULT_IDUSER)))
            .andExpect(jsonPath("$.[*].login").value(hasItem(DEFAULT_LOGIN)))
            .andExpect(jsonPath("$.[*].nom").value(hasItem(DEFAULT_NOM)))
            .andExpect(jsonPath("$.[*].prenom").value(hasItem(DEFAULT_PRENOM)))
            .andExpect(jsonPath("$.[*].dateDeNaissance").value(hasItem(DEFAULT_DATE_DE_NAISSANCE.toString())))
            .andExpect(jsonPath("$.[*].motdepasse").value(hasItem(DEFAULT_MOTDEPASSE)))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL)))
            .andExpect(jsonPath("$.[*].photo").value(hasItem(DEFAULT_PHOTO)))
            .andExpect(jsonPath("$.[*].pwd").value(hasItem(DEFAULT_PWD)))
            .andExpect(jsonPath("$.[*].role").value(hasItem(DEFAULT_ROLE.toString())));
    }

    @Test
    @Transactional
    void getUtilidateur() throws Exception {
        // Initialize the database
        insertedUtilidateur = utilidateurRepository.saveAndFlush(utilidateur);

        // Get the utilidateur
        restUtilidateurMockMvc
            .perform(get(ENTITY_API_URL_ID, utilidateur.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(utilidateur.getId().intValue()))
            .andExpect(jsonPath("$.iduser").value(DEFAULT_IDUSER))
            .andExpect(jsonPath("$.login").value(DEFAULT_LOGIN))
            .andExpect(jsonPath("$.nom").value(DEFAULT_NOM))
            .andExpect(jsonPath("$.prenom").value(DEFAULT_PRENOM))
            .andExpect(jsonPath("$.dateDeNaissance").value(DEFAULT_DATE_DE_NAISSANCE.toString()))
            .andExpect(jsonPath("$.motdepasse").value(DEFAULT_MOTDEPASSE))
            .andExpect(jsonPath("$.email").value(DEFAULT_EMAIL))
            .andExpect(jsonPath("$.photo").value(DEFAULT_PHOTO))
            .andExpect(jsonPath("$.pwd").value(DEFAULT_PWD))
            .andExpect(jsonPath("$.role").value(DEFAULT_ROLE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingUtilidateur() throws Exception {
        // Get the utilidateur
        restUtilidateurMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingUtilidateur() throws Exception {
        // Initialize the database
        insertedUtilidateur = utilidateurRepository.saveAndFlush(utilidateur);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the utilidateur
        Utilidateur updatedUtilidateur = utilidateurRepository.findById(utilidateur.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedUtilidateur are not directly saved in db
        em.detach(updatedUtilidateur);
        updatedUtilidateur
            .iduser(UPDATED_IDUSER)
            .login(UPDATED_LOGIN)
            .nom(UPDATED_NOM)
            .prenom(UPDATED_PRENOM)
            .dateDeNaissance(UPDATED_DATE_DE_NAISSANCE)
            .motdepasse(UPDATED_MOTDEPASSE)
            .email(UPDATED_EMAIL)
            .photo(UPDATED_PHOTO)
            .pwd(UPDATED_PWD)
            .role(UPDATED_ROLE);

        restUtilidateurMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedUtilidateur.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedUtilidateur))
            )
            .andExpect(status().isOk());

        // Validate the Utilidateur in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedUtilidateurToMatchAllProperties(updatedUtilidateur);
    }

    @Test
    @Transactional
    void putNonExistingUtilidateur() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        utilidateur.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restUtilidateurMockMvc
            .perform(
                put(ENTITY_API_URL_ID, utilidateur.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(utilidateur))
            )
            .andExpect(status().isBadRequest());

        // Validate the Utilidateur in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchUtilidateur() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        utilidateur.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUtilidateurMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(utilidateur))
            )
            .andExpect(status().isBadRequest());

        // Validate the Utilidateur in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamUtilidateur() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        utilidateur.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUtilidateurMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilidateur)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Utilidateur in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateUtilidateurWithPatch() throws Exception {
        // Initialize the database
        insertedUtilidateur = utilidateurRepository.saveAndFlush(utilidateur);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the utilidateur using partial update
        Utilidateur partialUpdatedUtilidateur = new Utilidateur();
        partialUpdatedUtilidateur.setId(utilidateur.getId());

        partialUpdatedUtilidateur.nom(UPDATED_NOM).prenom(UPDATED_PRENOM).motdepasse(UPDATED_MOTDEPASSE);

        restUtilidateurMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedUtilidateur.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedUtilidateur))
            )
            .andExpect(status().isOk());

        // Validate the Utilidateur in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertUtilidateurUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedUtilidateur, utilidateur),
            getPersistedUtilidateur(utilidateur)
        );
    }

    @Test
    @Transactional
    void fullUpdateUtilidateurWithPatch() throws Exception {
        // Initialize the database
        insertedUtilidateur = utilidateurRepository.saveAndFlush(utilidateur);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the utilidateur using partial update
        Utilidateur partialUpdatedUtilidateur = new Utilidateur();
        partialUpdatedUtilidateur.setId(utilidateur.getId());

        partialUpdatedUtilidateur
            .iduser(UPDATED_IDUSER)
            .login(UPDATED_LOGIN)
            .nom(UPDATED_NOM)
            .prenom(UPDATED_PRENOM)
            .dateDeNaissance(UPDATED_DATE_DE_NAISSANCE)
            .motdepasse(UPDATED_MOTDEPASSE)
            .email(UPDATED_EMAIL)
            .photo(UPDATED_PHOTO)
            .pwd(UPDATED_PWD)
            .role(UPDATED_ROLE);

        restUtilidateurMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedUtilidateur.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedUtilidateur))
            )
            .andExpect(status().isOk());

        // Validate the Utilidateur in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertUtilidateurUpdatableFieldsEquals(partialUpdatedUtilidateur, getPersistedUtilidateur(partialUpdatedUtilidateur));
    }

    @Test
    @Transactional
    void patchNonExistingUtilidateur() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        utilidateur.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restUtilidateurMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, utilidateur.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(utilidateur))
            )
            .andExpect(status().isBadRequest());

        // Validate the Utilidateur in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchUtilidateur() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        utilidateur.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUtilidateurMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(utilidateur))
            )
            .andExpect(status().isBadRequest());

        // Validate the Utilidateur in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamUtilidateur() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        utilidateur.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUtilidateurMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(utilidateur)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Utilidateur in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteUtilidateur() throws Exception {
        // Initialize the database
        insertedUtilidateur = utilidateurRepository.saveAndFlush(utilidateur);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the utilidateur
        restUtilidateurMockMvc
            .perform(delete(ENTITY_API_URL_ID, utilidateur.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return utilidateurRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected Utilidateur getPersistedUtilidateur(Utilidateur utilidateur) {
        return utilidateurRepository.findById(utilidateur.getId()).orElseThrow();
    }

    protected void assertPersistedUtilidateurToMatchAllProperties(Utilidateur expectedUtilidateur) {
        assertUtilidateurAllPropertiesEquals(expectedUtilidateur, getPersistedUtilidateur(expectedUtilidateur));
    }

    protected void assertPersistedUtilidateurToMatchUpdatableProperties(Utilidateur expectedUtilidateur) {
        assertUtilidateurAllUpdatablePropertiesEquals(expectedUtilidateur, getPersistedUtilidateur(expectedUtilidateur));
    }
}
