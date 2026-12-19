package com.jwebmp.website;

import com.jwebmp.core.base.angular.client.annotations.angular.NgApp;
import com.jwebmp.core.base.angular.services.NGApplication;
import com.jwebmp.core.base.html.Script;
import com.jwebmp.webawesome.components.WebAwesomePageConfigurator;

@NgApp(value = "jwebmp-website", bootComponent = WebsiteBoot.class)
public class WebsiteApplication extends NGApplication<WebsiteApplication> {
    public WebsiteApplication() {
        WebAwesomePageConfigurator.setWaKitCode("fad4033d8cb94cc4");
        // Keep the default Web Awesome theme and site palette when the kit adds its preset.
        getHead().add(new Script<>().addAttribute("type", "module").setText("""
                document.documentElement.classList.remove('wa-theme-active');
                document.getElementById('wa-custom-style')?.remove();
                """));
        addAttribute("class", "wa-brand-green");
        getOptions().setTitle("JWebMP — Type-Safe Web Components in Java");
    }
}
