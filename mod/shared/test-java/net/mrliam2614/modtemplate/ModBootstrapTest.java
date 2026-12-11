package net.mrliam2614.modtemplate;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ModBootstrapTest {
    @Test void physicalSideSelection() {
        assertTrue(ModBootstrap.supports("both", Platform.Side.SERVER));
        assertFalse(ModBootstrap.supports("client", Platform.Side.SERVER));
        assertTrue(ModBootstrap.supports("client", Platform.Side.CLIENT));
    }
}
