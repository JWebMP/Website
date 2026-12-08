package com.jwebmp.website.pages.plugins;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.catalog.PluginCatalog;
import com.jwebmp.website.catalog.PluginEntry;

import java.util.List;

@NgComponent("jwebmp-plugin-vertx")
@NgRoutable(path = "plugins/vertx")
public class VertxPluginPage extends PluginDetailPage<VertxPluginPage> {
    public static final List<PluginEntry.ComponentInfo> COMPONENTS = List.of(
            new PluginEntry.ComponentInfo(
                    "PageRoutes",
                    "JWebMPVertx.PageRoutes registers GET routes for pages annotated with @PageConfiguration.",
                    "com.jwebmp.vertx",
                    List.of(),
                    List.of(new PluginEntry.ExampleSnippet(
                            "Page route",
                            "Define a page served on the active Guiced router.",
                            """
                            @PageConfiguration(url = "/hello")
                            public class HomePage extends Page<HomePage> {
                                public HomePage() {
                                    super("Hello JWebMP");
                                    getBody().add(new H1<>().setText("Hello from Vert.x"));
                                }
                            }
                            """,
                            "java")),
                    List.of(),
                    List.of(new PluginEntry.MethodInfo(
                            "builder", "Router", "builder(Router router)", "Adds page routes to the supplied router.")),
                    List.of(),
                    List.of(),
                    List.of("VertxRouterConfigurator")));

    public VertxPluginPage() {
        super(PluginCatalog.getById("vertx").orElseThrow());
    }

    public static PluginEntry.ComponentInfo legacyEndpoint(String path) {
        return new PluginEntry.ComponentInfo(
                path,
                "This legacy HTTP endpoint is unregistered in the current connector. "
                        + "JWebMP Angular handles its event traffic through the STOMP endpoint.",
                null,
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                List.of());
    }

    @Override
    protected List<PluginEntry.ComponentInfo> pluginComponents() {
        return COMPONENTS;
    }

    @Override
    protected List<PluginEntry.ExampleSnippet> pluginExamples() {
        return List.of(
                new PluginEntry.ExampleSnippet(
                        "Start the server",
                        "Bootstrap Guiced and visit the URL from @PageConfiguration.",
                        "IGuiceContext.instance().inject();",
                        "java"),
                new PluginEntry.ExampleSnippet(
                        "Publish a group message",
                        "The default bridge publishes to the Vert.x event bus destination /toStomp/orders.",
                        """
                        @Inject
                        private IGuicedWebSocket broadcasts;

                        public void notifyOrders(String jsonPayload) {
                            broadcasts.broadcastMessage("orders", jsonPayload);
                        }
                        """,
                        "java"));
    }

    @Override
    protected List<PluginEntry.SpiDetail> pluginSpiDetails() {
        return List.of(
                new PluginEntry.SpiDetail(
                        "IGuiceModule", "provides", "Binds annotated pages and the default event-bus bridge."),
                new PluginEntry.SpiDetail(
                        "VertxRouterConfigurator", "provides", "Installs annotated page routes on the active router."));
    }

    @Override
    protected List<PluginEntry.ConfigEntry> pluginConfigurations() {
        return List.of(new PluginEntry.ConfigEntry(
                "BIND_JW_PAGES", "boolean", "true", "Registers the annotated JWebMP page routes."));
    }
}
