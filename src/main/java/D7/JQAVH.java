package D7;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();

    public final String eszJ2B0a(Context context) {
        if (context == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(jCurrentTimeMillis);
            return sb2.toString();
        }
        String strRrOpSI = p497q7.LNd998w.rrOpSI(context);
        Intrinsics.checkNotNullExpressionValue(strRrOpSI, "getUniqueDeviceId(...)");
        return strRrOpSI + System.nanoTime();
    }
}
