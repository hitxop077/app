package p782zq;

import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {
    public String eszJ2B0a = String.valueOf(Build.VERSION.SDK_INT);
    public String aXYSYCVY = "android";
    public String eLbhX59K = String.valueOf(System.currentTimeMillis());

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String eLbhX59K() {
        return this.eLbhX59K;
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final void ivfTYNl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eszJ2B0a = str;
    }

    public final void osx7Pl0E(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eLbhX59K = str;
    }

    public final void zDWsfFRp(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.aXYSYCVY = str;
    }
}
