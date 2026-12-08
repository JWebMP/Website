package com.jwebmp.website.pages.realtime;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.core.base.angular.client.services.interfaces.INgComponent;
import com.jwebmp.webawesome.components.PageSize;
import com.jwebmp.webawesome.components.WaStack;
import com.jwebmp.website.pages.WebsitePage;

@NgComponent("jwebmp-rt-rabbitmq-code")
@NgRoutable(path = "real-time/rabbitmq-code-samples")
public class RabbitMQCodeSamplesPage extends WebsitePage<RabbitMQCodeSamplesPage>
        implements INgComponent<RabbitMQCodeSamplesPage> {
    public RabbitMQCodeSamplesPage() {
        var layout = new WaStack<>();
        layout.setGap(PageSize.ExtraLarge);
        var content = new WaStack<>();
        content.setGap(PageSize.Medium);
        content.add(
                codeBlockWithTitle(
                        "Server: publish to a RabbitMQ group",
                        """
                        var publisher = ServiceLoader.load(GuicedWebSocketOnPublish.class).stream()
                                .map(ServiceLoader.Provider::type)
                                .filter(type -> "com.jwebmp.rabbit".equals(type.getModule().getName()))
                                .findFirst()
                                .map(IGuiceContext::get)
                                .orElseThrow();
                        boolean sent = publisher.publish("live-feed", jsonPayload);
                        """));
        content.add(
                codeBlockWithTitle(
                        "Client: declarative subscription (Java component)",
                        """
                        var dashboard = new DivSimple<>();
                        dashboard.addAttribute("data-rabbit-groups", "live-feed");
                        dashboard.addConfiguration(AnnotationUtils.getNgComponentReference(RabbitMQDirective.class));
                        add(dashboard);
                        """));
        content.add(codeBlockWithTitle(
                "Setup: Maven + environment + module-info",
                "<!-- pom.xml -->\n<dependency>\n    <groupId>com.jwebmp</groupId>\n    <artifactId>jwebmp-rabbitmq</artifactId>\n</dependency>\n\n# Server AMQP connection\nRABBITMQ_HOST=localhost\nRABBITMQ_PORT=5672\n\n// module-info.java\nrequires com.jwebmp.rabbit;\nrequires com.guicedee.rabbit;\nuses com.guicedee.client.services.websocket.GuicedWebSocketOnPublish;",
                "xml"));
        layout.add(buildSection(
                null,
                "RabbitMQ Comms — Code",
                "Declare the group before publishing. The publisher reports whether it could send to the broker. Enable the Web STOMP plugin and use the same virtual host for the publisher and the browser.",
                true,
                content));
        getMain().add(layout);
    }
}
