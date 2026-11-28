package p565sg;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    public final String aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w lNd998w = LNd998w.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String strEszJ2B0a = lNd998w.eszJ2B0a(applicationContext);
        return strEszJ2B0a == null ? "" : strEszJ2B0a;
    }

    public final String eszJ2B0a(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return aXYSYCVY(context) + "#" + i10;
    }
}
