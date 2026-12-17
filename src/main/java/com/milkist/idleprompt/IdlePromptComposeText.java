/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composer
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.text.TextStyle
 */
package com.milkist.idleprompt;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.text.TextStyle;
import java.lang.reflect.Method;

final class IdlePromptComposeText {
    private static volatile Method textMethod;

    private IdlePromptComposeText() {
    }

    private static long unspecified(String string, String string2) throws Exception {
        Object object = Class.forName(string).getField("Companion").get(null);
        for (Method method : object.getClass().getMethods()) {
            if (!method.getName().equals(string2)) continue;
            return ((Number)method.invoke(object, new Object[0])).longValue();
        }
        throw new NoSuchMethodException(string2);
    }

    static void draw(String string, Composer composer) throws Exception {
        Method genericDeclaration = textMethod;
        if (genericDeclaration == null) {
            for (Method genericDeclaration2 : Class.forName("androidx.compose.material3.TextKt").getDeclaredMethods()) {
                if (!genericDeclaration2.getName().equals("Text--4IGK_g") || genericDeclaration2.getParameterTypes().length != 21 || genericDeclaration2.getParameterTypes()[0] != String.class) continue;
                genericDeclaration = genericDeclaration2;
                break;
            }
            if (genericDeclaration == null) {
                throw new NoSuchMethodException("Compose Text(String) overload not found");
            }
            genericDeclaration.setAccessible(true);
            textMethod = genericDeclaration;
        }
        Class<?>[] genericDeclarationArray = genericDeclaration.getParameterTypes();
        Object[] objectArray = new Object[genericDeclarationArray.length];
        objectArray[0] = string;
        objectArray[1] = Modifier.Companion;
        objectArray[2] = ColorKt.Color((int)-1);
        objectArray[3] = IdlePromptComposeText.unspecified("androidx.compose.ui.unit.TextUnit", "getUnspecified-XSAIIZE");
        objectArray[4] = null;
        objectArray[5] = null;
        objectArray[6] = null;
        objectArray[7] = IdlePromptComposeText.unspecified("androidx.compose.ui.unit.TextUnit", "getUnspecified-XSAIIZE");
        objectArray[8] = null;
        objectArray[9] = null;
        objectArray[10] = IdlePromptComposeText.unspecified("androidx.compose.ui.unit.TextUnit", "getUnspecified-XSAIIZE");
        objectArray[11] = 0;
        objectArray[12] = true;
        objectArray[13] = 20;
        objectArray[14] = 1;
        objectArray[15] = null;
        objectArray[16] = TextStyle.Companion.getDefault();
        objectArray[17] = composer;
        objectArray[18] = 0;
        objectArray[19] = 0;
        objectArray[20] = 0;
        genericDeclaration.invoke(null, objectArray);
    }
}

