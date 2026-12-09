package com.jwebmp.website.pages.plugins;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.website.catalog.PluginCatalog;

@NgComponent("jwebmp-plugin-file-upload")
@NgRoutable(path = "plugins/file-upload")
public class FileUploadPluginPage extends PluginDetailPage<FileUploadPluginPage> {
    public FileUploadPluginPage() {
        super(PluginCatalog.getById("file-upload").orElseThrow());
    }
}
