package com.google.common.collect;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ZwLPSrZ extends XHtY1tQ {
    public transient int qLLw0g;
    public transient long[] rjljd6i;
    public transient int zPJpxWz;

    public ZwLPSrZ(int i10) {
        this(i10, 1.0f);
    }

    public final void ceTXybVl(int i10, int i11) {
        long[] jArr = this.rjljd6i;
        jArr[i10] = (jArr[i10] & (-4294967296L)) | (((long) i11) & 4294967295L);
    }

    @Override // com.google.common.collect.XHtY1tQ
    public void eImdmIyv(int i10) {
        super.eImdmIyv(i10);
        long[] jArr = this.rjljd6i;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i10);
        this.rjljd6i = jArrCopyOf;
        Arrays.fill(jArrCopyOf, length, i10, -1L);
    }

    public final void egsKh(int i10, int i11) {
        if (i10 == -2) {
            this.zPJpxWz = i11;
        } else {
            ceTXybVl(i10, i11);
        }
        if (i11 == -2) {
            this.qLLw0g = i10;
        } else {
            z3luKc(i11, i10);
        }
    }

    @Override // com.google.common.collect.XHtY1tQ
    public void eszJ2B0a() {
        super.eszJ2B0a();
        this.zPJpxWz = -2;
        this.qLLw0g = -2;
    }

    public final int fk0tr(int i10) {
        return (int) this.rjljd6i[i10];
    }

    public final int gA0EO(int i10) {
        return (int) (this.rjljd6i[i10] >>> 32);
    }

    @Override // com.google.common.collect.XHtY1tQ
    public int ivfTYNl() {
        int i10 = this.zPJpxWz;
        if (i10 == -2) {
            return -1;
        }
        return i10;
    }

    @Override // com.google.common.collect.XHtY1tQ
    public void mTWLV(int i10) {
        int iWtGiK9b = wtGiK9b() - 1;
        egsKh(gA0EO(i10), fk0tr(i10));
        if (i10 < iWtGiK9b) {
            egsKh(gA0EO(iWtGiK9b), i10);
            egsKh(i10, fk0tr(iWtGiK9b));
        }
        super.mTWLV(i10);
    }

    @Override // com.google.common.collect.XHtY1tQ
    public int oyaOvpOs(int i10, int i11) {
        return i10 == wtGiK9b() ? i11 : i10;
    }

    @Override // com.google.common.collect.XHtY1tQ
    public int rtsRj(int i10) {
        int iFk0tr = fk0tr(i10);
        if (iFk0tr == -2) {
            return -1;
        }
        return iFk0tr;
    }

    @Override // com.google.common.collect.XHtY1tQ
    public void uYRSwDm(int i10, float f10) {
        super.uYRSwDm(i10, f10);
        this.zPJpxWz = -2;
        this.qLLw0g = -2;
        long[] jArr = new long[i10];
        this.rjljd6i = jArr;
        Arrays.fill(jArr, -1L);
    }

    @Override // com.google.common.collect.XHtY1tQ
    public void yxejkub(int i10, Object obj, int i11, int i12) {
        super.yxejkub(i10, obj, i11, i12);
        egsKh(this.qLLw0g, i10);
        egsKh(i10, -2);
    }

    public final void z3luKc(int i10, int i11) {
        long[] jArr = this.rjljd6i;
        jArr[i10] = (jArr[i10] & 4294967295L) | (((long) i11) << 32);
    }

    public ZwLPSrZ(int i10, float f10) {
        super(i10, f10);
    }
}
