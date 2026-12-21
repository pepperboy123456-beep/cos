package math.gcdlcm;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GcdLcmTest {
    @Test
    void computesGcdAndLcmForExampleNumbers() {
        var factorsA = GcdLcm.getPrimeFactors(54);
        var factorsB = GcdLcm.getPrimeFactors(63);

        assertEquals(9L, GcdLcm.getGcd(factorsA, factorsB));
        assertEquals(378L, GcdLcm.getLcm(factorsA, factorsB));
    }
}
