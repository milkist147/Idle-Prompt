/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.github.rwml.api.Extension
 *  io.github.rwml.api.ExtensionContext
 */
package com.milkist.idleprompt;

import com.milkist.idleprompt.IdlePromptGameScreenMixin;
import com.milkist.idleprompt.IdlePromptGameUpdateMixin;
import com.milkist.idleprompt.IdlePromptHudMixin;
import com.milkist.idleprompt.IdlePromptSettings;
import com.milkist.idleprompt.IdlePromptSettingsMixin;
import io.github.rwml.api.Extension;
import io.github.rwml.api.ExtensionContext;
import java.io.File;
import java.lang.instrument.Instrumentation;
import java.net.JarURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.List;
import java.util.jar.JarFile;

public final class IdlePromptExtension
implements Extension {
    public static volatile ExtensionContext CONTEXT;
    public static volatile Path CONFIG;
    public static final String COMPONENT_ID = "chatgpt-idle-prompt";
    private static final List<JarFile> APPENDED;

    public void onLoad(ExtensionContext extensionContext) throws Exception {
        CONTEXT = extensionContext;
        Files.createDirectories(extensionContext.dataDirectory(), new FileAttribute[0]);
        CONFIG = extensionContext.dataDirectory().resolve("settings.properties");
        IdlePromptSettings.load();
        IdlePromptExtension.exposeRwppClasses(extensionContext);
        extensionContext.mixin().register(IdlePromptHudMixin.class);
        extensionContext.mixin().register(IdlePromptGameUpdateMixin.class);
        extensionContext.mixin().register(IdlePromptSettingsMixin.class);
        extensionContext.mixin().register(IdlePromptGameScreenMixin.class);
        extensionContext.log("\u53d1\u5446\u63d0\u793a\u5668 1.0.6 \u5df2\u52a0\u8f7d\uff1b\u9ed8\u8ba4\u8fde\u7eed\u9759\u6b62 3 \u79d2\u540e\u8ba1\u5165\u3002\u8bbe\u7f6e\u6587\u4ef6\uff1a" + CONFIG);
    }

    private static void exposeRwppClasses(ExtensionContext extensionContext) {
        try {
            String string = "io/github/rwpp/ui/GameScreen.class";
            ClassLoader classLoader = extensionContext.mixin().getClass().getClassLoader();
            if (classLoader != null && classLoader.getResource(string) != null) {
                return;
            }
            URL uRL = extensionContext.classLoader().getResource(string);
            if (uRL == null || !"jar".equals(uRL.getProtocol())) {
                extensionContext.log("\u65e0\u6cd5\u5b9a\u4f4d RWPP UI \u7c7b\u8d44\u6e90\uff0cHUD \u62d3\u5c55\u6ce8\u518c\u53ef\u80fd\u5931\u8d25");
                return;
            }
            JarURLConnection jarURLConnection = (JarURLConnection)uRL.openConnection();
            File file = new File(jarURLConnection.getJarFileURL().toURI());
            Class<?> clazz = Class.forName("io.github.rwml.asm.RwmlAgent");
            Instrumentation instrumentation = (Instrumentation)clazz.getMethod("instrumentation", new Class[0]).invoke(null, new Object[0]);
            if (instrumentation == null) {
                extensionContext.log("RWML Instrumentation \u4e0d\u53ef\u7528\uff0c\u65e0\u6cd5\u66b4\u9732 RWPP HUD \u7c7b");
                return;
            }
            JarFile jarFile = new JarFile(file);
            instrumentation.appendToSystemClassLoaderSearch(jarFile);
            APPENDED.add(jarFile);
            extensionContext.log("\u5df2\u5c06 RWPP UI \u7c7b\u5e93\u52a0\u5165\u7cfb\u7edf\u7c7b\u52a0\u8f7d\u641c\u7d22\u8def\u5f84");
        }
        catch (Throwable throwable) {
            extensionContext.log("\u66b4\u9732 RWPP UI \u7c7b\u5931\u8d25", throwable);
        }
    }

    static {
        APPENDED = new ArrayList<JarFile>();
    }
}

