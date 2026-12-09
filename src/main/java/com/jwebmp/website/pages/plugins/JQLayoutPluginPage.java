package com.jwebmp.website.pages.plugins;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.catalog.PluginCatalog;

@NgComponent("jwebmp-plugin-jq-layout")
@NgRoutable(path = "plugins/jq-layout")
public class JQLayoutPluginPage extends PluginDetailPage<JQLayoutPluginPage> {
    public JQLayoutPluginPage() {
        super(PluginCatalog.getById("jq-layout").orElseThrow());
    }
}
