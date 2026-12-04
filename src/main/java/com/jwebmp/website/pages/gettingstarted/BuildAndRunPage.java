package com.jwebmp.website.pages.gettingstarted;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.core.base.angular.client.annotations.structures.NgField;
import com.jwebmp.core.base.angular.client.annotations.structures.NgMethod;
import com.jwebmp.core.base.angular.client.services.interfaces.INgComponent;
import com.jwebmp.core.base.angular.components.NgIf;

import com.jwebmp.webawesome.components.PageSize;
import com.jwebmp.webawesome.components.WaStack;
import com.jwebmp.website.pages.WebsitePage;

@NgComponent("jwebmp-gs-build-run")
@NgRoutable(path = "getting-started/build-and-run")
@NgField("useGradle = false;")
@NgField("private _storageListener: any;")
@NgField("private _customListener: any;")
@NgImportReference(value = "OnDestroy, OnInit", reference = "@angular/core")
@NgMethod("""
        ngOnInit() {
            const saved = localStorage.getItem('jwebmp-build-tool');
            if (saved) { this.useGradle = saved === 'gradle'; }
            this._storageListener = (e: StorageEvent) => {
                if (e.key === 'jwebmp-build-tool') {
                    this.useGradle = e.newValue === 'gradle';
                }
            };
            this._customListener = (e: any) => {
                this.useGradle = e.detail;
            };
            window.addEventListener('storage', this._storageListener);
            window.addEventListener('jwebmp-build-tool-change', this._customListener);
        }""")
@NgMethod("""
        ngOnDestroy() {
            window.removeEventListener('storage', this._storageListener);
            window.removeEventListener('jwebmp-build-tool-change', this._customListener);
        }""")
public class BuildAndRunPage extends WebsitePage<BuildAndRunPage> implements INgComponent<BuildAndRunPage> {
    public BuildAndRunPage() {
        var layout = new WaStack<>();
        layout.setGap(PageSize.ExtraLarge);
        var content = new WaStack<>();
        content.setGap(PageSize.Medium);

        content.add(bodyText("Build your project. What happens next depends on your mode.", "m"));

        // Maven build command
        var mvnBuild = codeBlockWithTitle("Terminal — Maven", "mvn clean install");
        var mvnBuildIf = new NgIf("!useGradle");
        mvnBuildIf.add(mvnBuild);
        content.add(mvnBuildIf);

        // Gradle build command
        var gradleBuild = codeBlockWithTitle("Terminal — Gradle", "./gradlew build", "bash");
        var gradleBuildIf = new NgIf("useGradle");
        gradleBuildIf.add(gradleBuild);
        content.add(gradleBuildIf);

        content.add(bodyText(
                "In Angular mode, the build plugin generates TypeScript, runs npm install and "
                        + "ng build automatically. The output is a static SPA in the build target — deploy it "
                        + "to any web server, CDN, or serve it locally. No JWebMP server required.",
                "m"));

        content.add(codeBlockWithTitle("Angular mode — serve the static SPA (optional)", """
                        # The built SPA is in target/webroot/
                        # Serve it however you like — nginx, Apache, CDN, or:
                        npx serve target/webroot/my-app""", "bash"));

        content.add(bodyText(
                "In hosted mode, the Vert.x HTTP server serves the application. Start it " + "and open your browser.",
                "m"));

        content.add(codeBlockWithTitle("Hosted mode — start the server", """
                        java -jar target/my-app.jar

                        # Open http://localhost:8080""", "bash"));

        layout.add(buildSection("STEP 6", "Build and Run", "One command to build, one command to run.", true, content));
        var nativeExamples = new WaStack<>();
        nativeExamples.setGap(PageSize.Medium);
        nativeExamples.add(richText(
                "The [JWebMP Examples checkout](https://github.com/JWebMP/Examples/tree/80de4a6a59e8b1129ac32f4aa55328fafbe13a41) "
                        + "uses JWebMP 2.0.3-SNAPSHOT with Guiced 2.7.0-SNAPSHOT. On Linux x86-64 the same Chromium checks run against a JVM server and a GraalVM native executable. "
                        + "The core example also checks its jlink launcher by loading the page and receiving a correlated WebSocket reply.", "m"));
        nativeExamples.add(bodyText(
                "Use GraalVM CE JDK 25.0.5.1, Node 24.22.1 and the Maven 4 wrapper. Run these commands from the Examples checkout. "
                        + "The reactor check uses Docker for a disposable RabbitMQ broker. The community gallery serves its browser assets on loopback.", "m"));
        nativeExamples.add(codeBlockWithTitle("Verify the reactor and community gallery", """
                tools/verify-reactor.sh /tmp/jwebmp-reactor reactor
                tools/verify-reactor.sh /tmp/jwebmp-community community""", "bash"));
        nativeExamples.add(headingText("h3", "m", "Licensed grid, chart and calendar"));
        nativeExamples.add(bodyText(
                "The Java wrappers generate the order model at build time. The packaged server supplies the model and vendor scripts locally. "
                        + "In Chromium, expand the South group to find Field notebook and Pencil, export the heatmap as a PNG, and select the delivery on the Dispatch bay timeline.", "m"));
        nativeExamples.add(codeBlockWithTitle("Verify the licensed examples with your runtime keys", """
                LICENSED_EXAMPLE_ENV=/path/to/private/entitled.env tools/verify-reactor.sh /tmp/jwebmp-licensed licensed-data""", "bash"));
        nativeExamples.add(richText(
                "Use the [licensed fixture guide](https://github.com/JWebMP/Examples/blob/80de4a6a59e8b1129ac32f4aa55328fafbe13a41/docs/licensed-browser.md) "
                        + "for the required environment variables and the Font Awesome Pro and Web Awesome Pro kit checks. "
                        + "The [cross-product verification report](https://github.com/GuicedEE/DevelopmentSuite/blob/master/docs/native-image/verification/cross-product.json) lists the pinned Examples revision, artifact hashes, browser assertions and cleanup for the verified JVM, native and core jlink launches.", "m"));
        layout.add(buildSection("NATIVE IMAGE", "Run the native examples",
                "Build a native server and exercise it from a browser.", false, nativeExamples));
        getMain().add(layout);
    }
}
