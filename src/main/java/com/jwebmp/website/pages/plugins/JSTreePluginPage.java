package com.jwebmp.website.pages.plugins;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.catalog.PluginCatalog;

@NgComponent("jwebmp-plugin-jstree")
@NgRoutable(path = "plugins/jstree")
public class JSTreePluginPage extends PluginDetailPage<JSTreePluginPage> {
    public JSTreePluginPage() {
        super(PluginCatalog.getById("jstree").orElseThrow());
    }
}
