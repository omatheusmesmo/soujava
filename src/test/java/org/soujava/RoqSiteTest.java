package org.soujava;

import io.mvnpm.raclette.types.Status;
import io.mvnpm.raclette.types.Uri;
import io.quarkiverse.roq.testing.RoqAndRoll;
import io.quarkiverse.roq.testing.RoqLinks;
import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@QuarkusTest
@RoqAndRoll
public class RoqSiteTest {

    @Test
    public void testNoBrokenInternalLinks() {
        Set<Uri> links = RoqLinks.collect();
        assertFalse(links.isEmpty(), "Expected generated site to contain links");

        Map<Uri, Status> broken = RoqLinks.checkInternal();
        assertTrue(broken.isEmpty(), () -> "Broken internal links found (" + broken.size() + "):\n"
                + formatBrokenLinks(broken));
    }

    @Test
    @EnabledIfSystemProperty(named = "roq.links.checkAll", matches = "true")
    public void checkAllLinksDiagnostic() {
        Map<Uri, Status> broken = RoqLinks.checkAll();
        System.out.println("=== RoqLinks.checkAll() diagnostic: " + broken.size() + " broken link(s) ===");
        System.out.println(formatBrokenLinks(broken));
    }

    private static String formatBrokenLinks(Map<Uri, Status> broken) {
        return broken.entrySet().stream()
                .sorted(Map.Entry.comparingByKey(Comparator.comparing(Uri::url)))
                .map(e -> "  " + e.getKey().url() + " -> " + e.getValue())
                .collect(Collectors.joining("\n"));
    }
}
