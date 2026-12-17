/*
 * Decompiled with CFR 0.152.
 */
package com.milkist.idleprompt;

import com.milkist.idleprompt.IdlePromptExtension;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.util.Properties;

public final class IdlePromptSettings {
    public static volatile boolean enabled = true;
    public static volatile float idleSeconds = 3.0f;
    public static volatile boolean alwaysVisible = true;
    public static volatile float durationSeconds = 5.0f;
    public static volatile boolean mouseInteraction = false;
    public static volatile int maxRows = 5;
    public static volatile float iconSizeDp = 22.0f;
    public static volatile float backingSizeDp = 32.0f;
    public static volatile float outlineThicknessDp = 0.75f;
    public static volatile int outlineColorIndex = 0;
    private static final Properties P = new Properties();

    public static synchronized void load() {
        try {
            if (IdlePromptExtension.CONFIG != null && Files.exists(IdlePromptExtension.CONFIG, new LinkOption[0])) {
                try (InputStream inputStream = Files.newInputStream(IdlePromptExtension.CONFIG, new OpenOption[0]);){
                    P.load(inputStream);
                }
            }
            enabled = Boolean.parseBoolean(P.getProperty("enabled", "true"));
            idleSeconds = Math.max(0.1f, Float.parseFloat(P.getProperty("idleSeconds", "3.0")));
            alwaysVisible = Boolean.parseBoolean(P.getProperty("alwaysVisible", "true"));
            durationSeconds = Math.max(0.1f, Float.parseFloat(P.getProperty("durationSeconds", "5.0")));
            mouseInteraction = Boolean.parseBoolean(P.getProperty("mouseInteraction", "false"));
            maxRows = Math.max(1, Math.min(20, Integer.parseInt(P.getProperty("maxRows", "5"))));
            iconSizeDp = Math.max(12.0f, Math.min(48.0f, Float.parseFloat(P.getProperty("iconSizeDp", "22.0"))));
            backingSizeDp = Math.max(16.0f, Math.min(72.0f, Float.parseFloat(P.getProperty("backingSizeDp", "32.0"))));
            outlineThicknessDp = Math.max(0.0f, Math.min(24.0f, Float.parseFloat(P.getProperty("outlineThicknessDp", "0.75"))));
            outlineColorIndex = Math.max(0, Math.min(4, Integer.parseInt(P.getProperty("outlineColorIndex", "0"))));
        }
        catch (Throwable throwable) {
            IdlePromptSettings.log("\u8bfb\u53d6\u8bbe\u7f6e\u5931\u8d25", throwable);
        }
    }

    public static synchronized void save() {
        try {
            Properties properties = new Properties();
            properties.setProperty("enabled", String.valueOf(enabled));
            properties.setProperty("idleSeconds", String.valueOf(idleSeconds));
            properties.setProperty("alwaysVisible", String.valueOf(alwaysVisible));
            properties.setProperty("durationSeconds", String.valueOf(durationSeconds));
            properties.setProperty("mouseInteraction", String.valueOf(mouseInteraction));
            properties.setProperty("maxRows", String.valueOf(maxRows));
            properties.setProperty("iconSizeDp", String.valueOf(iconSizeDp));
            properties.setProperty("backingSizeDp", String.valueOf(backingSizeDp));
            properties.setProperty("outlineThicknessDp", String.valueOf(outlineThicknessDp));
            properties.setProperty("outlineColorIndex", String.valueOf(outlineColorIndex));
            try (OutputStream outputStream = Files.newOutputStream(IdlePromptExtension.CONFIG, new OpenOption[0]);){
                properties.store(outputStream, "Idle Prompt settings");
            }
        }
        catch (Throwable throwable) {
            IdlePromptSettings.log("\u4fdd\u5b58\u8bbe\u7f6e\u5931\u8d25", throwable);
        }
    }

    static void log(String string, Throwable throwable) {
        try {
            if (IdlePromptExtension.CONTEXT != null) {
                IdlePromptExtension.CONTEXT.log(string, throwable);
            }
        }
        catch (Throwable throwable2) {
            // empty catch block
        }
    }
}

