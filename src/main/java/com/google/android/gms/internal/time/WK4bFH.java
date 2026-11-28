package com.google.android.gms.internal.time;

import android.os.Build;
import dalvik.system.VMStack;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class WK4bFH extends Mxizm49z {
    public static final boolean aXYSYCVY = ZzUok5.eszJ2B0a();
    public static final boolean eLbhX59K;
    public static final OKFkKs zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends OKFkKs {
        @Override // com.google.android.gms.internal.time.OKFkKs
        public EfnyevO eszJ2B0a(Class cls, int i10) {
            return EfnyevO.eszJ2B0a;
        }
    }

    static {
        String str = Build.FINGERPRINT;
        boolean z10 = true;
        if (str != null && !"robolectric".equals(str)) {
            z10 = false;
        }
        eLbhX59K = z10;
        zDWsfFRp = new MY3jR();
    }

    public static String uTIfLNK0() {
        try {
            return VMStack.getStackClass2().getName();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean uYRSwDm() {
        try {
            Class.forName("dalvik.system.VMStack").getMethod("getStackClass2", null);
            return ZzUok5.class.getName().equals(uTIfLNK0());
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.time.Mxizm49z
    public O4Wup9pT ivfTYNl(String str) {
        return LuF0Mbnr.ivfTYNl(str);
    }

    @Override // com.google.android.gms.internal.time.Mxizm49z
    public OKFkKs oZ7qYn() {
        return zDWsfFRp;
    }

    @Override // com.google.android.gms.internal.time.Mxizm49z
    public Acgsei zPJpxWz() {
        return IeqQhX.zDWsfFRp();
    }
}
