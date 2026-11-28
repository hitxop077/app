package bcbyb2;

import android.text.TextUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ANa7XE {
    public final U8IuGi0 eszJ2B0a;

    public ANa7XE(U8IuGi0 u8IuGi0) {
        this.eszJ2B0a = u8IuGi0;
    }

    public static ANa7XE eszJ2B0a(String str) {
        return new ANa7XE((TextUtils.isEmpty(str) || str.length() > 1) ? U8IuGi0.UNINITIALIZED : MoZI6DVe.eLbhX59K(str.charAt(0)));
    }

    public final U8IuGi0 aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String eLbhX59K() {
        return String.valueOf(MoZI6DVe.eszJ2B0a(this.eszJ2B0a));
    }
}
