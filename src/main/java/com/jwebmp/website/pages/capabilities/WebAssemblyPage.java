package com.jwebmp.website.pages.capabilities;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.core.base.angular.client.services.interfaces.INgComponent;
import com.jwebmp.webawesome.components.PageSize;
import com.jwebmp.webawesome.components.WaStack;
import com.jwebmp.website.pages.WebsitePage;

@NgComponent("jwebmp-cap-webassembly")
@NgRoutable(path = "capabilities/webassembly")
public class WebAssemblyPage extends WebsitePage<WebAssemblyPage> implements INgComponent<WebAssemblyPage> {
    public WebAssemblyPage() {
        var examples = new WaStack<>();
        examples.setGap(PageSize.Medium);
        examples.add(headingText("h3", "m", "Bootstrap 5.3.8 badge and collapse"));
        examples.add(richText(
                "The Java renderer produced the same fragments on the JVM, in standalone Wasmtime and in browser Wasm for five inputs. "
                        + "Its Bootstrap 5 adapter emits `text-bg-primary` and `rounded-pill` for the badge and `data-bs-toggle` and `data-bs-target` for collapse. "
                        + "Both browsers displayed the escaped label and opened and closed the detail panel.", "m"));
        examples.add(richText("[Try the Bootstrap example](/examples/webassembly/bootstrap.html) · [Java badge renderer](https://github.com/GuicedEE/guicedee-wasi-experiment/blob/c8c0dfb34dc5b628182d0cbe9f863d08b448a0a0/browser/render/src/main/java/com/guicedee/wasi/render/BadgeRenderer.java)", "m"));
        examples.add(headingText("h3", "m", "Generated Angular component"));
        examples.add(richText(
                "JWebMP generated the component imports, field and method from Java annotations. The build host compiled the application with Angular 22.2.6, CLI/build 22.2.7 and TypeScript 6.0.3. "
                        + "In the page, each click on **Double** calls the Java `twice(int)` export in Wasm. The hosted run observed 1, 2 and 4.", "m"));
        examples.add(richText("[Try the Angular example](/examples/webassembly/angular.html) · [Java component generator](https://github.com/GuicedEE/guicedee-wasi-experiment/blob/c8c0dfb34dc5b628182d0cbe9f863d08b448a0a0/browser/render/src/main/java/com/guicedee/wasi/render/AngularSource.java)", "m"));
        examples.add(headingText("h3", "m", "Reproduce the browser checks"));
        examples.add(bodyText("The run used Guiced 2.7.0-SNAPSHOT and JWebMP client 2.0.3-20261203.222641-3. "
                + "The browser loads a TeaVM Wasm GC module and its JavaScript runtime. Angular generation and compilation run on the build host.", "m"));
        examples.add(richText("[Fixture and setup commands](https://github.com/GuicedEE/guicedee-wasi-experiment/blob/c8c0dfb34dc5b628182d0cbe9f863d08b448a0a0/browser/README.md) · [Hosted browser run](https://github.com/GuicedEE/guicedee-wasi-experiment/actions/runs/47222369029) · [Component support matrix](https://github.com/GuicedEE/guicedee-wasi-experiment/blob/ea18359fd4eb58022d9a5d63fa78efd53e081605/docs/browser-candidate-2.7.0-snapshot.md)", "m"));
        getMain().add(buildSection("WEBASSEMBLY", "WebAssembly in JWebMP",
                "These two examples passed in Chrome for Testing 159.0.8154.6 and Firefox 159.0 on Linux x86-64.", false, examples));
    }
}
