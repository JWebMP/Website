package com.jwebmp.website;

import com.jwebmp.core.base.angular.client.annotations.angular.NgApp;
import com.jwebmp.core.base.angular.services.NGApplication;
import com.jwebmp.core.base.html.Link;
import com.jwebmp.core.base.html.Script;
import com.jwebmp.webawesome.components.WebAwesomePageConfigurator;

@NgApp(value = "jwebmp-website", bootComponent = WebsiteBoot.class)
public class WebsiteApplication extends NGApplication<WebsiteApplication> {
    public WebsiteApplication() {
        WebAwesomePageConfigurator.setBasePath("/webawesome/");
        addAttribute("data-webawesome", "/webawesome/");
        addAttribute("class", "wa-brand-green");
        getHead().add(new Link<>()
                .setTag("link")
                .addAttribute("rel", "stylesheet")
                .addAttribute("href", "/webawesome/styles/webawesome.css"));
        getHead().add(new Script<>("/webawesome-icons.js", "module"));
        getOptions().setTitle("JWebMP — Type-Safe Web Components in Java");
    }
}
