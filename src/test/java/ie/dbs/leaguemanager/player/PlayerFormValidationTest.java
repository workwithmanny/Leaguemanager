package ie.dbs.leaguemanager.player;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class PlayerFormValidationTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
    }

    private PlayerForm formWithShirtNumber(int shirtNumber) {
        return new PlayerForm("Moses", "Super", "Forward", shirtNumber, 4L);
    }

    @Test
    void shouldAcceptNormalShirtNumber() {
        PlayerForm form = formWithShirtNumber(10);

        Set<ConstraintViolation<PlayerForm>> errors = validator.validate(form);

        assertTrue(errors.isEmpty());
    }

    @Test
    void shouldAcceptLowestShirtNumber() {
        PlayerForm form = formWithShirtNumber(1);

        Set<ConstraintViolation<PlayerForm>> errors = validator.validate(form);

        assertTrue(errors.isEmpty());
    }

    @Test
    void shouldAcceptHighestShirtNumber() {
        PlayerForm form = formWithShirtNumber(99);

        Set<ConstraintViolation<PlayerForm>> errors = validator.validate(form);

        assertTrue(errors.isEmpty());
    }

    @Test
    void shouldRejectShirtNumberZero() {
        PlayerForm form = formWithShirtNumber(0);

        Set<ConstraintViolation<PlayerForm>> errors = validator.validate(form);

        assertEquals(1, errors.size());
    }

    @Test
    void shouldRejectShirtNumberAboveNinetyNine() {
        PlayerForm form = formWithShirtNumber(100);

        Set<ConstraintViolation<PlayerForm>> errors = validator.validate(form);

        assertEquals(1, errors.size());
    }

    @Test
    void shouldRejectBlankFirstName() {
        PlayerForm form = new PlayerForm("", "Super", "Forward", 10, 4L);

        Set<ConstraintViolation<PlayerForm>> errors = validator.validate(form);

        assertFalse(errors.isEmpty());
    }
}