package job.web.rest;

import static job.domain.SecteurAsserts.*;
import static job.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import job.IntegrationTest;
import job.domain.Secteur;
import job.repository.SecteurRepository;
import job.service.dto.SecteurDTO;
import job.service.mapper.SecteurMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link SecteurResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class SecteurResourceIT {

    private static final String DEFAULT_NOM = "AAAAAAAAAA";
    private static final String UPDATED_NOM = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/secteurs";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private SecteurRepository secteurRepository;

    @Autowired
    private SecteurMapper secteurMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restSecteurMockMvc;

    private Secteur secteur;

    private Secteur insertedSecteur;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Secteur createEntity() {
        return new Secteur().nom(DEFAULT_NOM);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Secteur createUpdatedEntity() {
        return new Secteur().nom(UPDATED_NOM);
    }

    @BeforeEach
    void initTest() {
        secteur = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedSecteur != null) {
            secteurRepository.delete(insertedSecteur);
            insertedSecteur = null;
        }
    }

    @Test
    @Transactional
    void createSecteur() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Secteur
        SecteurDTO secteurDTO = secteurMapper.toDto(secteur);
        var returnedSecteurDTO = om.readValue(
            restSecteurMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(secteurDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            SecteurDTO.class
        );

        // Validate the Secteur in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedSecteur = secteurMapper.toEntity(returnedSecteurDTO);
        assertSecteurUpdatableFieldsEquals(returnedSecteur, getPersistedSecteur(returnedSecteur));

        insertedSecteur = returnedSecteur;
    }

    @Test
    @Transactional
    void createSecteurWithExistingId() throws Exception {
        // Create the Secteur with an existing ID
        secteur.setId(1L);
        SecteurDTO secteurDTO = secteurMapper.toDto(secteur);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restSecteurMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(secteurDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Secteur in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNomIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        secteur.setNom(null);

        // Create the Secteur, which fails.
        SecteurDTO secteurDTO = secteurMapper.toDto(secteur);

        restSecteurMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(secteurDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllSecteurs() throws Exception {
        // Initialize the database
        insertedSecteur = secteurRepository.saveAndFlush(secteur);

        // Get all the secteurList
        restSecteurMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(secteur.getId().intValue())))
            .andExpect(jsonPath("$.[*].nom").value(hasItem(DEFAULT_NOM)));
    }

    @Test
    @Transactional
    void getSecteur() throws Exception {
        // Initialize the database
        insertedSecteur = secteurRepository.saveAndFlush(secteur);

        // Get the secteur
        restSecteurMockMvc
            .perform(get(ENTITY_API_URL_ID, secteur.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(secteur.getId().intValue()))
            .andExpect(jsonPath("$.nom").value(DEFAULT_NOM));
    }

    @Test
    @Transactional
    void getNonExistingSecteur() throws Exception {
        // Get the secteur
        restSecteurMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingSecteur() throws Exception {
        // Initialize the database
        insertedSecteur = secteurRepository.saveAndFlush(secteur);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the secteur
        Secteur updatedSecteur = secteurRepository.findById(secteur.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedSecteur are not directly saved in db
        em.detach(updatedSecteur);
        updatedSecteur.nom(UPDATED_NOM);
        SecteurDTO secteurDTO = secteurMapper.toDto(updatedSecteur);

        restSecteurMockMvc
            .perform(
                put(ENTITY_API_URL_ID, secteurDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(secteurDTO))
            )
            .andExpect(status().isOk());

        // Validate the Secteur in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedSecteurToMatchAllProperties(updatedSecteur);
    }

    @Test
    @Transactional
    void putNonExistingSecteur() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        secteur.setId(longCount.incrementAndGet());

        // Create the Secteur
        SecteurDTO secteurDTO = secteurMapper.toDto(secteur);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSecteurMockMvc
            .perform(
                put(ENTITY_API_URL_ID, secteurDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(secteurDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Secteur in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchSecteur() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        secteur.setId(longCount.incrementAndGet());

        // Create the Secteur
        SecteurDTO secteurDTO = secteurMapper.toDto(secteur);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSecteurMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(secteurDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Secteur in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamSecteur() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        secteur.setId(longCount.incrementAndGet());

        // Create the Secteur
        SecteurDTO secteurDTO = secteurMapper.toDto(secteur);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSecteurMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(secteurDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Secteur in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateSecteurWithPatch() throws Exception {
        // Initialize the database
        insertedSecteur = secteurRepository.saveAndFlush(secteur);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the secteur using partial update
        Secteur partialUpdatedSecteur = new Secteur();
        partialUpdatedSecteur.setId(secteur.getId());

        partialUpdatedSecteur.nom(UPDATED_NOM);

        restSecteurMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSecteur.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSecteur))
            )
            .andExpect(status().isOk());

        // Validate the Secteur in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSecteurUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedSecteur, secteur), getPersistedSecteur(secteur));
    }

    @Test
    @Transactional
    void fullUpdateSecteurWithPatch() throws Exception {
        // Initialize the database
        insertedSecteur = secteurRepository.saveAndFlush(secteur);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the secteur using partial update
        Secteur partialUpdatedSecteur = new Secteur();
        partialUpdatedSecteur.setId(secteur.getId());

        partialUpdatedSecteur.nom(UPDATED_NOM);

        restSecteurMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSecteur.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSecteur))
            )
            .andExpect(status().isOk());

        // Validate the Secteur in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSecteurUpdatableFieldsEquals(partialUpdatedSecteur, getPersistedSecteur(partialUpdatedSecteur));
    }

    @Test
    @Transactional
    void patchNonExistingSecteur() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        secteur.setId(longCount.incrementAndGet());

        // Create the Secteur
        SecteurDTO secteurDTO = secteurMapper.toDto(secteur);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSecteurMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, secteurDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(secteurDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Secteur in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchSecteur() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        secteur.setId(longCount.incrementAndGet());

        // Create the Secteur
        SecteurDTO secteurDTO = secteurMapper.toDto(secteur);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSecteurMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(secteurDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Secteur in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamSecteur() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        secteur.setId(longCount.incrementAndGet());

        // Create the Secteur
        SecteurDTO secteurDTO = secteurMapper.toDto(secteur);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSecteurMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(secteurDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Secteur in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteSecteur() throws Exception {
        // Initialize the database
        insertedSecteur = secteurRepository.saveAndFlush(secteur);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the secteur
        restSecteurMockMvc
            .perform(delete(ENTITY_API_URL_ID, secteur.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return secteurRepository.count();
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

    protected Secteur getPersistedSecteur(Secteur secteur) {
        return secteurRepository.findById(secteur.getId()).orElseThrow();
    }

    protected void assertPersistedSecteurToMatchAllProperties(Secteur expectedSecteur) {
        assertSecteurAllPropertiesEquals(expectedSecteur, getPersistedSecteur(expectedSecteur));
    }

    protected void assertPersistedSecteurToMatchUpdatableProperties(Secteur expectedSecteur) {
        assertSecteurAllUpdatablePropertiesEquals(expectedSecteur, getPersistedSecteur(expectedSecteur));
    }
}
