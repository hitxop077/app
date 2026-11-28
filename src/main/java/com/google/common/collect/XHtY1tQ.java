package com.google.common.collect;

import java.util.Arrays;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class XHtY1tQ {
    public transient int[] aXYSYCVY;
    public transient float dUI84;
    public transient int eLbhX59K;
    public transient Object[] eszJ2B0a;
    public transient int[] ivfTYNl;
    public transient int oZ7qYn;
    public transient long[] osx7Pl0E;
    public transient int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends JyjRhy.MY3jR {
        public final Object njNibPNp;
        public int vo5p9AUA;

        public MY3jR(int i10) {
            this.njNibPNp = XHtY1tQ.this.eszJ2B0a[i10];
            this.vo5p9AUA = i10;
        }

        public void eszJ2B0a() {
            int i10 = this.vo5p9AUA;
            if (i10 == -1 || i10 >= XHtY1tQ.this.wtGiK9b() || !com.google.common.base.VVpVRy.eszJ2B0a(this.njNibPNp, XHtY1tQ.this.eszJ2B0a[this.vo5p9AUA])) {
                this.vo5p9AUA = XHtY1tQ.this.uTIfLNK0(this.njNibPNp);
            }
        }

        @Override // com.google.common.collect.QwG7ExJ.MY3jR
        public int getCount() {
            eszJ2B0a();
            int i10 = this.vo5p9AUA;
            if (i10 == -1) {
                return 0;
            }
            return XHtY1tQ.this.aXYSYCVY[i10];
        }

        @Override // com.google.common.collect.QwG7ExJ.MY3jR
        public Object getElement() {
            return this.njNibPNp;
        }
    }

    public XHtY1tQ() {
        uYRSwDm(3, 1.0f);
    }

    public static XHtY1tQ aXYSYCVY() {
        return new XHtY1tQ();
    }

    public static XHtY1tQ eLbhX59K(int i10) {
        return new XHtY1tQ(i10);
    }

    public static int[] jAM6dcNA(int i10) {
        int[] iArr = new int[i10];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    public static long jdF33N(long j10, int i10) {
        return (j10 & (-4294967296L)) | (4294967295L & ((long) i10));
    }

    public static int oZ7qYn(long j10) {
        return (int) (j10 >>> 32);
    }

    public static long[] rJCQt16(int i10) {
        long[] jArr = new long[i10];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    public static int zPJpxWz(long j10) {
        return (int) j10;
    }

    public int bsO5Vo(Object obj) {
        return sMxPLer(obj, B7jyquGm.eLbhX59K(obj));
    }

    public int c1pvtY(int i10) {
        return sMxPLer(this.eszJ2B0a[i10], oZ7qYn(this.osx7Pl0E[i10]));
    }

    public QwG7ExJ.MY3jR dUI84(int i10) {
        com.google.common.base.O5Z56VT6.q1ORKN(i10, this.eLbhX59K);
        return new MY3jR(i10);
    }

    public void eImdmIyv(int i10) {
        this.eszJ2B0a = Arrays.copyOf(this.eszJ2B0a, i10);
        this.aXYSYCVY = Arrays.copyOf(this.aXYSYCVY, i10);
        long[] jArr = this.osx7Pl0E;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i10);
        if (i10 > length) {
            Arrays.fill(jArrCopyOf, length, i10, -1L);
        }
        this.osx7Pl0E = jArrCopyOf;
    }

    public final void eTQUrp(int i10) {
        if (this.ivfTYNl.length >= 1073741824) {
            this.oZ7qYn = IntCompanionObject.MAX_VALUE;
            return;
        }
        int i11 = ((int) (i10 * this.dUI84)) + 1;
        int[] iArrJAM6dcNA = jAM6dcNA(i10);
        long[] jArr = this.osx7Pl0E;
        int length = iArrJAM6dcNA.length - 1;
        for (int i12 = 0; i12 < this.eLbhX59K; i12++) {
            int iOZ7qYn = oZ7qYn(jArr[i12]);
            int i13 = iOZ7qYn & length;
            int i14 = iArrJAM6dcNA[i13];
            iArrJAM6dcNA[i13] = i12;
            jArr[i12] = (((long) iOZ7qYn) << 32) | (((long) i14) & 4294967295L);
        }
        this.oZ7qYn = i11;
        this.ivfTYNl = iArrJAM6dcNA;
    }

    public void eszJ2B0a() {
        this.zDWsfFRp++;
        Arrays.fill(this.eszJ2B0a, 0, this.eLbhX59K, (Object) null);
        Arrays.fill(this.aXYSYCVY, 0, this.eLbhX59K, 0);
        Arrays.fill(this.ivfTYNl, -1);
        Arrays.fill(this.osx7Pl0E, -1L);
        this.eLbhX59K = 0;
    }

    public int ivfTYNl() {
        return this.eLbhX59K == 0 ? -1 : 0;
    }

    public final void mK94T(int i10) {
        int length = this.osx7Pl0E.length;
        if (i10 > length) {
            int iMax = Math.max(1, length >>> 1) + length;
            if (iMax < 0) {
                iMax = IntCompanionObject.MAX_VALUE;
            }
            if (iMax != length) {
                eImdmIyv(iMax);
            }
        }
    }

    public void mTWLV(int i10) {
        int iWtGiK9b = wtGiK9b() - 1;
        if (i10 >= iWtGiK9b) {
            this.eszJ2B0a[i10] = null;
            this.aXYSYCVY[i10] = 0;
            this.osx7Pl0E[i10] = -1;
            return;
        }
        Object[] objArr = this.eszJ2B0a;
        objArr[i10] = objArr[iWtGiK9b];
        int[] iArr = this.aXYSYCVY;
        iArr[i10] = iArr[iWtGiK9b];
        objArr[iWtGiK9b] = null;
        iArr[iWtGiK9b] = 0;
        long[] jArr = this.osx7Pl0E;
        long j10 = jArr[iWtGiK9b];
        jArr[i10] = j10;
        jArr[iWtGiK9b] = -1;
        int iOZ7qYn = oZ7qYn(j10) & q1ORKN();
        int[] iArr2 = this.ivfTYNl;
        int i11 = iArr2[iOZ7qYn];
        if (i11 == iWtGiK9b) {
            iArr2[iOZ7qYn] = i10;
            return;
        }
        while (true) {
            long j11 = this.osx7Pl0E[i11];
            int iZPJpxWz = zPJpxWz(j11);
            if (iZPJpxWz == iWtGiK9b) {
                this.osx7Pl0E[i11] = jdF33N(j11, i10);
                return;
            }
            i11 = iZPJpxWz;
        }
    }

    public int n84TFkA9(Object obj, int i10) {
        Wg91SLQ.zDWsfFRp(i10, "count");
        long[] jArr = this.osx7Pl0E;
        Object[] objArr = this.eszJ2B0a;
        int[] iArr = this.aXYSYCVY;
        int iELbhX59K = B7jyquGm.eLbhX59K(obj);
        int iQ1ORKN = q1ORKN() & iELbhX59K;
        int i11 = this.eLbhX59K;
        int[] iArr2 = this.ivfTYNl;
        int i12 = iArr2[iQ1ORKN];
        if (i12 == -1) {
            iArr2[iQ1ORKN] = i11;
        } else {
            while (true) {
                long j10 = jArr[i12];
                if (oZ7qYn(j10) == iELbhX59K && com.google.common.base.VVpVRy.eszJ2B0a(obj, objArr[i12])) {
                    int i13 = iArr[i12];
                    iArr[i12] = i10;
                    return i13;
                }
                int iZPJpxWz = zPJpxWz(j10);
                if (iZPJpxWz == -1) {
                    jArr[i12] = jdF33N(j10, i11);
                    break;
                }
                i12 = iZPJpxWz;
            }
        }
        if (i11 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i14 = i11 + 1;
        mK94T(i14);
        yxejkub(i11, obj, i10, iELbhX59K);
        this.eLbhX59K = i14;
        if (i11 >= this.oZ7qYn) {
            eTQUrp(this.ivfTYNl.length * 2);
        }
        this.zDWsfFRp++;
        return 0;
    }

    public void nyeBEo(int i10, int i11) {
        com.google.common.base.O5Z56VT6.q1ORKN(i10, this.eLbhX59K);
        this.aXYSYCVY[i10] = i11;
    }

    public int osx7Pl0E(Object obj) {
        int iUTIfLNK0 = uTIfLNK0(obj);
        if (iUTIfLNK0 == -1) {
            return 0;
        }
        return this.aXYSYCVY[iUTIfLNK0];
    }

    public int oyaOvpOs(int i10, int i11) {
        return i10 - 1;
    }

    public final int q1ORKN() {
        return this.ivfTYNl.length - 1;
    }

    public int qLLw0g(int i10) {
        com.google.common.base.O5Z56VT6.q1ORKN(i10, this.eLbhX59K);
        return this.aXYSYCVY[i10];
    }

    public Object rjljd6i(int i10) {
        com.google.common.base.O5Z56VT6.q1ORKN(i10, this.eLbhX59K);
        return this.eszJ2B0a[i10];
    }

    public int rtsRj(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.eLbhX59K) {
            return i11;
        }
        return -1;
    }

    public final int sMxPLer(Object obj, int i10) {
        int iQ1ORKN = q1ORKN() & i10;
        int i11 = this.ivfTYNl[iQ1ORKN];
        if (i11 == -1) {
            return 0;
        }
        int i12 = -1;
        while (true) {
            if (oZ7qYn(this.osx7Pl0E[i11]) == i10 && com.google.common.base.VVpVRy.eszJ2B0a(obj, this.eszJ2B0a[i11])) {
                int i13 = this.aXYSYCVY[i11];
                if (i12 == -1) {
                    this.ivfTYNl[iQ1ORKN] = zPJpxWz(this.osx7Pl0E[i11]);
                } else {
                    long[] jArr = this.osx7Pl0E;
                    jArr[i12] = jdF33N(jArr[i12], zPJpxWz(jArr[i11]));
                }
                mTWLV(i11);
                this.eLbhX59K--;
                this.zDWsfFRp++;
                return i13;
            }
            int iZPJpxWz = zPJpxWz(this.osx7Pl0E[i11]);
            if (iZPJpxWz == -1) {
                return 0;
            }
            i12 = i11;
            i11 = iZPJpxWz;
        }
    }

    public int uTIfLNK0(Object obj) {
        int iELbhX59K = B7jyquGm.eLbhX59K(obj);
        int iZPJpxWz = this.ivfTYNl[q1ORKN() & iELbhX59K];
        while (iZPJpxWz != -1) {
            long j10 = this.osx7Pl0E[iZPJpxWz];
            if (oZ7qYn(j10) == iELbhX59K && com.google.common.base.VVpVRy.eszJ2B0a(obj, this.eszJ2B0a[iZPJpxWz])) {
                return iZPJpxWz;
            }
            iZPJpxWz = zPJpxWz(j10);
        }
        return -1;
    }

    public void uYRSwDm(int i10, float f10) {
        com.google.common.base.O5Z56VT6.ivfTYNl(i10 >= 0, "Initial capacity must be non-negative");
        com.google.common.base.O5Z56VT6.ivfTYNl(f10 > 0.0f, "Illegal load factor");
        int iEszJ2B0a = B7jyquGm.eszJ2B0a(i10, f10);
        this.ivfTYNl = jAM6dcNA(iEszJ2B0a);
        this.dUI84 = f10;
        this.eszJ2B0a = new Object[i10];
        this.aXYSYCVY = new int[i10];
        this.osx7Pl0E = rJCQt16(i10);
        this.oZ7qYn = Math.max(1, (int) (iEszJ2B0a * f10));
    }

    public int wtGiK9b() {
        return this.eLbhX59K;
    }

    public void yxejkub(int i10, Object obj, int i11, int i12) {
        this.osx7Pl0E[i10] = (((long) i12) << 32) | 4294967295L;
        this.eszJ2B0a[i10] = obj;
        this.aXYSYCVY[i10] = i11;
    }

    public void zDWsfFRp(int i10) {
        if (i10 > this.osx7Pl0E.length) {
            eImdmIyv(i10);
        }
        if (i10 >= this.oZ7qYn) {
            eTQUrp(Math.max(2, Integer.highestOneBit(i10 - 1) << 1));
        }
    }

    public XHtY1tQ(XHtY1tQ xHtY1tQ) {
        uYRSwDm(xHtY1tQ.wtGiK9b(), 1.0f);
        int iIvfTYNl = xHtY1tQ.ivfTYNl();
        while (iIvfTYNl != -1) {
            n84TFkA9(xHtY1tQ.rjljd6i(iIvfTYNl), xHtY1tQ.qLLw0g(iIvfTYNl));
            iIvfTYNl = xHtY1tQ.rtsRj(iIvfTYNl);
        }
    }

    public XHtY1tQ(int i10) {
        this(i10, 1.0f);
    }

    public XHtY1tQ(int i10, float f10) {
        uYRSwDm(i10, f10);
    }
}
