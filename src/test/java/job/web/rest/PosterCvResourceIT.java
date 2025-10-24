package job.web.rest;

import static job.domain.PosterCvAsserts.*;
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
import job.domain.Candidat;
import job.domain.Domaine;
import job.domain.PosterCv;
import job.repository.PosterCvRepository;
import job.service.dto.PosterCvDTO;
import job.service.mapper.PosterCvMapper;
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
 * Integration tests for the {@link PosterCvResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class PosterCvResourceIT {

    private static final String DEFAULT_CV = "AAAAAAAAAA";
    private static final String UPDATED_CV = "BBBBBBBBBB";

    private static final String DEFAULT_LETTRE_MOTIVATION = "AAAAAAAAAA";
    private static final String UPDATED_LETTRE_MOTIVATION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/poster-cvs";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private PosterCvRepository posterCvRepository;

    @Autowired
    private PosterCvMapper posterCvMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restPosterCvMockMvc;

    private PosterCv posterCv;

    private PosterCv insertedPosterCv;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PosterCv createEntity(EntityManager em) {
        PosterCv posterCv = new PosterCv().cv(DEFAULT_CV).lettreMotivation(DEFAULT_LETTRE_MOTIVATION);
        // Add required entity
        Domaine domaine;
        if (TestUtil.findAll(em, Domaine.class).isEmpty()) {
            domaine = DomaineResourceIT.createEntity();
            em.persist(domaine);
            em.flush();
        } else {
            domaine = TestUtil.findAll(em, Domaine.class).get(0);
        }
        posterCv.setDomaine(domaine);
        // Add required entity
        Candidat candidat;
        if (TestUtil.findAll(em, Candidat.class).isEmpty()) {
            candidat = CandidatResourceIT.createEntity();
            em.persist(candidat);
            em.flush();
        } else {
            candidat = TestUtil.findAll(em, Candidat.class).get(0);
        }
        posterCv.setCandidat(candidat);
        return posterCv;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PosterCv createUpdatedEntity(EntityManager em) {
        PosterCv updatedPosterCv = new PosterCv().cv(UPDATED_CV).lettreMotivation(UPDATED_LETTRE_MOTIVATION);
        // Add required entity
        Domaine domaine;
        if (TestUtil.findAll(em, Domaine.class).isEmpty()) {
            domaine = DomaineResourceIT.createUpdatedEntity();
            em.persist(domaine);
            em.flush();
        } else {
            domaine = TestUtil.findAll(em, Domaine.class).get(0);
        }
        updatedPosterCv.setDomaine(domaine);
        // Add required entity
        Candidat candidat;
        if (TestUtil.findAll(em, Candidat.class).isEmpty()) {
            candidat = CandidatResourceIT.createUpdatedEntity();
            em.persist(candidat);
            em.flush();
        } else {
            candidat = TestUtil.findAll(em, Candidat.class).get(0);
        }
        updatedPosterCv.setCandidat(candidat);
        return updatedPosterCv;
    }

    @BeforeEach
    void initTest() {
        posterCv = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedPosterCv != null) {
            posterCvRepository.delete(insertedPosterCv);
            insertedPosterCv = null;
        }
    }

    @Test
    @Transactional
    void createPosterCv() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the PosterCv
        PosterCvDTO posterCvDTO = posterCvMapper.toDto(posterCv);
        var returnedPosterCvDTO = om.readValue(
            restPosterCvMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(posterCvDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            PosterCvDTO.class
        );

        // Validate the PosterCv in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedPosterCv = posterCvMapper.toEntity(returnedPosterCvDTO);
        assertPosterCvUpdatableFieldsEquals(returnedPosterCv, getPersistedPosterCv(returnedPosterCv));

        insertedPosterCv = returnedPosterCv;
    }

    @Test
    @Transactional
    void createPosterCvWithExistingId() throws Exception {
        // Create the PosterCv with an existing ID
        posterCv.setId(1L);
        PosterCvDTO posterCvDTO = posterCvMapper.toDto(posterCv);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restPosterCvMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(posterCvDTO)))
            .andExpect(status().isBadRequest());

        // Validate the PosterCv in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCvIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        posterCv.setCv(null);

        // Create the PosterCv, which fails.
        PosterCvDTO posterCvDTO = posterCvMapper.toDto(posterCv);

        restPosterCvMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(posterCvDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllPosterCvs() throws Exception {
        // Initialize the database
        insertedPosterCv = posterCvRepository.saveAndFlush(posterCv);

        // Get all the posterCvList
        restPosterCvMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(posterCv.getId().intValue())))
            .andExpect(jsonPath("$.[*].cv").value(hasItem(DEFAULT_CV)))
            .andExpect(jsonPath("$.[*].lettreMotivation").value(hasItem(DEFAULT_LETTRE_MOTIVATION)));
    }

    @Test
    @Transactional
    void getPosterCv() throws Exception {
        // Initialize the database
        insertedPosterCv = posterCvRepository.saveAndFlush(posterCv);

        // Get the posterCv
        restPosterCvMockMvc
            .perform(get(ENTITY_API_URL_ID, posterCv.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(posterCv.getId().intValue()))
            .andExpect(jsonPath("$.cv").value(DEFAULT_CV))
            .andExpect(jsonPath("$.lettreMotivation").value(DEFAULT_LETTRE_MOTIVATION));
    }

    @Test
    @Transactional
    void getNonExistingPosterCv() throws Exception {
        // Get the posterCv
        restPosterCvMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingPosterCv() throws Exception {
        // Initialize the database
        insertedPosterCv = posterCvRepository.saveAndFlush(posterCv);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the posterCv
        PosterCv updatedPosterCv = posterCvRepository.findById(posterCv.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedPosterCv are not directly saved in db
        em.detach(updatedPosterCv);
        updatedPosterCv.cv(UPDATED_CV).lettreMotivation(UPDATED_LETTRE_MOTIVATION);
        PosterCvDTO posterCvDTO = posterCvMapper.toDto(updatedPosterCv);

        restPosterCvMockMvc
            .perform(
                put(ENTITY_API_URL_ID, posterCvDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(posterCvDTO))
            )
            .andExpect(status().isOk());

        // Validate the PosterCv in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedPosterCvToMatchAllProperties(updatedPosterCv);
    }

    @Test
    @Transactional
    void putNonExistingPosterCv() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        posterCv.setId(longCount.incrementAndGet());

        // Create the PosterCv
        PosterCvDTO posterCvDTO = posterCvMapper.toDto(posterCv);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPosterCvMockMvc
            .perform(
                put(ENTITY_API_URL_ID, posterCvDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(posterCvDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PosterCv in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchPosterCv() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        posterCv.setId(longCount.incrementAndGet());

        // Create the PosterCv
        PosterCvDTO posterCvDTO = posterCvMapper.toDto(posterCv);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPosterCvMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(posterCvDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PosterCv in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamPosterCv() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        posterCv.setId(longCount.incrementAndGet());

        // Create the PosterCv
        PosterCvDTO posterCvDTO = posterCvMapper.toDto(posterCv);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPosterCvMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(posterCvDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the PosterCv in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdatePosterCvWithPatch() throws Exception {
        // Initialize the database
        insertedPosterCv = posterCvRepository.saveAndFlush(posterCv);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the posterCv using partial update
        PosterCv partialUpdatedPosterCv = new PosterCv();
        partialUpdatedPosterCv.setId(posterCv.getId());

        restPosterCvMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPosterCv.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPosterCv))
            )
            .andExpect(status().isOk());

        // Validate the PosterCv in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPosterCvUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedPosterCv, posterCv), getPersistedPosterCv(posterCv));
    }

    @Test
    @Transactional
    void fullUpdatePosterCvWithPatch() throws Exception {
        // Initialize the database
        insertedPosterCv = posterCvRepository.saveAndFlush(posterCv);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the posterCv using partial update
        PosterCv partialUpdatedPosterCv = new PosterCv();
        partialUpdatedPosterCv.setId(posterCv.getId());

        partialUpdatedPosterCv.cv(UPDATED_CV).lettreMotivation(UPDATED_LETTRE_MOTIVATION);

        restPosterCvMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPosterCv.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPosterCv))
            )
            .andExpect(status().isOk());

        // Validate the PosterCv in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPosterCvUpdatableFieldsEquals(partialUpdatedPosterCv, getPersistedPosterCv(partialUpdatedPosterCv));
    }

    @Test
    @Transactional
    void patchNonExistingPosterCv() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        posterCv.setId(longCount.incrementAndGet());

        // Create the PosterCv
        PosterCvDTO posterCvDTO = posterCvMapper.toDto(posterCv);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPosterCvMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, posterCvDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(posterCvDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PosterCv in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchPosterCv() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        posterCv.setId(longCount.incrementAndGet());

        // Create the PosterCv
        PosterCvDTO posterCvDTO = posterCvMapper.toDto(posterCv);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPosterCvMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(posterCvDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PosterCv in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamPosterCv() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        posterCv.setId(longCount.incrementAndGet());

        // Create the PosterCv
        PosterCvDTO posterCvDTO = posterCvMapper.toDto(posterCv);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPosterCvMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(posterCvDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the PosterCv in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deletePosterCv() throws Exception {
        // Initialize the database
        insertedPosterCv = posterCvRepository.saveAndFlush(posterCv);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the posterCv
        restPosterCvMockMvc
            .perform(delete(ENTITY_API_URL_ID, posterCv.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return posterCvRepository.count();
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

    protected PosterCv getPersistedPosterCv(PosterCv posterCv) {
        return posterCvRepository.findById(posterCv.getId()).orElseThrow();
    }

    protected void assertPersistedPosterCvToMatchAllProperties(PosterCv expectedPosterCv) {
        assertPosterCvAllPropertiesEquals(expectedPosterCv, getPersistedPosterCv(expectedPosterCv));
    }

    protected void assertPersistedPosterCvToMatchUpdatableProperties(PosterCv expectedPosterCv) {
        assertPosterCvAllUpdatablePropertiesEquals(expectedPosterCv, getPersistedPosterCv(expectedPosterCv));
    }
}
