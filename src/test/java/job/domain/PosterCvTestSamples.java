package job.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class PosterCvTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static PosterCv getPosterCvSample1() {
        return new PosterCv().id(1L).cv("cv1").lettreMotivation("lettreMotivation1");
    }

    public static PosterCv getPosterCvSample2() {
        return new PosterCv().id(2L).cv("cv2").lettreMotivation("lettreMotivation2");
    }

    public static PosterCv getPosterCvRandomSampleGenerator() {
        return new PosterCv()
            .id(longCount.incrementAndGet())
            .cv(UUID.randomUUID().toString())
            .lettreMotivation(UUID.randomUUID().toString());
    }
}
