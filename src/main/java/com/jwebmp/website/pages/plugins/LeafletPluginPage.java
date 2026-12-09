package com.jwebmp.website.pages.plugins;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.catalog.PluginCatalog;

@NgComponent("jwebmp-plugin-leaflet")
@NgRoutable(path = "plugins/leaflet")
public class LeafletPluginPage extends PluginDetailPage<LeafletPluginPage> {
    public LeafletPluginPage() {
        super(PluginCatalog.getById("leaflet").orElseThrow());
    }
}
