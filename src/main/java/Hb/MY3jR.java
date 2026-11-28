package Hb;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import p133ea.HicDZW;
import tsv.lqd.Cx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR {
    public static final AtomicBoolean eszJ2B0a = new AtomicBoolean(false);
    public static final CountDownLatch aXYSYCVY = new CountDownLatch(2);

    public static void eszJ2B0a(Context context) {
        String dir;
        if (eszJ2B0a.compareAndSet(false, true) && context != null) {
            try {
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if (applicationInfo == null || (dir = applicationInfo.dataDir) == null) {
                    return;
                }
                List list = HicDZW.eszJ2B0a;
                Intrinsics.checkNotNullParameter(dir, "dir");
                cflp1x3.MY3jR.eszJ2B0a.eszJ2B0a();
                Cx.INSTANCE.p0(dir);
            } catch (Throwable unused) {
            }
        }
    }
}
