import org.example.Address;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AddressTest {

    @Test
    void isPostalCodeValidValid() {
        String postalCode = "A1A1A1";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(postalCode);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void isPostalCodeValid_WrongLength() {
        String postalCode = "A1A1A";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(postalCode);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void isPostalCodeValid_DigitsAndLettersSwapped() {
        String postalCode = "1A1A1A";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(postalCode);
        Assertions.assertEquals(expected, result);
    }
}
