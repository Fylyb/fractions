package pro1;
import org.junit.jupiter.api.Assertions;

class GcdTest1 {
    @org.junit.jupiter.api.Test
    void test()
    {
        Assertions.assertEquals(
                10,
                NumericUtils.gcd(20,50)

        );

        Assertions.assertEquals(
                1,
                NumericUtils.gcd(17,13)

        );

        Assertions.assertEquals(
                10,
                NumericUtils.gcd(100,10)

        );

        Assertions.assertEquals(
                5,
                NumericUtils.gcd(0,5)

        );

        Assertions.assertEquals(
                9,
                NumericUtils.gcd(9,9)

        );
    }
}
