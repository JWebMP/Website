package com.jwebmp.website.pages.plugins;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.catalog.PluginCatalog;
import com.jwebmp.website.catalog.PluginEntry;

import java.util.List;

@NgComponent("jwebmp-plugin-core")
@NgRoutable(path = "plugins/core")
public class CorePluginPage extends PluginDetailPage<CorePluginPage> {
    public static final List<PluginEntry.ComponentInfo> COMPONENTS = List.of(
            new PluginEntry.ComponentInfo(
                    "Page",
                    "Top-level HTML page container with head, body, CSS/JS queues, and rendering pipeline",
                    "com.jwebmp.core",
                    List.of(
                            new PluginEntry.PropertyInfo(
                                    "title", "String", "null", "The page title shown in the browser tab"),
                            new PluginEntry.PropertyInfo(
                                    "tiny", "boolean", "false", "Minifies HTML output, removing whitespace"),
                            new PluginEntry.PropertyInfo("author", "String", "null", "The page author meta tag")),
                    List.of(new PluginEntry.ExampleSnippet(
                            "Build a Page",
                            "Create an HTML page with components",
                            """
                            import com.jwebmp.core.Page;
                            import com.jwebmp.core.base.html.H1;
                            import com.jwebmp.core.base.html.Paragraph;

                            // In your page builder
                            Page<?> page = new Page<>("My App");
                            page.getBody().add(new H1<>().setText("Hello"));
                            page.getBody().add(new Paragraph<>("Welcome"));
                            String html = page.toString(true);
                            """,
                            "java")),
                    List.of(new PluginEntry.ConstructorInfo("Page()", "Creates an empty HTML page with head and body")),
                    List.of(
                            new PluginEntry.MethodInfo("getBody", "Body", "getBody()", "Returns the page body element"),
                            new PluginEntry.MethodInfo("getHead", "Head", "getHead()", "Returns the page head element"),
                            new PluginEntry.MethodInfo(
                                    "getOptions", "PageOptions", "getOptions()", "Returns title and document metadata settings"),
                            new PluginEntry.MethodInfo(
                                    "setTiny", "Page", "setTiny(boolean tiny)", "Enables minified HTML output"),
                            new PluginEntry.MethodInfo(
                                    "toString", "String", "toString(boolean outputHtml)", "Renders the page as HTML")),
                    List.of(),
                    List.of(),
                    List.of("IPage", "IComponentHierarchyBase")),
            new PluginEntry.ComponentInfo(
                    "DivSimple",
                    "Simplified div element for quick component authoring without generics complexity",
                    "com.jwebmp.core.base.html",
                    List.of(
                            new PluginEntry.PropertyInfo("tag", "String", "div", "The HTML tag name"),
                            new PluginEntry.PropertyInfo("text", "String", "null", "The text content of the div")),
                    List.of(new PluginEntry.ExampleSnippet(
                            "Simple Div",
                            "Create a div with text and a child",
                            "DivSimple&lt;?&gt; div = new DivSimple&lt;&gt;();\ndiv.setText(\"Hello World\");\ndiv.setID(\"myDiv\");\ndiv.addClass(\"container\");\ndiv.add(new Paragraph&lt;&gt;().setText(\"Child paragraph\"));",
                            "java")),
                    List.of(
                            new PluginEntry.ConstructorInfo("DivSimple()", "Creates an empty div"),
                            new PluginEntry.ConstructorInfo(
                                    "DivSimple(String text)", "Creates a div with text content")),
                    List.of(
                            new PluginEntry.MethodInfo(
                                    "setText", "DivSimple", "setText(String text)", "Sets the text content"),
                            new PluginEntry.MethodInfo("setID", "DivSimple", "setID(String id)", "Sets the element ID"),
                            new PluginEntry.MethodInfo(
                                    "addClass", "DivSimple", "addClass(String className)", "Adds a CSS class"),
                            new PluginEntry.MethodInfo(
                                    "add",
                                    "DivSimple",
                                    "add(IComponentHierarchyBase child)",
                                    "Adds a child component")),
                    List.of(),
                    List.of(),
                    List.of("IComponentHierarchyBase", "GlobalChildren")),
            new PluginEntry.ComponentInfo(
                    "Paragraph",
                    "HTML paragraph element with CSS styling and phrasing content",
                    "com.jwebmp.core.base.html",
                    List.of(
                            new PluginEntry.PropertyInfo("text", "String", "empty", "HTML content inside the paragraph"),
                            new PluginEntry.PropertyInfo(
                                    "textOnly", "boolean", "false", "Render the content directly without the paragraph tag")),
                    List.of(new PluginEntry.ExampleSnippet(
                            "Paragraph",
                            "Centre a paragraph with CSS and escape external plain text before rendering it.",
                            """
                            import com.jwebmp.core.base.html.Paragraph;
                            import com.jwebmp.core.utilities.EscapeChars;

                            // In your component builder
                            String plainText = "Orders < 10";
                            Paragraph<?> paragraph = new Paragraph<>(EscapeChars.forHTML(plainText));
                            paragraph.addStyle("text-align", "center");
                            """,
                            "java")),
                    List.of(
                            new PluginEntry.ConstructorInfo("Paragraph()", "Creates an empty paragraph"),
                            new PluginEntry.ConstructorInfo("Paragraph(String text)", "Creates a paragraph with text")),
                    List.of(
                            new PluginEntry.MethodInfo(
                                    "setText", "Paragraph", "setText(String text)", "Sets the HTML content"),
                            new PluginEntry.MethodInfo(
                                    "addStyle",
                                    "Paragraph",
                                    "addStyle(String property, String value)",
                                    "Sets an inline CSS property such as text-align")),
                    List.of(),
                    List.of(),
                    List.of("IComponentHierarchyBase", "GlobalChildren")),
            new PluginEntry.ComponentInfo(
                    "Table",
                    "HTML table with typed header, body, and footer sections",
                    "com.jwebmp.core.base.html",
                    List.of(),
                    List.of(new PluginEntry.ExampleSnippet(
                            "HTML Table",
                            "Create a table with a caption, column header and data row.",
                            """
                            import com.jwebmp.core.base.html.Table;
                            import com.jwebmp.core.base.html.TableBodyGroup;
                            import com.jwebmp.core.base.html.TableCaption;
                            import com.jwebmp.core.base.html.TableCell;
                            import com.jwebmp.core.base.html.TableHeaderCell;
                            import com.jwebmp.core.base.html.TableHeaderGroup;
                            import com.jwebmp.core.base.html.TableRow;

                            // In your component builder
                            Table<?> table = new Table<>();
                            table.add(new TableCaption<>("Contacts"));

                            var header = new TableHeaderGroup<>();
                            var headerRow = new TableRow<>();
                            headerRow.add(new TableHeaderCell<>("Name"));
                            header.add(headerRow);
                            table.add(header);

                            var body = new TableBodyGroup<>();
                            var row = new TableRow<>();
                            row.add(new TableCell<>("Alice"));
                            body.add(row);
                            table.add(body);
                            """,
                            "java")),
                    List.of(new PluginEntry.ConstructorInfo("Table()", "Creates an empty table element")),
                    List.of(
                            new PluginEntry.MethodInfo(
                                    "add", "Table", "add(TableChildren child)", "Adds a caption, section or row to the table")),
                    List.of(),
                    List.of(),
                    List.of("IComponentHierarchyBase")),
            new PluginEntry.ComponentInfo(
                    "Form",
                    "HTML form element with action, method, and input bindings",
                    "com.jwebmp.core.base.html",
                    List.of(
                            new PluginEntry.PropertyInfo("action", "String", "null", "The form submission URL"),
                            new PluginEntry.PropertyInfo("method", "String", "get", "Submission method, such as get or post"),
                            new PluginEntry.PropertyInfo(
                                    "enctype", "String", "application/x-www-form-urlencoded", "Encoding for POST submissions")),
                    List.of(new PluginEntry.ExampleSnippet(
                            "HTML Form",
                            "Configure a form to submit a named input.",
                            """
                            import com.jwebmp.core.base.html.Button;
                            import com.jwebmp.core.base.html.Form;
                            import com.jwebmp.core.base.html.attributes.FormAttributes;
                            import com.jwebmp.core.base.html.inputs.InputTextType;

                            // In your component builder
                            Form<?> form = new Form<>();
                            form.addAttribute(FormAttributes.Action, "/submit");
                            form.addAttribute(FormAttributes.Method, "post");
                            var name = new InputTextType<>().setName("name").setRequired();
                            name.addAttribute("aria-label", "Name");
                            form.add(name);
                            var submit = new Button<>("Submit");
                            submit.addAttribute("type", "submit");
                            form.add(submit);
                            """,
                            "java")),
                    List.of(new PluginEntry.ConstructorInfo("Form()", "Creates an empty form element")),
                    List.of(
                            new PluginEntry.MethodInfo(
                                    "addAttribute", "Form", "addAttribute(FormAttributes attribute, String value)",
                                    "Configures the action, method or encoding through typed HTML attributes"),
                            new PluginEntry.MethodInfo(
                                    "setNoValidate", "Form", "setNoValidate(boolean noValidate)",
                                    "Controls browser validation on form submission"),
                            new PluginEntry.MethodInfo(
                                    "add", "Form", "add(IComponentHierarchyBase child)", "Adds a form child element")),
                    List.of(new PluginEntry.EventInfo("submit", "Fired when the form is submitted")),
                    List.of(),
                    List.of("IComponentHierarchyBase")),
            new PluginEntry.ComponentInfo(
                    "InputTextType",
                    "Typed text input element with placeholder, value, and validation",
                    "com.jwebmp.core.base.html.inputs",
                    List.of(
                            new PluginEntry.PropertyInfo(
                                    "placeholder", "String", "null", "Placeholder text shown when empty"),
                            new PluginEntry.PropertyInfo("value", "String", "null", "The input value"),
                            new PluginEntry.PropertyInfo(
                                    "required", "boolean", "false", "Whether the field is required"),
                            new PluginEntry.PropertyInfo("maxlength", "int", "unset", "Maximum character length"),
                            new PluginEntry.PropertyInfo("pattern", "String", "null", "Regex validation pattern"),
                            new PluginEntry.PropertyInfo(
                                    "readonly", "boolean", "false", "Whether the input is read-only")),
                    List.of(new PluginEntry.ExampleSnippet(
                            "Text Input",
                            "Create a required text input",
                            """
                            import com.jwebmp.core.base.html.inputs.InputTextType;

                            // In your component builder
                            InputTextType<?> input = new InputTextType<>();
                            input.setPlaceholder("Enter your name");
                            input.setRequired();
                            input.setMaximumLength(100);
                            """,
                            "java")),
                    List.of(new PluginEntry.ConstructorInfo("InputTextType()", "Creates a text input element")),
                    List.of(
                            new PluginEntry.MethodInfo(
                                    "setPlaceholder",
                                    "InputTextType",
                                    "setPlaceholder(String placeholder)",
                                    "Sets the placeholder text"),
                            new PluginEntry.MethodInfo(
                                    "setValue", "InputTextType", "setValue(String value)", "Sets the input value"),
                            new PluginEntry.MethodInfo(
                                    "setRequired",
                                    "InputTextType",
                                    "setRequired()",
                                    "Makes the field required"),
                            new PluginEntry.MethodInfo(
                                    "setMaximumLength",
                                    "InputTextType",
                                    "setMaximumLength(int maximumLength)",
                                    "Sets the max character length"),
                            new PluginEntry.MethodInfo(
                                    "setPattern",
                                    "InputTextType",
                                    "setPattern(String pattern)",
                                    "Sets a regex validation pattern")),
                    List.of(
                            new PluginEntry.EventInfo("input", "Fired on every keystroke"),
                            new PluginEntry.EventInfo("change", "Fired when the value changes and focus is lost")),
                    List.of(),
                    List.of("IComponentHierarchyBase", "BSFormChildren")),
            new PluginEntry.ComponentInfo(
                    "Feature",
                    "Wraps JavaScript libraries with typed options, CSS/JS references, and render hooks",
                    "com.jwebmp.core.base",
                    List.of(
                            new PluginEntry.PropertyInfo("name", "String", "null", "The feature name identifier"),
                            new PluginEntry.PropertyInfo(
                                    "component",
                                    "IComponentHierarchyBase",
                                    "null",
                                    "The component this feature is attached to"),
                            new PluginEntry.PropertyInfo("sortOrder", "int", "500", "Render order among features")),
                    List.of(new PluginEntry.ExampleSnippet(
                            "Custom Feature",
                            "Create a feature that runs JavaScript on a component",
                            "public class FadeInFeature extends Feature&lt;FadeInFeature&gt; {\n    public FadeInFeature(IComponentHierarchyBase component) {\n        super(\"FadeIn\", component);\n    }\n    @Override\n    protected void assignFunctionsToComponent() {\n        addQuery(\"$('#\" + getComponent().getID() + \"').fadeIn();\");\n    }\n}",
                            "java")),
                    List.of(
                            new PluginEntry.ConstructorInfo("Feature(String name)", "Creates a feature with a name"),
                            new PluginEntry.ConstructorInfo(
                                    "Feature(String name, IComponentHierarchyBase component)",
                                    "Creates a feature attached to a component")),
                    List.of(
                            new PluginEntry.MethodInfo(
                                    "assignFunctionsToComponent",
                                    "void",
                                    "assignFunctionsToComponent()",
                                    "Override to define the JavaScript for this feature"),
                            new PluginEntry.MethodInfo(
                                    "addQuery",
                                    "Feature",
                                    "addQuery(String javascript)",
                                    "Adds a JavaScript query string"),
                            new PluginEntry.MethodInfo(
                                    "getComponent",
                                    "IComponentHierarchyBase",
                                    "getComponent()",
                                    "Returns the attached component"),
                            new PluginEntry.MethodInfo(
                                    "addCssReference",
                                    "Feature",
                                    "addCssReference(CSSReference ref)",
                                    "Adds a CSS reference"),
                            new PluginEntry.MethodInfo(
                                    "addJavaScriptReference",
                                    "Feature",
                                    "addJavaScriptReference(JavascriptReference ref)",
                                    "Adds a JavaScript reference")),
                    List.of(),
                    List.of(),
                    List.of("IFeature")));

    public CorePluginPage() {
        super(PluginCatalog.getById("core").orElseThrow());
    }

    @Override
    protected List<PluginEntry.ComponentInfo> pluginComponents() {
        return COMPONENTS;
    }

    @Override
    protected List<PluginEntry.ExampleSnippet> pluginExamples() {
        return List.of(
                new PluginEntry.ExampleSnippet(
                        "Create a Page with Components",
                        "Build a full HTML page with nested div, heading, and paragraph.",
                        "Page<?> page = new Page<>(\"Welcome\");\nDivSimple<?> container = new DivSimple<>();\ncontainer.add(new H1<>().setText(\"Hello\"));\ncontainer.add(new Paragraph<>(\"Welcome to JWebMP\"));\npage.getBody().add(container);\nString html = page.toString(true);",
                        "java"),
                new PluginEntry.ExampleSnippet(
                        "Server-Driven Click Event",
                        "Attach a server-side click handler that runs Java code when the button is clicked.",
                        """
                        import com.jwebmp.core.base.ajax.AjaxCall;
                        import com.jwebmp.core.base.ajax.AjaxResponse;
                        import com.jwebmp.core.events.click.ClickAdapter;
                        import io.smallrye.mutiny.Uni;

                        public final class SaveClick extends ClickAdapter<SaveClick> {
                            @Override
                            public Uni<Void> onClick(AjaxCall<?> call, AjaxResponse<?> response) {
                                response.addDataResponse("save-status", "Received");
                                return Uni.createFrom().voidItem();
                            }
                        }

                        // In your component builder, after constructing a Button
                        // button.addEvent(new SaveClick());
                        """,
                        "java"));
    }

    @Override
    protected List<PluginEntry.SpiDetail> pluginSpiDetails() {
        return List.of(
                new PluginEntry.SpiDetail(
                        "IPageConfigurator",
                        "uses",
                        "Discovered at startup to inject CSS/JS references and configure the page before rendering"),
                new PluginEntry.SpiDetail(
                        "IPage",
                        "uses",
                        "Page implementations discovered via ServiceLoader for automatic route registration"),
                new PluginEntry.SpiDetail(
                        "IGuiceModule",
                        "provides",
                        "Registers core Guice bindings for component model, event system, and rendering pipeline"),
                new PluginEntry.SpiDetail(
                        "IOnComponentConfigured",
                        "provides",
                        "Callback fired after each component is configured, enabling post-processing hooks"),
                new PluginEntry.SpiDetail(
                        "ScriptProvider",
                        "uses",
                        "Provides dynamic JavaScript fragments injected into the page at render time"));
    }

    @Override
    protected List<PluginEntry.ConfigEntry> pluginConfigurations() {
        return List.of(
                new PluginEntry.ConfigEntry(
                        "Page.setTiny(boolean)",
                        "boolean",
                        "false",
                        "Enable compact HTML rendering"));
    }
}
