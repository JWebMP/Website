package com.jwebmp.website.pages.plugins;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.catalog.PluginCatalog;

@NgComponent("jwebmp-plugin-pace")
@NgRoutable(path = "plugins/pace")
public class PacePluginPage extends PluginDetailPage<PacePluginPage> {
    public PacePluginPage() {
        super(PluginCatalog.getById("pace").orElseThrow());
    }
}
