package job.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class SecteurTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Secteur getSecteurSample1() {
        return new Secteur().id(1L).nom("nom1");
    }

    public static Secteur getSecteurSample2() {
        return new Secteur().id(2L).nom("nom2");
    }

    public static Secteur getSecteurRandomSampleGenerator() {
        return new Secteur().id(longCount.incrementAndGet()).nom(UUID.randomUUID().toString());
    }
}
