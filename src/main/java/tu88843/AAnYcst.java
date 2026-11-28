package tu88843;

import android.app.ActivityManager;
import android.os.Looper;
import android.os.Process;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import ui8rywy.O5Z56VT6;
import y4gxcc7c.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final int aXYSYCVY = Process.myUid();
    public static final ScheduledExecutorService eLbhX59K = Executors.newSingleThreadScheduledExecutor();
    public static String zDWsfFRp = "";
    public static final Runnable ivfTYNl = new Runnable() { // from class: tu88843.MY3jR
        @Override // java.lang.Runnable
        public final void run() {
            AAnYcst.aXYSYCVY();
        }
    };

    public static final void aXYSYCVY() {
        if (btgy23u.MY3jR.zDWsfFRp(AAnYcst.class)) {
            return;
        }
        try {
            Object systemService = O5Z56VT6.q1ORKN().getSystemService("activity");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
            }
            eLbhX59K((ActivityManager) systemService);
        } catch (Exception unused) {
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AAnYcst.class);
        }
    }

    public static final void eLbhX59K(ActivityManager activityManager) {
        if (btgy23u.MY3jR.zDWsfFRp(AAnYcst.class) || activityManager == null) {
            return;
        }
        try {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState == null) {
                return;
            }
            for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                if (processErrorStateInfo.condition == 2 && processErrorStateInfo.uid == aXYSYCVY) {
                    Thread thread = Looper.getMainLooper().getThread();
                    Intrinsics.checkNotNullExpressionValue(thread, "getMainLooper().thread");
                    String strDUI84 = Lx1jI.dUI84(thread);
                    if (!Intrinsics.areEqual(strDUI84, zDWsfFRp) && Lx1jI.qLLw0g(thread)) {
                        zDWsfFRp = strDUI84;
                        y4gxcc7c.RFQ3AA8.MY3jR mY3jR = y4gxcc7c.RFQ3AA8.MY3jR.eszJ2B0a;
                        y4gxcc7c.RFQ3AA8.MY3jR.eszJ2B0a(processErrorStateInfo.shortMsg, strDUI84).dUI84();
                    }
                }
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AAnYcst.class);
        }
    }

    public static final void zDWsfFRp() {
        if (btgy23u.MY3jR.zDWsfFRp(AAnYcst.class)) {
            return;
        }
        try {
            eLbhX59K.scheduleWithFixedDelay(ivfTYNl, 0L, 500, TimeUnit.MILLISECONDS);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AAnYcst.class);
        }
    }
}
