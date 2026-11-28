package net.one97.paytm.phoenix.util;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class O5Z56VT6 {
    public static final O5Z56VT6 eszJ2B0a = new O5Z56VT6();

    public static final String eszJ2B0a(String... values) {
        Intrinsics.checkNotNullParameter(values, "values");
        if (values.length == 1) {
            String string = Arrays.toString(values);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return "param " + string + " is missing or invalid.";
        }
        if (values.length <= 1) {
            return "parameters are expected but not given or invalid.";
        }
        String string2 = Arrays.toString(values);
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return "One of these params are missing or invalid - " + string2 + ".";
    }
}
