package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class XxnYoM8 extends PYjlD {
    private static Map<Class<?>, XxnYoM8> zzc = new ConcurrentHashMap();
    private int zzd = -1;
    protected AuAu3wwL zzb = AuAu3wwL.qLLw0g();

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst extends ER8B1J {
        public final XxnYoM8 njNibPNp;
        public XxnYoM8 vo5p9AUA;

        public AAnYcst(XxnYoM8 xxnYoM8) {
            this.njNibPNp = xxnYoM8;
            if (xxnYoM8.wtGiK9b()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.vo5p9AUA = xxnYoM8.sMxPLer();
        }

        public static void rjljd6i(Object obj, Object obj2) {
            ZEKVV.eszJ2B0a().eLbhX59K(obj).eLbhX59K(obj, obj2);
        }

        @Override // com.google.android.gms.internal.measurement.ER8B1J
        public /* synthetic */ Object clone() {
            AAnYcst aAnYcst = (AAnYcst) this.njNibPNp.yxejkub(RFQ3AA8.ivfTYNl, null, null);
            aAnYcst.vo5p9AUA = (XxnYoM8) egsKh();
            return aAnYcst;
        }

        @Override // com.google.android.gms.internal.measurement.ER8B1J
        public final /* synthetic */ ER8B1J ivfTYNl(byte[] bArr, int i10, int i11) {
            return jAM6dcNA(bArr, 0, i11, ZNtCTIY.eLbhX59K);
        }

        public final AAnYcst jAM6dcNA(byte[] bArr, int i10, int i11, ZNtCTIY zNtCTIY) throws TcB7WRNu {
            if (!this.vo5p9AUA.wtGiK9b()) {
                rJCQt16();
            }
            try {
                ZEKVV.eszJ2B0a().eLbhX59K(this.vo5p9AUA).osx7Pl0E(this.vo5p9AUA, bArr, 0, i11, new PURLX(zNtCTIY));
                return this;
            } catch (TcB7WRNu e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e11);
            } catch (IndexOutOfBoundsException unused) {
                throw TcB7WRNu.zzi();
            }
        }

        public final void mTWLV() {
            if (this.vo5p9AUA.wtGiK9b()) {
                return;
            }
            rJCQt16();
        }

        public final AAnYcst oZ7qYn(XxnYoM8 xxnYoM8) {
            if (this.njNibPNp.equals(xxnYoM8)) {
                return this;
            }
            if (!this.vo5p9AUA.wtGiK9b()) {
                rJCQt16();
            }
            rjljd6i(this.vo5p9AUA, xxnYoM8);
            return this;
        }

        @Override // com.google.android.gms.internal.measurement.ER8B1J
        public final /* synthetic */ ER8B1J osx7Pl0E(byte[] bArr, int i10, int i11, ZNtCTIY zNtCTIY) {
            return jAM6dcNA(bArr, 0, i11, zNtCTIY);
        }

        public void rJCQt16() {
            XxnYoM8 xxnYoM8SMxPLer = this.njNibPNp.sMxPLer();
            rjljd6i(xxnYoM8SMxPLer, this.vo5p9AUA);
            this.vo5p9AUA = xxnYoM8SMxPLer;
        }

        @Override // com.google.android.gms.internal.measurement.LNzHhbfh
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public XxnYoM8 egsKh() {
            if (!this.vo5p9AUA.wtGiK9b()) {
                return this.vo5p9AUA;
            }
            this.vo5p9AUA.eTQUrp();
            return this.vo5p9AUA;
        }

        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public final XxnYoM8 uYRSwDm() {
            XxnYoM8 xxnYoM8 = (XxnYoM8) egsKh();
            if (XxnYoM8.rtsRj(xxnYoM8, true)) {
                return xxnYoM8;
            }
            throw new MPwmFsf(xxnYoM8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends N5qkh45 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends MYv3LMK {
        public MY3jR(XxnYoM8 xxnYoM8) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final enum RFQ3AA8 {
        public static final int aXYSYCVY = 2;
        public static final int dUI84 = 7;
        public static final int eLbhX59K = 3;
        public static final int eszJ2B0a = 1;
        public static final int ivfTYNl = 5;
        public static final /* synthetic */ int[] oZ7qYn = {1, 2, 3, 4, 5, 6, 7};
        public static final int osx7Pl0E = 6;
        public static final int zDWsfFRp = 4;

        public static int[] eszJ2B0a() {
            return (int[]) oZ7qYn.clone();
        }
    }

    public static VAi7Yi c1pvtY() {
        return RImouE.zDWsfFRp();
    }

    public static ITxD9 eImdmIyv() {
        return RnbdIhH.zDWsfFRp();
    }

    public static void jAM6dcNA(Class cls, XxnYoM8 xxnYoM8) {
        xxnYoM8.nyeBEo();
        zzc.put(cls, xxnYoM8);
    }

    public static ND6vh mK94T() {
        return S42ndFj.ivfTYNl();
    }

    public static Object mTWLV(Si68Zh si68Zh, String str, Object[] objArr) {
        return new Q578wLb(si68Zh, str, objArr);
    }

    public static XxnYoM8 q1ORKN(Class cls) {
        XxnYoM8 xxnYoM8 = zzc.get(cls);
        if (xxnYoM8 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                xxnYoM8 = zzc.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (xxnYoM8 != null) {
            return xxnYoM8;
        }
        XxnYoM8 xxnYoM9 = (XxnYoM8) ((XxnYoM8) A7mylo.aXYSYCVY(cls)).yxejkub(RFQ3AA8.osx7Pl0E, null, null);
        if (xxnYoM9 == null) {
            throw new IllegalStateException();
        }
        zzc.put(cls, xxnYoM9);
        return xxnYoM9;
    }

    public static Object rJCQt16(Method method, Object obj, Object... objArr) {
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

    public static final boolean rtsRj(XxnYoM8 xxnYoM8, boolean z10) {
        byte bByteValue = ((Byte) xxnYoM8.yxejkub(RFQ3AA8.eszJ2B0a, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZze = ZEKVV.eszJ2B0a().eLbhX59K(xxnYoM8).zze(xxnYoM8);
        if (z10) {
            xxnYoM8.yxejkub(RFQ3AA8.aXYSYCVY, zZze ? xxnYoM8 : null, null);
        }
        return zZze;
    }

    public static ITxD9 uTIfLNK0(ITxD9 iTxD9) {
        int size = iTxD9.size();
        return iTxD9.osx7Pl0E(size == 0 ? 10 : size << 1);
    }

    public static ND6vh uYRSwDm(ND6vh nD6vh) {
        int size = nD6vh.size();
        return nD6vh.osx7Pl0E(size == 0 ? 10 : size << 1);
    }

    private final int zPJpxWz() {
        return ZEKVV.eszJ2B0a().eLbhX59K(this).eszJ2B0a(this);
    }

    @Override // com.google.android.gms.internal.measurement.Si68Zh
    public final int aXYSYCVY() {
        return ivfTYNl(null);
    }

    public final AAnYcst bsO5Vo() {
        return ((AAnYcst) yxejkub(RFQ3AA8.ivfTYNl, null, null)).oZ7qYn(this);
    }

    @Override // com.google.android.gms.internal.measurement.PYjlD
    public final int dUI84() {
        return this.zzd & IntCompanionObject.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.measurement.Si68Zh
    public final /* synthetic */ LNzHhbfh eLbhX59K() {
        return (AAnYcst) yxejkub(RFQ3AA8.ivfTYNl, null, null);
    }

    public final void eTQUrp() {
        ZEKVV.eszJ2B0a().eLbhX59K(this).ivfTYNl(this);
        nyeBEo();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return ZEKVV.eszJ2B0a().eLbhX59K(this).dUI84(this, (XxnYoM8) obj);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.Si68Zh
    public final void eszJ2B0a(EknO3 eknO3) {
        ZEKVV.eszJ2B0a().eLbhX59K(this).zDWsfFRp(this, LQxb1W8.aNB31q(eknO3));
    }

    public int hashCode() {
        if (wtGiK9b()) {
            return zPJpxWz();
        }
        if (this.zza == 0) {
            this.zza = zPJpxWz();
        }
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.PYjlD
    public final int ivfTYNl(GJMKnq gJMKnq) {
        if (!wtGiK9b()) {
            if (dUI84() != Integer.MAX_VALUE) {
                return dUI84();
            }
            int iOyaOvpOs = oyaOvpOs(gJMKnq);
            oZ7qYn(iOyaOvpOs);
            return iOyaOvpOs;
        }
        int iOyaOvpOs2 = oyaOvpOs(gJMKnq);
        if (iOyaOvpOs2 >= 0) {
            return iOyaOvpOs2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iOyaOvpOs2);
    }

    public final AAnYcst n84TFkA9() {
        return (AAnYcst) yxejkub(RFQ3AA8.ivfTYNl, null, null);
    }

    public final void nyeBEo() {
        this.zzd &= IntCompanionObject.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.measurement.PYjlD
    public final void oZ7qYn(int i10) {
        if (i10 >= 0) {
            this.zzd = (i10 & IntCompanionObject.MAX_VALUE) | (this.zzd & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i10);
        }
    }

    public final int oyaOvpOs(GJMKnq gJMKnq) {
        return gJMKnq == null ? ZEKVV.eszJ2B0a().eLbhX59K(this).aXYSYCVY(this) : gJMKnq.aXYSYCVY(this);
    }

    public final AAnYcst qLLw0g(XxnYoM8 xxnYoM8) {
        return n84TFkA9().oZ7qYn(xxnYoM8);
    }

    public final XxnYoM8 sMxPLer() {
        return (XxnYoM8) yxejkub(RFQ3AA8.zDWsfFRp, null, null);
    }

    public String toString() {
        return IeaDhWyT.eszJ2B0a(this, super.toString());
    }

    public final boolean wtGiK9b() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public abstract Object yxejkub(int i10, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.measurement.DTIDQgE
    public final /* synthetic */ Si68Zh zDWsfFRp() {
        return (XxnYoM8) yxejkub(RFQ3AA8.osx7Pl0E, null, null);
    }
}
