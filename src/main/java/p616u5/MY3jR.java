package p616u5;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static boolean eszJ2B0a(String path, String expectedPackageName) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(expectedPackageName, "expectedPackageName");
        return !new Regex("/data/user/\\d+/" + Regex.INSTANCE.escape(expectedPackageName) + "/files").matches(path);
    }
}
