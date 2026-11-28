package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GMtmhHQ {
    public static final String eszJ2B0a;

    static {
        String strRjljd6i = androidx.work.H8UuVVi.rjljd6i("ProcessUtils");
        Intrinsics.checkNotNullExpressionValue(strRjljd6i, "tagWithPrefix(\"ProcessUtils\")");
        eszJ2B0a = strRjljd6i;
    }

    public static final boolean aXYSYCVY(Context context, androidx.work.RFQ3AA8 configuration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        String strEszJ2B0a = eszJ2B0a(context);
        String strELbhX59K = configuration.eLbhX59K();
        return (strELbhX59K == null || strELbhX59K.length() == 0) ? Intrinsics.areEqual(strEszJ2B0a, context.getApplicationInfo().processName) : Intrinsics.areEqual(strEszJ2B0a, configuration.eLbhX59K());
    }

    public static final String eszJ2B0a(Context context) {
        Object next;
        if (Build.VERSION.SDK_INT >= 28) {
            return MY3jR.eszJ2B0a.eszJ2B0a();
        }
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, androidx.work.YcaGN.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Intrinsics.checkNotNull(objInvoke);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
        } catch (Throwable th2) {
            androidx.work.H8UuVVi.ivfTYNl().aXYSYCVY(eszJ2B0a, "Unable to check ActivityThread for processName", th2);
        }
        int iMyPid = Process.myPid();
        Object systemService = context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return null;
        }
        Iterator<T> it2 = runningAppProcesses.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((ActivityManager.RunningAppProcessInfo) next).pid != iMyPid);
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
        if (runningAppProcessInfo != null) {
            return runningAppProcessInfo.processName;
        }
        return null;
    }
}
