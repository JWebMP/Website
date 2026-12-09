package com.jwebmp.website.pages.plugins;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.catalog.PluginCatalog;

@NgComponent("jwebmp-plugin-java-generator-client")
@NgRoutable(path = "plugins/java-generator-client")
public class JavaGeneratorClientPluginPage extends PluginDetailPage<JavaGeneratorClientPluginPage> {
    public JavaGeneratorClientPluginPage() {
        super(PluginCatalog.getById("java-generator-client").orElseThrow());
    }
}
