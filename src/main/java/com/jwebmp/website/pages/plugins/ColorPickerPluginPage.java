package com.jwebmp.website.pages.plugins;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.catalog.PluginCatalog;

@NgComponent("jwebmp-plugin-colorpicker")
@NgRoutable(path = "plugins/colorpicker")
public class ColorPickerPluginPage extends PluginDetailPage<ColorPickerPluginPage> {
    public ColorPickerPluginPage() {
        super(PluginCatalog.getById("colorpicker").orElseThrow());
    }
}
