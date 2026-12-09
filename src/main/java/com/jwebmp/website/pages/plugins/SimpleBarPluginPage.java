package com.jwebmp.website.pages.plugins;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.catalog.PluginCatalog;

@NgComponent("jwebmp-plugin-simple-bar")
@NgRoutable(path = "plugins/simple-bar")
public class SimpleBarPluginPage extends PluginDetailPage<SimpleBarPluginPage> {
    public SimpleBarPluginPage() {
        super(PluginCatalog.getById("simple-bar").orElseThrow());
    }
}
