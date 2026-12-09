package com.jwebmp.website.pages.plugins;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.catalog.PluginCatalog;

@NgComponent("jwebmp-plugin-graphql")
@NgRoutable(path = "plugins/graphql")
public class GraphQLPluginPage extends PluginDetailPage<GraphQLPluginPage> {
    public GraphQLPluginPage() {
        super(PluginCatalog.getById("graphql").orElseThrow());
    }
}
