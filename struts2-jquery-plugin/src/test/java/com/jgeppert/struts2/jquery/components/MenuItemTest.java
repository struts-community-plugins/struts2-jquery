package com.jgeppert.struts2.jquery.components;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;

import org.apache.struts2.interceptor.csp.CspNonceSource;
import org.apache.struts2.interceptor.csp.StrutsCspNonceReader;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class MenuItemTest extends AbstractComponentBaseTest {
    @Nested
    class EvaluateParams {
        @Test
        void noneSet() {
            MenuItem menuItem = new MenuItem(valueStack, null, null);
            menuItem.setCspNonceReader(new StrutsCspNonceReader(CspNonceSource.SESSION.name()));
            menuItem.setScopedConstantProvider(NO_SCOPED_CONSTANTS);

            menuItem.evaluateParams();

            Map<String, Object> attributes = menuItem.getAttributes();

            assertThat(attributes)
                    .containsEntry("jqueryaction", "menuItem")
                    .hasEntrySatisfying("id", id -> {
                        assertThat(id).isInstanceOfSatisfying(String.class,
                                idString -> assertThat(idString).startsWith("menuItem_"));
                    })
                    .doesNotContainKeys("title", "menuIcon", "onClickTopics");

        }

        @Test
        void allSet() {
            MenuItem menuItem = new MenuItem(valueStack, null, null);
            menuItem.setCspNonceReader(new StrutsCspNonceReader(CspNonceSource.SESSION.name()));
            menuItem.setScopedConstantProvider(NO_SCOPED_CONSTANTS);
            menuItem.setId("myId");

            menuItem.setTitle("menu item title");
            menuItem.setMenuIcon("ui-icon-disk");
            menuItem.setOnClickTopics("theOnClickTopic");

            menuItem.evaluateParams();

            Map<String, Object> attributes = menuItem.getAttributes();

            assertThat(attributes)
                    .containsEntry("jqueryaction", "menuItem")
                    .containsEntry("id", "myId")
                    .containsEntry("title", "menu item title")
                    .containsEntry("menuIcon", "ui-icon-disk")
                    .containsEntry("onClickTopics", "theOnClickTopic");
        }
    }
}
