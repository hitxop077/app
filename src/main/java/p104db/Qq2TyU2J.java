package p104db;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Qq2TyU2J {
    public static boolean aXYSYCVY(String source, String... targets) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(targets, "targets");
        if (source.length() > 0) {
            int length = targets.length;
        }
        for (String str : targets) {
            if (StringsKt.startsWith$default(source, str, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public static boolean eszJ2B0a(String source, String... targets) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(targets, "targets");
        if (source.length() > 0) {
            int length = targets.length;
        }
        for (String str : targets) {
            if (StringsKt.endsWith$default(source, str, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}
