package com.google.android.gms.internal.icing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class FOuNY {
    public static final MNBnd aXYSYCVY;
    public static final MNBnd eLbhX59K;
    public static final Class eszJ2B0a;
    public static final MNBnd zDWsfFRp;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        eszJ2B0a = cls;
        aXYSYCVY = oZ7qYn(false);
        eLbhX59K = oZ7qYn(true);
        zDWsfFRp = new F2eIDhA8();
    }

    public static MNBnd aXYSYCVY() {
        return eLbhX59K;
    }

    public static void dUI84(Wg91SLQ wg91SLQ, Object obj, Object obj2, long j10) {
        AjKBk ajKBkZzb = (AjKBk) OTtpwH.rtsRj(obj, j10);
        AjKBk ajKBk = (AjKBk) OTtpwH.rtsRj(obj2, j10);
        if (!ajKBk.isEmpty()) {
            if (!ajKBkZzb.zzd()) {
                ajKBkZzb = ajKBkZzb.zzb();
            }
            ajKBkZzb.zza(ajKBk);
        }
        OTtpwH.oyaOvpOs(obj, j10, ajKBkZzb);
    }

    public static MNBnd eLbhX59K() {
        return zDWsfFRp;
    }

    public static MNBnd eszJ2B0a() {
        return aXYSYCVY;
    }

    public static void ivfTYNl(BgOcqi bgOcqi, Object obj, Object obj2) {
        bgOcqi.aXYSYCVY(obj2);
        throw null;
    }

    public static MNBnd oZ7qYn(boolean z10) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (MNBnd) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static void osx7Pl0E(MNBnd mNBnd, Object obj, Object obj2) {
        mNBnd.eszJ2B0a(obj, mNBnd.zDWsfFRp(mNBnd.aXYSYCVY(obj), mNBnd.aXYSYCVY(obj2)));
    }

    public static void rjljd6i(Class cls) {
        Class cls2;
        if (!VX4rr.class.isAssignableFrom(cls) && (cls2 = eszJ2B0a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static boolean zDWsfFRp(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
