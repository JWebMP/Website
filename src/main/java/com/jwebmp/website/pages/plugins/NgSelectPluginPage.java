package com.jwebmp.website.pages.plugins;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.catalog.PluginCatalog;

@NgComponent("jwebmp-plugin-ng-select")
@NgRoutable(path = "plugins/ng-select")
public class NgSelectPluginPage extends PluginDetailPage<NgSelectPluginPage> {
    public NgSelectPluginPage() {
        super(PluginCatalog.getById("ng-select").orElseThrow());
    }
}
