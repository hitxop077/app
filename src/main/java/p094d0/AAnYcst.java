package p094d0;

import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AAnYcst {
    public static String eLbhX59K(String str, String str2, String str3) {
        return String.format("%s/troubleshooting/trace/SCREEN_TRACE/%s?utm_source=%s&utm_medium=%s", zDWsfFRp(str, str2), str3, "perf-android-sdk", "android-ide");
    }

    public static String eszJ2B0a(String str, String str2, String str3) {
        return String.format("%s/troubleshooting/trace/DURATION_TRACE/%s?utm_source=%s&utm_medium=%s", zDWsfFRp(str, str2), str3, "perf-android-sdk", "android-ide");
    }

    public static String zDWsfFRp(String str, String str2) {
        return String.format("%s/project/%s/performance/app/android:%s", "https://console.firebase.google.com", str, str2);
    }

    public static String aXYSYCVY(String str, String str2) {
        return String.format("%s/trends?utm_source=%s&utm_medium=%s", zDWsfFRp(str, str2), jGfEYZZVjlBl.LqnVwAEAJE, "android-ide");
    }
}
