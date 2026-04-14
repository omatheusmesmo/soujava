package org.soujava;

import io.quarkiverse.roq.data.runtime.annotations.DataMapping;
import java.util.List;

@DataMapping(value = "menu", parentArray = false)
public record Menu(List<MenuItem> items) {

    public record MenuItem(
            String title,
            String path,
            String icon,
            String target,
            String styleClass) {
    }
}
