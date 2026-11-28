package androidx.compose.ui.text.font;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Lx1jI {
    public static final boolean aXYSYCVY(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    public static int eLbhX59K(String str) {
        return str.hashCode();
    }

    public static String eszJ2B0a(String str) {
        if (str.length() > 0) {
            return str;
        }
        throw new IllegalArgumentException("name may not be empty");
    }

    public static String zDWsfFRp(String str) {
        return "DeviceFontFamilyName(name=" + str + ')';
    }
}
