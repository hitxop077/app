package t3jmd7k;

import java.util.Arrays;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UjGBKKw {
    public Object[] aXYSYCVY;
    public int eLbhX59K;
    public long[] eszJ2B0a;
    public int zDWsfFRp;

    public UjGBKKw() {
        this(10);
    }

    public static Object[] osx7Pl0E(int i10) {
        return new Object[i10];
    }

    public final void aXYSYCVY(long j10, Object obj) {
        int i10 = this.eLbhX59K;
        int i11 = this.zDWsfFRp;
        Object[] objArr = this.aXYSYCVY;
        int length = (i10 + i11) % objArr.length;
        this.eszJ2B0a[length] = j10;
        objArr[length] = obj;
        this.zDWsfFRp = i11 + 1;
    }

    public synchronized Object dUI84(long j10) {
        return oZ7qYn(j10, false);
    }

    public synchronized void eLbhX59K() {
        this.eLbhX59K = 0;
        this.zDWsfFRp = 0;
        Arrays.fill(this.aXYSYCVY, (Object) null);
    }

    public synchronized void eszJ2B0a(long j10, Object obj) {
        zDWsfFRp(j10);
        ivfTYNl();
        aXYSYCVY(j10, obj);
    }

    public final void ivfTYNl() {
        int length = this.aXYSYCVY.length;
        if (this.zDWsfFRp < length) {
            return;
        }
        int i10 = length * 2;
        long[] jArr = new long[i10];
        Object[] objArrOsx7Pl0E = osx7Pl0E(i10);
        int i11 = this.eLbhX59K;
        int i12 = length - i11;
        System.arraycopy(this.eszJ2B0a, i11, jArr, 0, i12);
        System.arraycopy(this.aXYSYCVY, this.eLbhX59K, objArrOsx7Pl0E, 0, i12);
        int i13 = this.eLbhX59K;
        if (i13 > 0) {
            System.arraycopy(this.eszJ2B0a, 0, jArr, i12, i13);
            System.arraycopy(this.aXYSYCVY, 0, objArrOsx7Pl0E, i12, this.eLbhX59K);
        }
        this.eszJ2B0a = jArr;
        this.aXYSYCVY = objArrOsx7Pl0E;
        this.eLbhX59K = 0;
    }

    public final Object oZ7qYn(long j10, boolean z10) {
        Object objQLLw0g = null;
        long j11 = LongCompanionObject.MAX_VALUE;
        while (this.zDWsfFRp > 0) {
            long j12 = j10 - this.eszJ2B0a[this.eLbhX59K];
            if (j12 < 0 && (z10 || (-j12) >= j11)) {
                break;
            }
            objQLLw0g = qLLw0g();
            j11 = j12;
        }
        return objQLLw0g;
    }

    public synchronized int q1ORKN() {
        return this.zDWsfFRp;
    }

    public final Object qLLw0g() {
        MY3jR.osx7Pl0E(this.zDWsfFRp > 0);
        Object[] objArr = this.aXYSYCVY;
        int i10 = this.eLbhX59K;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.eLbhX59K = (i10 + 1) % objArr.length;
        this.zDWsfFRp--;
        return obj;
    }

    public synchronized Object rjljd6i() {
        return this.zDWsfFRp == 0 ? null : qLLw0g();
    }

    public final void zDWsfFRp(long j10) {
        int i10 = this.zDWsfFRp;
        if (i10 > 0) {
            if (j10 <= this.eszJ2B0a[((this.eLbhX59K + i10) - 1) % this.aXYSYCVY.length]) {
                eLbhX59K();
            }
        }
    }

    public synchronized Object zPJpxWz(long j10) {
        return oZ7qYn(j10, true);
    }

    public UjGBKKw(int i10) {
        this.eszJ2B0a = new long[i10];
        this.aXYSYCVY = osx7Pl0E(i10);
    }
}
