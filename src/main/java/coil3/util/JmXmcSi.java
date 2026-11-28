package coil3.util;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmXmcSi {
    public static final JmXmcSi eszJ2B0a = new JmXmcSi();

    public final String aXYSYCVY(String str) {
        if (StringsKt.isBlank(str)) {
            return null;
        }
        return eszJ2B0a(StringsKt.substringAfterLast(StringsKt.substringAfterLast$default(StringsKt.substringBeforeLast$default(StringsKt.substringBeforeLast$default(str, '#', (String) null, 2, (Object) null), '?', (String) null, 2, (Object) null), '/', (String) null, 2, (Object) null), '.', ""));
    }

    public final String eszJ2B0a(String str) {
        if (StringsKt.isBlank(str)) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str2 = (String) Jg4Z0Io9.eszJ2B0a.get(lowerCase);
        return str2 == null ? XR9Xco.eszJ2B0a(lowerCase) : str2;
    }
}
