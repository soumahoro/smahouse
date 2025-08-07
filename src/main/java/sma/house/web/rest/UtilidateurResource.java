package sma.house.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import sma.house.domain.Utilidateur;
import sma.house.repository.UtilidateurRepository;
import sma.house.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link sma.house.domain.Utilidateur}.
 */
@RestController
@RequestMapping("/api/utilidateurs")
@Transactional
public class UtilidateurResource {

    private static final Logger LOG = LoggerFactory.getLogger(UtilidateurResource.class);

    private static final String ENTITY_NAME = "utilidateur";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final UtilidateurRepository utilidateurRepository;

    public UtilidateurResource(UtilidateurRepository utilidateurRepository) {
        this.utilidateurRepository = utilidateurRepository;
    }

    /**
     * {@code POST  /utilidateurs} : Create a new utilidateur.
     *
     * @param utilidateur the utilidateur to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new utilidateur, or with status {@code 400 (Bad Request)} if the utilidateur has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<Utilidateur> createUtilidateur(@Valid @RequestBody Utilidateur utilidateur) throws URISyntaxException {
        LOG.debug("REST request to save Utilidateur : {}", utilidateur);
        if (utilidateur.getId() != null) {
            throw new BadRequestAlertException("A new utilidateur cannot already have an ID", ENTITY_NAME, "idexists");
        }
        utilidateur = utilidateurRepository.save(utilidateur);
        return ResponseEntity.created(new URI("/api/utilidateurs/" + utilidateur.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, utilidateur.getId().toString()))
            .body(utilidateur);
    }

    /**
     * {@code PUT  /utilidateurs/:id} : Updates an existing utilidateur.
     *
     * @param id the id of the utilidateur to save.
     * @param utilidateur the utilidateur to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated utilidateur,
     * or with status {@code 400 (Bad Request)} if the utilidateur is not valid,
     * or with status {@code 500 (Internal Server Error)} if the utilidateur couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Utilidateur> updateUtilidateur(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody Utilidateur utilidateur
    ) throws URISyntaxException {
        LOG.debug("REST request to update Utilidateur : {}, {}", id, utilidateur);
        if (utilidateur.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, utilidateur.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!utilidateurRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        utilidateur = utilidateurRepository.save(utilidateur);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, utilidateur.getId().toString()))
            .body(utilidateur);
    }

    /**
     * {@code PATCH  /utilidateurs/:id} : Partial updates given fields of an existing utilidateur, field will ignore if it is null
     *
     * @param id the id of the utilidateur to save.
     * @param utilidateur the utilidateur to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated utilidateur,
     * or with status {@code 400 (Bad Request)} if the utilidateur is not valid,
     * or with status {@code 404 (Not Found)} if the utilidateur is not found,
     * or with status {@code 500 (Internal Server Error)} if the utilidateur couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<Utilidateur> partialUpdateUtilidateur(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody Utilidateur utilidateur
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Utilidateur partially : {}, {}", id, utilidateur);
        if (utilidateur.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, utilidateur.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!utilidateurRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<Utilidateur> result = utilidateurRepository
            .findById(utilidateur.getId())
            .map(existingUtilidateur -> {
                if (utilidateur.getIduser() != null) {
                    existingUtilidateur.setIduser(utilidateur.getIduser());
                }
                if (utilidateur.getLogin() != null) {
                    existingUtilidateur.setLogin(utilidateur.getLogin());
                }
                if (utilidateur.getNom() != null) {
                    existingUtilidateur.setNom(utilidateur.getNom());
                }
                if (utilidateur.getPrenom() != null) {
                    existingUtilidateur.setPrenom(utilidateur.getPrenom());
                }
                if (utilidateur.getDateDeNaissance() != null) {
                    existingUtilidateur.setDateDeNaissance(utilidateur.getDateDeNaissance());
                }
                if (utilidateur.getMotdepasse() != null) {
                    existingUtilidateur.setMotdepasse(utilidateur.getMotdepasse());
                }
                if (utilidateur.getEmail() != null) {
                    existingUtilidateur.setEmail(utilidateur.getEmail());
                }
                if (utilidateur.getPhoto() != null) {
                    existingUtilidateur.setPhoto(utilidateur.getPhoto());
                }
                if (utilidateur.getPwd() != null) {
                    existingUtilidateur.setPwd(utilidateur.getPwd());
                }
                if (utilidateur.getRole() != null) {
                    existingUtilidateur.setRole(utilidateur.getRole());
                }

                return existingUtilidateur;
            })
            .map(utilidateurRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, utilidateur.getId().toString())
        );
    }

    /**
     * {@code GET  /utilidateurs} : get all the utilidateurs.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of utilidateurs in body.
     */
    @GetMapping("")
    public ResponseEntity<List<Utilidateur>> getAllUtilidateurs(@org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        LOG.debug("REST request to get a page of Utilidateurs");
        Page<Utilidateur> page = utilidateurRepository.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /utilidateurs/:id} : get the "id" utilidateur.
     *
     * @param id the id of the utilidateur to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the utilidateur, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Utilidateur> getUtilidateur(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Utilidateur : {}", id);
        Optional<Utilidateur> utilidateur = utilidateurRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(utilidateur);
    }

    /**
     * {@code DELETE  /utilidateurs/:id} : delete the "id" utilidateur.
     *
     * @param id the id of the utilidateur to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUtilidateur(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Utilidateur : {}", id);
        utilidateurRepository.deleteById(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
