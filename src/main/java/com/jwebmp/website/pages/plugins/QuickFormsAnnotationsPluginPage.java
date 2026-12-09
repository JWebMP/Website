package com.jwebmp.website.pages.plugins;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.catalog.PluginCatalog;

@NgComponent("jwebmp-plugin-quick-forms-annotations")
@NgRoutable(path = "plugins/quick-forms-annotations")
public class QuickFormsAnnotationsPluginPage extends PluginDetailPage<QuickFormsAnnotationsPluginPage> {
    public QuickFormsAnnotationsPluginPage() {
        super(PluginCatalog.getById("quick-forms-annotations").orElseThrow());
    }
}
