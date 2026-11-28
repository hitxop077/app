package an89d;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.os.WorkSource;
import java.lang.reflect.Method;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AXWzg4r {
    public static final Method aXYSYCVY;
    public static final Method dUI84;
    public static final Method eLbhX59K;
    public static final int eszJ2B0a;
    public static final Method ivfTYNl;
    public static final Method oZ7qYn;
    public static final Method osx7Pl0E;
    public static final Method rjljd6i;
    public static final Method zDWsfFRp;
    public static Boolean zPJpxWz;

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Method method6;
        Method method7;
        Method method8;
        Class cls = Integer.TYPE;
        eszJ2B0a = Process.myUid();
        try {
            method = WorkSource.class.getMethod("add", cls);
        } catch (Exception unused) {
            method = null;
        }
        aXYSYCVY = method;
        try {
            method2 = WorkSource.class.getMethod("add", cls, String.class);
        } catch (Exception unused2) {
            method2 = null;
        }
        eLbhX59K = method2;
        try {
            method3 = WorkSource.class.getMethod("size", null);
        } catch (Exception unused3) {
            method3 = null;
        }
        zDWsfFRp = method3;
        try {
            method4 = WorkSource.class.getMethod(CJRConstants.KEY_ACTION_GET, cls);
        } catch (Exception unused4) {
            method4 = null;
        }
        ivfTYNl = method4;
        try {
            method5 = WorkSource.class.getMethod("getName", cls);
        } catch (Exception unused5) {
            method5 = null;
        }
        osx7Pl0E = method5;
        if (U080F.qLLw0g()) {
            try {
                method6 = WorkSource.class.getMethod("createWorkChain", null);
            } catch (Exception unused6) {
                method6 = null;
            }
        } else {
            method6 = null;
        }
        dUI84 = method6;
        if (U080F.qLLw0g()) {
            try {
                method7 = Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", cls, String.class);
            } catch (Exception unused7) {
                method7 = null;
            }
        } else {
            method7 = null;
        }
        oZ7qYn = method7;
        if (U080F.qLLw0g()) {
            try {
                method8 = WorkSource.class.getMethod("isEmpty", null);
                try {
                    method8.setAccessible(true);
                } catch (Exception unused8) {
                }
            } catch (Exception unused9) {
                method8 = null;
            }
        } else {
            method8 = null;
        }
        rjljd6i = method8;
        zPJpxWz = null;
    }

    public static WorkSource aXYSYCVY(Context context, String str) {
        if (context != null && context.getPackageManager() != null && str != null) {
            try {
                ApplicationInfo applicationInfoELbhX59K = d3ujkzn.LNd998w.eszJ2B0a(context).eLbhX59K(str, 0);
                if (applicationInfoELbhX59K == null) {
                    "Could not get applicationInfo from package: ".concat(str);
                    return null;
                }
                int i10 = applicationInfoELbhX59K.uid;
                WorkSource workSource = new WorkSource();
                eszJ2B0a(workSource, i10, str);
                return workSource;
            } catch (PackageManager.NameNotFoundException unused) {
                "Could not find package: ".concat(str);
            }
        }
        return null;
    }

    public static synchronized boolean eLbhX59K(Context context) {
        Boolean bool = zPJpxWz;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            return false;
        }
        boolean z10 = fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
        zPJpxWz = Boolean.valueOf(z10);
        return z10;
    }

    public static void eszJ2B0a(WorkSource workSource, int i10, String str) {
        Method method = eLbhX59K;
        if (method != null) {
            if (str == null) {
                str = "";
            }
            try {
                method.invoke(workSource, Integer.valueOf(i10), str);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        Method method2 = aXYSYCVY;
        if (method2 != null) {
            try {
                method2.invoke(workSource, Integer.valueOf(i10));
            } catch (Exception unused2) {
            }
        }
    }

    public static int ivfTYNl(WorkSource workSource) {
        Method method = zDWsfFRp;
        if (method == null) {
            return 0;
        }
        try {
            Object objInvoke = method.invoke(workSource, null);
            f5zilcb.VVpVRy.uTIfLNK0(objInvoke);
            return ((Integer) objInvoke).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static boolean zDWsfFRp(WorkSource workSource) {
        Method method = rjljd6i;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(workSource, null);
                f5zilcb.VVpVRy.uTIfLNK0(objInvoke);
                return ((Boolean) objInvoke).booleanValue();
            } catch (Exception unused) {
            }
        }
        return ivfTYNl(workSource) == 0;
    }
}
