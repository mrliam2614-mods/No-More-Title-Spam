package net.mrliam2614.nomoretitlespam;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModConstantsTest {
    @Test void validIdentifier() {
        assertTrue(ModConstants.ID.matches("[a-z][a-z0-9_]{1,63}"));
    }
}
