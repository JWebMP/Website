package com.jwebmp.website.pages.capabilities;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.core.base.angular.client.services.interfaces.INgComponent;
import com.jwebmp.core.base.html.Link;
import com.jwebmp.webawesome.components.PageSize;
import com.jwebmp.webawesome.components.WaStack;
import com.jwebmp.website.pages.WebsitePage;

@NgComponent("jwebmp-cap-angular")
@NgRoutable(path = "capabilities/angular-generation")
public class AngularGenerationPage extends WebsitePage<AngularGenerationPage>
        implements INgComponent<AngularGenerationPage> {
    public AngularGenerationPage() {
        var layout = new WaStack<>();
        layout.setGap(PageSize.ExtraLarge);
        var content = new WaStack<>();
        content.setGap(PageSize.Medium);
        var grid = grid(2);
        grid.add(featureCard(
                "Component Generation",
                "@NgComponent, @NgDirective, @NgDataService — Java classes become Angular components with templates, imports, and lifecycle hooks. @NgField, @NgSignal, @NgMethod generate TypeScript class members.",
                null));
        grid.add(featureCard(
                "Routing",
                "@NgRoutable(path, redirectTo, pathMatch, parent, sortOrder) defines Angular routes. AngularRoutingModule scans annotated classes and builds RouterModule.forRoot(routes) with parent-child nesting.",
                null));
        grid.add(featureCard(
                "Build-Time Pipeline",
                "The Angular Maven Plugin discovers @NgApp classes, generates .ts sources, package.json, angular.json, tsconfig.json, installs npm dependencies, and runs ng build — all inside mvn install.",
                null));
        grid.add(featureCard(
                "Angular Control-Flow",
                "NgIf, NgFor, NgLet render Angular 17+ @if, @for, @let template syntax from Java. Structural directives composed server-side, rendered client-side.",
                null));
        grid.add(featureCard(
                "Guiced 2.7.0-SNAPSHOT browser example",
                "JWebMP renders TypeScript imports, fields and methods from Java annotations. The build host compiles the standalone component with Angular 22.2.6, CLI 22.2.7 and TypeScript 6.0.3. Two button clicks double the displayed value through a browser-loaded Wasm export.",
                "Verified in Chrome for Testing 159.0.8154.6 and Firefox 159.0 on Linux."));
        content.add(grid);
        var fixtureLink = new Link<>();
        fixtureLink.setTag("a");
        fixtureLink.addAttribute("href", "https://github.com/GuicedEE/guicedee-wasi-experiment/blob/7358a2e2644aca284162d7d89b14cf6ad49c8cf0/browser/README.md");
        fixtureLink.setText("Run the JWebMP browser fixture");
        content.add(fixtureLink);
        layout.add(buildSection(
                "ANGULAR",
                "Java-to-Angular Code Generation",
                "Java annotations generate standalone Angular components for the production build.",
                false,
                content));
        getMain().add(layout);
    }
}
