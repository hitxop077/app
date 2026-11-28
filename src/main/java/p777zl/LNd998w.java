package p777zl;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class LNd998w {
    public static final Uri.Builder eszJ2B0a(Uri.Builder builder, String key, String str) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str == null || StringsKt.isBlank(str)) {
            return builder;
        }
        Uri.Builder builderAppendQueryParameter = builder.appendQueryParameter(key, str);
        Intrinsics.checkNotNull(builderAppendQueryParameter);
        return builderAppendQueryParameter;
    }
}
