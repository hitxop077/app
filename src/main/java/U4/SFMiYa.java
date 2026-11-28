package U4;

import android.os.Process;
import com.paytm.network.CJRCommonNetworkCall;
import java.io.File;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class SFMiYa {
    public final S5.MY3jR eszJ2B0a;
    public static final CJRCommonNetworkCall.VerticalId aXYSYCVY = CJRCommonNetworkCall.VerticalId.JARVIS;
    public static final String[] eLbhX59K = {"android.permission.USE_BIOMETRIC", "android.permission.USE_FINGERPRINT", "com.android.launcher.permission.INSTALL_SHORTCUT", "android.permission.REQUEST_INSTALL_PACKAGES", "android.permission.QUERY_ALL_PACKAGES", "android.permission.UPDATE_PACKAGES_WITHOUT_USER_ACTION", "android.permission.HIDE_OVERLAY_WINDOWS"};
    public static final String[] zDWsfFRp = {"com.topjohnwu.magisk", "io.github.vvb2060.magisk", "de.robv.android.xposed.installer", "org.meowcat.edxposed.manager", "org.lsposed.manager", "top.canyie.dreamland.manager", "me.weishu.exp", "com.android.vendinf", "moe.shizuku.redirectstorage", "me.weishu.kernelsu", "com.rifsxd.ksunext", "io.github.a13e300.ksuwebui", "me.bmax.apatch"};
    public static final String[] ivfTYNl = {"/data/adb/ksu", "/data/adb/ksud", "/data/adb/modules/"};
    public static final String[] osx7Pl0E = {"/sys/module/kernelsu", "/sys/module/ksu"};

    public SFMiYa(S5.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    public static final void aXYSYCVY(SFMiYa sFMiYa, String str, String str2, String str3) {
        S5.MY3jR mY3jR = sFMiYa.eszJ2B0a;
        if (mY3jR == null) {
            return;
        }
        mY3jR.aXYSYCVY(str, str2, "Non Blocker", str3, 0, 0L);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("event_label", str);
        linkedHashMap.put("event_label2", str2);
        linkedHashMap.put("event_label3", str3);
        linkedHashMap.put("vertical_name", aXYSYCVY);
        sFMiYa.eszJ2B0a.eszJ2B0a("NativeIntegrity", linkedHashMap);
        LNd998w.aXYSYCVY(str, str2);
    }

    public static boolean eLbhX59K(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            return new File(path).exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int eszJ2B0a() {
        try {
            return Process.myUid();
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static String zDWsfFRp(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod(CJRConstants.KEY_ACTION_GET, String.class).invoke(null, key);
            String str = objInvoke instanceof String ? (String) objInvoke : null;
            return str == null ? "" : str;
        } catch (Throwable unused) {
            return "";
        }
    }
}
