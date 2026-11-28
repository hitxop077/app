package p381mc;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AXWzg4r {
    public static final AXWzg4r eszJ2B0a = new AXWzg4r();

    public final void aXYSYCVY(String scope, String message) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public final String eLbhX59K(String str) {
        return (str == null || StringsKt.isBlank(str)) ? "MISSING" : "present";
    }

    public final void eszJ2B0a(String scope, String message) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
