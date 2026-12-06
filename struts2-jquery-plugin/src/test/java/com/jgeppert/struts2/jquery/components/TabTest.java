package com.jgeppert.struts2.jquery.components;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;

import org.apache.struts2.interceptor.csp.CspNonceSource;
import org.apache.struts2.interceptor.csp.StrutsCspNonceReader;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

public class TabTest extends AbstractComponentBaseTest {
    @Nested
    class EvaluateParams {
        @Test
        void noneSet() {
            Tab tab = new Tab(valueStack, null, null);
            tab.setCspNonceReader(new StrutsCspNonceReader(CspNonceSource.SESSION.name()));
            tab.setScopedConstantProvider(NO_SCOPED_CONSTANTS);

            tab.evaluateParams();

            Map<String, Object> attributes = tab.getAttributes();

            assertThat(attributes)
                    .hasEntrySatisfying("id", id -> {
                        assertThat(id).isInstanceOfSatisfying(String.class,
                                idString -> assertThat(idString).startsWith("tab_"));
                    })
                    .doesNotContainKeys("parentTabbedPanel", "target", "closable");

        }

        @Test
        void allSet() {
            Tab tab = new Tab(valueStack, null, null);
            tab.setCspNonceReader(new StrutsCspNonceReader(CspNonceSource.SESSION.name()));
            tab.setScopedConstantProvider(NO_SCOPED_CONSTANTS);
            tab.setId("myId");

            tab.setClosable("false");
            tab.setTarget("targetDiv");

            tab.evaluateParams();

            Map<String, Object> attributes = tab.getAttributes();

            assertThat(attributes)
                    .containsEntry("id", "myId")
                    .containsEntry("target", "targetDiv")
                    .containsEntry("closable", false);
        }
    }
}
