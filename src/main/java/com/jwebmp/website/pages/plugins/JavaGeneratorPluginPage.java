package com.jwebmp.website.pages.plugins;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.catalog.PluginCatalog;

@NgComponent("jwebmp-plugin-java-generator")
@NgRoutable(path = "plugins/java-generator")
public class JavaGeneratorPluginPage extends PluginDetailPage<JavaGeneratorPluginPage> {
    public JavaGeneratorPluginPage() {
        super(PluginCatalog.getById("java-generator").orElseThrow());
    }
}
