package job.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class EntrepriseTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Entreprise getEntrepriseSample1() {
        return new Entreprise().id(1L).nom("nom1").adresse("adresse1").region("region1").email("email1").motDePasse("motDePasse1");
    }

    public static Entreprise getEntrepriseSample2() {
        return new Entreprise().id(2L).nom("nom2").adresse("adresse2").region("region2").email("email2").motDePasse("motDePasse2");
    }

    public static Entreprise getEntrepriseRandomSampleGenerator() {
        return new Entreprise()
            .id(longCount.incrementAndGet())
            .nom(UUID.randomUUID().toString())
            .adresse(UUID.randomUUID().toString())
            .region(UUID.randomUUID().toString())
            .email(UUID.randomUUID().toString())
            .motDePasse(UUID.randomUUID().toString());
    }
}
