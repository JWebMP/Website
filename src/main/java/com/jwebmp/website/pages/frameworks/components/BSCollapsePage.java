package com.jwebmp.website.pages.frameworks.components;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.pages.frameworks.FrameworkComponentPage;
import com.jwebmp.website.pages.frameworks.BootstrapFrameworkPage;

@NgComponent("jwebmp-comp-bscollapse")
@NgRoutable(path = "frameworks/bootstrap/bscollapse")
public class BSCollapsePage extends FrameworkComponentPage<BSCollapsePage> {
    public BSCollapsePage() {
        super("bootstrap", "Bootstrap", BootstrapFrameworkPage.COMPONENTS.get(12));
        getMain().add(richText("[Try the Bootstrap WebAssembly example](/examples/webassembly/bootstrap.html) to see the adapted badge and toggle its detail panel. "
                + "See the [verified renderer and browser versions](/capabilities/webassembly).", "m"));
    }
}
