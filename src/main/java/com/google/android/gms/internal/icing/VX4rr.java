package com.google.android.gms.internal.icing;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class VX4rr extends RkdvoZ {
    private static final Map<Object, VX4rr> zzb = new ConcurrentHashMap();
    protected XaeRKn zzc = XaeRKn.eszJ2B0a();
    protected int zzd = -1;

    public static VX4rr aXYSYCVY(Class cls) {
        Map<Object, VX4rr> map = zzb;
        VX4rr vX4rr = map.get(cls);
        if (vX4rr == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                vX4rr = map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (vX4rr != null) {
            return vX4rr;
        }
        VX4rr vX4rr2 = (VX4rr) ((VX4rr) OTtpwH.oZ7qYn(cls)).eszJ2B0a(6, null, null);
        if (vX4rr2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, vX4rr2);
        return vX4rr2;
    }

    public static B7egvu dUI84() {
        return VaiTyLF.eLbhX59K();
    }

    public static void eLbhX59K(Class cls, VX4rr vX4rr) {
        zzb.put(cls, vX4rr);
    }

    public static Object ivfTYNl(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static DrXCNOo9 oZ7qYn() {
        return CWlPQz9u.eLbhX59K();
    }

    public static Db8eU7XV q1ORKN() {
        return HUx1xD.eLbhX59K();
    }

    public static Object zDWsfFRp(HUwff hUwff, String str, Object[] objArr) {
        return new HTDmd(hUwff, str, objArr);
    }

    public static ZnYtB8l zPJpxWz() {
        return AliKj1I.eLbhX59K();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return FtzTzIH2.eszJ2B0a().aXYSYCVY(getClass()).eLbhX59K(this, (VX4rr) obj);
        }
        return false;
    }

    public abstract Object eszJ2B0a(int i10, Object obj, Object obj2);

    public final int hashCode() {
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int iEszJ2B0a = FtzTzIH2.eszJ2B0a().aXYSYCVY(getClass()).eszJ2B0a(this);
        this.zza = iEszJ2B0a;
        return iEszJ2B0a;
    }

    @Override // com.google.android.gms.internal.icing.LzHtV
    public final /* bridge */ /* synthetic */ HUwff osx7Pl0E() {
        return (VX4rr) eszJ2B0a(6, null, null);
    }

    @Override // com.google.android.gms.internal.icing.HUwff
    public final /* bridge */ /* synthetic */ MCUSO rjljd6i() {
        ZQB7k zQB7k = (ZQB7k) eszJ2B0a(5, null, null);
        zQB7k.oZ7qYn(this);
        return zQB7k;
    }

    public final String toString() {
        return ANa7XE.eszJ2B0a(this, super.toString());
    }
}
