package com.jwebmp.website.pages.plugins.components;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.pages.plugins.PluginComponentPage;
import com.jwebmp.website.pages.plugins.VertxPluginPage;

@NgComponent("jwebmp-pcomp-vertx-page-routes")
@NgRoutable(path = "plugins/vertx/page-routes")
public class VertxPageRoutesPluginCompPage extends PluginComponentPage<VertxPageRoutesPluginCompPage> {
    public VertxPageRoutesPluginCompPage() {
        super("vertx", "Vert.x", VertxPluginPage.COMPONENTS.getFirst());
    }
}
