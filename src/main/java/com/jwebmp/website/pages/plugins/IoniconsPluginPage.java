package com.jwebmp.website.pages.plugins;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.catalog.PluginCatalog;

@NgComponent("jwebmp-plugin-ionicons")
@NgRoutable(path = "plugins/ionicons")
public class IoniconsPluginPage extends PluginDetailPage<IoniconsPluginPage> {
    public IoniconsPluginPage() {
        super(PluginCatalog.getById("ionicons").orElseThrow());
    }
}
