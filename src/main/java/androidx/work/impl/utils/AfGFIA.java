package androidx.work.impl.utils;

import android.content.Context;
import android.os.PowerManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AfGFIA {
    public static final String eszJ2B0a;

    static {
        String strRjljd6i = androidx.work.H8UuVVi.rjljd6i("WakeLocks");
        Intrinsics.checkNotNullExpressionValue(strRjljd6i, "tagWithPrefix(\"WakeLocks\")");
        eszJ2B0a = strRjljd6i;
    }

    public static final PowerManager.WakeLock aXYSYCVY(Context context, String tag) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Object systemService = context.getApplicationContext().getSystemService("power");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String str = "WorkManager: " + tag;
        PowerManager.WakeLock wakeLock = ((PowerManager) systemService).newWakeLock(1, str);
        RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
        synchronized (rNKsLmd) {
        }
        Intrinsics.checkNotNullExpressionValue(wakeLock, "wakeLock");
        return wakeLock;
    }

    public static final void eszJ2B0a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
        synchronized (rNKsLmd) {
            linkedHashMap.putAll(rNKsLmd.eszJ2B0a());
            Unit unit = Unit.INSTANCE;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                androidx.work.H8UuVVi.ivfTYNl().qLLw0g(eszJ2B0a, "WakeLock held for " + str);
            }
        }
    }
}
