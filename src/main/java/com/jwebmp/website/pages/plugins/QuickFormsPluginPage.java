package com.jwebmp.website.pages.plugins;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.catalog.PluginCatalog;

@NgComponent("jwebmp-plugin-quick-forms")
@NgRoutable(path = "plugins/quick-forms")
public class QuickFormsPluginPage extends PluginDetailPage<QuickFormsPluginPage> {
    public QuickFormsPluginPage() {
        super(PluginCatalog.getById("quick-forms").orElseThrow());
    }
}
