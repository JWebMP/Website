package com.jwebmp.website.pages.plugins;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.catalog.PluginCatalog;

@NgComponent("jwebmp-plugin-ion-range-slider")
@NgRoutable(path = "plugins/ion-range-slider")
public class IonRangeSliderPluginPage extends PluginDetailPage<IonRangeSliderPluginPage> {
    public IonRangeSliderPluginPage() {
        super(PluginCatalog.getById("ion-range-slider").orElseThrow());
    }
}
