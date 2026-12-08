package com.jwebmp.website.pages.plugins;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.catalog.PluginCatalog;
import com.jwebmp.website.catalog.PluginEntry;

import java.util.List;

@NgComponent("jwebmp-plugin-rabbitmq")
@NgRoutable(path = "plugins/rabbitmq")
public class RabbitMQPluginPage extends PluginDetailPage<RabbitMQPluginPage> {
    public RabbitMQPluginPage() {
        super(PluginCatalog.getById("rabbitmq").orElseThrow());
    }

    @Override
    protected List<PluginEntry.ExampleSnippet> pluginExamples() {
        return List.of(
                new PluginEntry.ExampleSnippet(
                        "Module Setup",
                        "Configure RabbitMQ in your module-info.java.",
                        "// module-info.java\nmodule com.myapp {\n    requires com.jwebmp.rabbit;\n    requires com.guicedee.rabbit;\n}",
                        "java"),
                new PluginEntry.ExampleSnippet(
                        "Angular Directive Usage",
                        "Import the RabbitMQ directive into the Angular component and pass one group name per directive.",
                        "<div data-rabbit-groups=\"notifications\">\n  Real-time content here\n</div>",
                        "html"));
    }

    @Override
    protected List<PluginEntry.SpiDetail> pluginSpiDetails() {
        return List.of(
                new PluginEntry.SpiDetail(
                        "GuicedWebSocketOnPublish",
                        "provides",
                        "Publishes group messages through the injected Vert.x RabbitMQ client"),
                new PluginEntry.SpiDetail(
                        "WebSocketGroupAdd",
                        "provides",
                        "Adds the group subscription directive to a JWebMP component"),
                new PluginEntry.SpiDetail(
                        "IGuiceScanModuleInclusions",
                        "provides",
                        "Ensures RabbitMQ packages are included in Guice scanning"));
    }

    @Override
    protected List<PluginEntry.ConfigEntry> pluginConfigurations() {
        return List.of(
                new PluginEntry.ConfigEntry("AMQP listener", "port", "5672", "Broker listener for the server publisher."),
                new PluginEntry.ConfigEntry(
                        "Web STOMP listener", "port", "15674", "Default broker port for browser connections to /ws."));
    }
}
