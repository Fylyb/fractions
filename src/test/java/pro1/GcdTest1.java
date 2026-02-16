package pro1;
import org.junit.jupiter.api.Assertions;

class GcdTest1 {
    @org.junit.jupiter.api.Test
    void test()
    {
        Assertions.assertEquals(
                0,
                NumericUtils.gcd(20,50)

        );
    }
}
