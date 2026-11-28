package C5;

import android.content.Context;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ItX6BnZf {
    public static String aXYSYCVY(String sha256) {
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        String lowerCase = StringsKt.replace$default(sha256, p497q7.SFMiYa.COLON, "", false, 4, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static String eszJ2B0a(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return MY3jR.eszJ2B0a.aXYSYCVY(context, packageName);
    }
}
