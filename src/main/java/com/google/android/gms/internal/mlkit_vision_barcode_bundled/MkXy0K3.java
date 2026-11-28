package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MkXy0K3 extends VX4rr {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected IWl30kg zzc = IWl30kg.eLbhX59K();

    public static QeEV5ji bsO5Vo(QeEV5ji qeEV5ji) {
        int size = qeEV5ji.size();
        return qeEV5ji.rtsRj(size == 0 ? 10 : size + size);
    }

    public static Object c1pvtY(FgkUs1 fgkUs1, String str, Object[] objArr) {
        return new PUGL0nwi(fgkUs1, str, objArr);
    }

    public static void eTQUrp(Class cls, MkXy0K3 mkXy0K3) {
        mkXy0K3.mK94T();
        zzb.put(cls, mkXy0K3);
    }

    public static MkXy0K3 fk0tr(MkXy0K3 mkXy0K3, byte[] bArr, int i10, int i11, IvVqPzQ ivVqPzQ) throws MHwrO {
        if (i11 == 0) {
            return mkXy0K3;
        }
        MkXy0K3 mkXy0K3UTIfLNK0 = mkXy0K3.uTIfLNK0();
        try {
            SUkpKn2 sUkpKn2AXYSYCVY = JyjRhy.eszJ2B0a().aXYSYCVY(mkXy0K3UTIfLNK0.getClass());
            sUkpKn2AXYSYCVY.oZ7qYn(mkXy0K3UTIfLNK0, bArr, 0, i11, new B7egvu(ivVqPzQ));
            sUkpKn2AXYSYCVY.zDWsfFRp(mkXy0K3UTIfLNK0);
            return mkXy0K3UTIfLNK0;
        } catch (MHwrO e10) {
            throw e10;
        } catch (XyHtCm e11) {
            throw e11.zza();
        } catch (IOException e12) {
            if (e12.getCause() instanceof MHwrO) {
                throw ((MHwrO) e12.getCause());
            }
            throw new MHwrO(e12);
        } catch (IndexOutOfBoundsException unused) {
            throw new MHwrO("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public static QeEV5ji n84TFkA9() {
        return Pjwub.eLbhX59K();
    }

    public static OTtpwH oyaOvpOs() {
        return B7jyquGm.zDWsfFRp();
    }

    public static MkXy0K3 qLLw0g(Class cls) {
        Map map = zzb;
        MkXy0K3 mkXy0K3 = (MkXy0K3) map.get(cls);
        if (mkXy0K3 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                mkXy0K3 = (MkXy0K3) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (mkXy0K3 != null) {
            return mkXy0K3;
        }
        MkXy0K3 mkXy0K4 = (MkXy0K3) ((MkXy0K3) NkLCk.zPJpxWz(cls)).z3luKc(6, null, null);
        if (mkXy0K4 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, mkXy0K4);
        return mkXy0K4;
    }

    public static UhFXwfhx rtsRj(UhFXwfhx uhFXwfhx) {
        int size = uhFXwfhx.size();
        return uhFXwfhx.rtsRj(size == 0 ? 10 : size + size);
    }

    public static Object sMxPLer(Method method, Object obj, Object... objArr) {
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

    public static MkXy0K3 uYRSwDm(MkXy0K3 mkXy0K3, byte[] bArr, IvVqPzQ ivVqPzQ) throws MHwrO {
        MkXy0K3 mkXy0K3Fk0tr = fk0tr(mkXy0K3, bArr, 0, bArr.length, ivVqPzQ);
        if (mkXy0K3Fk0tr == null || wtGiK9b(mkXy0K3Fk0tr, true)) {
            return mkXy0K3Fk0tr;
        }
        throw new XyHtCm(mkXy0K3Fk0tr).zza();
    }

    public static final boolean wtGiK9b(MkXy0K3 mkXy0K3, boolean z10) {
        byte bByteValue = ((Byte) mkXy0K3.z3luKc(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zRjljd6i = JyjRhy.eszJ2B0a().aXYSYCVY(mkXy0K3.getClass()).rjljd6i(mkXy0K3);
        if (z10) {
            mkXy0K3.z3luKc(2, true != zRjljd6i ? null : mkXy0K3, null);
        }
        return zRjljd6i;
    }

    public static UhFXwfhx yxejkub() {
        return GJpNs6.zDWsfFRp();
    }

    public static CadWAic zPJpxWz(FgkUs1 fgkUs1, Object obj, FgkUs1 fgkUs2, Wl27nX2 wl27nX2, int i10, IY86dI iY86dI, Class cls) {
        return new CadWAic(fgkUs1, obj, fgkUs2, new F2eIDhA8(null, i10, iY86dI, false, false), cls);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.FgkUs1
    public final void aXYSYCVY(MCUSO mcuso) {
        JyjRhy.eszJ2B0a().aXYSYCVY(getClass()).ivfTYNl(this, HUwff.myMyVU(mcuso));
    }

    public final void eImdmIyv() {
        JyjRhy.eszJ2B0a().aXYSYCVY(getClass()).zDWsfFRp(this);
        mK94T();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.FgkUs1
    public final /* synthetic */ XVd5q eLbhX59K() {
        return (C7hy1o) z3luKc(5, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return JyjRhy.eszJ2B0a().aXYSYCVY(getClass()).dUI84(this, (MkXy0K3) obj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.FgkUs1
    public final int eszJ2B0a() {
        if (jdF33N()) {
            int iGA0EO = gA0EO(null);
            if (iGA0EO >= 0) {
                return iGA0EO;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iGA0EO);
        }
        int i10 = this.zzd & IntCompanionObject.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iGA0EO2 = gA0EO(null);
        if (iGA0EO2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iGA0EO2;
            return iGA0EO2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iGA0EO2);
    }

    public final int gA0EO(SUkpKn2 sUkpKn2) {
        return JyjRhy.eszJ2B0a().aXYSYCVY(getClass()).aXYSYCVY(this);
    }

    public final int hashCode() {
        if (jdF33N()) {
            return osx7Pl0E();
        }
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int iOsx7Pl0E = osx7Pl0E();
        this.zza = iOsx7Pl0E;
        return iOsx7Pl0E;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.FgkUs1
    public final /* synthetic */ XVd5q jAM6dcNA() {
        C7hy1o c7hy1o = (C7hy1o) z3luKc(5, null, null);
        c7hy1o.osx7Pl0E(this);
        return c7hy1o;
    }

    public final boolean jdF33N() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final void mK94T() {
        this.zzd &= IntCompanionObject.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX
    public final /* synthetic */ FgkUs1 mTWLV() {
        return (MkXy0K3) z3luKc(6, null, null);
    }

    public final void nyeBEo(int i10) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | IntCompanionObject.MAX_VALUE;
    }

    public final C7hy1o oZ7qYn() {
        return (C7hy1o) z3luKc(5, null, null);
    }

    public final int osx7Pl0E() {
        return JyjRhy.eszJ2B0a().aXYSYCVY(getClass()).eszJ2B0a(this);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX
    public final boolean rJCQt16() {
        return wtGiK9b(this, true);
    }

    public final C7hy1o rjljd6i() {
        C7hy1o c7hy1o = (C7hy1o) z3luKc(5, null, null);
        c7hy1o.osx7Pl0E(this);
        return c7hy1o;
    }

    public final String toString() {
        return IWF8xU2q.eszJ2B0a(this, super.toString());
    }

    public final MkXy0K3 uTIfLNK0() {
        return (MkXy0K3) z3luKc(4, null, null);
    }

    public abstract Object z3luKc(int i10, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.VX4rr
    public final int zDWsfFRp(SUkpKn2 sUkpKn2) {
        if (jdF33N()) {
            int iAXYSYCVY = sUkpKn2.aXYSYCVY(this);
            if (iAXYSYCVY >= 0) {
                return iAXYSYCVY;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iAXYSYCVY);
        }
        int i10 = this.zzd & IntCompanionObject.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iAXYSYCVY2 = sUkpKn2.aXYSYCVY(this);
        if (iAXYSYCVY2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iAXYSYCVY2;
            return iAXYSYCVY2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iAXYSYCVY2);
    }
}
