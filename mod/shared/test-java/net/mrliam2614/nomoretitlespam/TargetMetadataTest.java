package net.mrliam2614.nomoretitlespam;

import java.util.Properties;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TargetMetadataTest {
    @Test void metadataMatchesTarget() throws Exception {
        var p = new Properties();
        try (var in = getClass().getResourceAsStream("mod-info.properties")) {
            assertNotNull(in);
            p.load(in);
        }
        assertEquals(ModConstants.ID, p.getProperty("id"));
        assertEquals(System.getProperty("template.target.minecraft"), p.getProperty("minecraft"));
        assertEquals(System.getProperty("template.target.loader"), p.getProperty("loader"));
    }
}
