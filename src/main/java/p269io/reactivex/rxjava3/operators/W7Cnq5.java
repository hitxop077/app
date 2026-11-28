package p269io.reactivex.rxjava3.operators;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p269io.reactivex.rxjava3.internal.util.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class W7Cnq5 implements LNd998w {
    public static final int dNE3s = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    public static final Object i2VlO = new Object();
    public final int fdmP9GD;
    public long gmzPK;
    public final AtomicLong njNibPNp = new AtomicLong();
    public final AtomicLong pz7TsV = new AtomicLong();
    public int vo5p9AUA;
    public AtomicReferenceArray vskcqLTQ;
    public AtomicReferenceArray xINpNt2d;
    public final int zYD7SXW6;

    public W7Cnq5(int i10) {
        int iEszJ2B0a = HicDZW.eszJ2B0a(Math.max(8, i10));
        int i11 = iEszJ2B0a - 1;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(iEszJ2B0a + 1);
        this.xINpNt2d = atomicReferenceArray;
        this.zYD7SXW6 = i11;
        eszJ2B0a(iEszJ2B0a);
        this.vskcqLTQ = atomicReferenceArray;
        this.fdmP9GD = i11;
        this.gmzPK = iEszJ2B0a - 2;
        yxejkub(0L);
    }

    public static Object dUI84(AtomicReferenceArray atomicReferenceArray, int i10) {
        return atomicReferenceArray.get(i10);
    }

    public static int eLbhX59K(long j10, int i10) {
        return aXYSYCVY(((int) j10) & i10);
    }

    private void q1ORKN(long j10) {
        this.pz7TsV.lazySet(j10);
    }

    public static void uTIfLNK0(AtomicReferenceArray atomicReferenceArray, int i10, Object obj) {
        atomicReferenceArray.lazySet(i10, obj);
    }

    private void yxejkub(long j10) {
        this.njNibPNp.lazySet(j10);
    }

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    public final void eszJ2B0a(int i10) {
        this.vo5p9AUA = Math.min(i10 / 4, dNE3s);
    }

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public boolean isEmpty() {
        return rjljd6i() == osx7Pl0E();
    }

    public final long ivfTYNl() {
        return this.njNibPNp.get();
    }

    public final boolean mTWLV(AtomicReferenceArray atomicReferenceArray, Object obj, long j10, int i10) {
        uTIfLNK0(atomicReferenceArray, i10, obj);
        yxejkub(j10 + 1);
        return true;
    }

    public final AtomicReferenceArray oZ7qYn(AtomicReferenceArray atomicReferenceArray, int i10) {
        int iAXYSYCVY = aXYSYCVY(i10);
        AtomicReferenceArray atomicReferenceArray2 = (AtomicReferenceArray) dUI84(atomicReferenceArray, iAXYSYCVY);
        uTIfLNK0(atomicReferenceArray, iAXYSYCVY, null);
        return atomicReferenceArray2;
    }

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray atomicReferenceArray = this.xINpNt2d;
        long jIvfTYNl = ivfTYNl();
        int i10 = this.zYD7SXW6;
        int iELbhX59K = eLbhX59K(jIvfTYNl, i10);
        if (jIvfTYNl < this.gmzPK) {
            return mTWLV(atomicReferenceArray, obj, jIvfTYNl, iELbhX59K);
        }
        long j10 = ((long) this.vo5p9AUA) + jIvfTYNl;
        if (dUI84(atomicReferenceArray, eLbhX59K(j10, i10)) == null) {
            this.gmzPK = j10 - 1;
            return mTWLV(atomicReferenceArray, obj, jIvfTYNl, iELbhX59K);
        }
        if (dUI84(atomicReferenceArray, eLbhX59K(jIvfTYNl + 1, i10)) == null) {
            return mTWLV(atomicReferenceArray, obj, jIvfTYNl, iELbhX59K);
        }
        qLLw0g(atomicReferenceArray, jIvfTYNl, iELbhX59K, obj, i10);
        return true;
    }

    public final long osx7Pl0E() {
        return this.pz7TsV.get();
    }

    @Override // p269io.reactivex.rxjava3.operators.LNd998w, p269io.reactivex.rxjava3.operators.N1vNRFSd
    public Object poll() {
        AtomicReferenceArray atomicReferenceArray = this.vskcqLTQ;
        long jZDWsfFRp = zDWsfFRp();
        int i10 = this.fdmP9GD;
        int iELbhX59K = eLbhX59K(jZDWsfFRp, i10);
        Object objDUI84 = dUI84(atomicReferenceArray, iELbhX59K);
        boolean z10 = objDUI84 == i2VlO;
        if (objDUI84 == null || z10) {
            if (z10) {
                return zPJpxWz(oZ7qYn(atomicReferenceArray, i10 + 1), jZDWsfFRp, i10);
            }
            return null;
        }
        uTIfLNK0(atomicReferenceArray, iELbhX59K, null);
        q1ORKN(jZDWsfFRp + 1);
        return objDUI84;
    }

    public final void qLLw0g(AtomicReferenceArray atomicReferenceArray, long j10, int i10, Object obj, long j11) {
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
        this.xINpNt2d = atomicReferenceArray2;
        this.gmzPK = (j11 + j10) - 1;
        uTIfLNK0(atomicReferenceArray2, i10, obj);
        uYRSwDm(atomicReferenceArray, atomicReferenceArray2);
        uTIfLNK0(atomicReferenceArray, i10, i2VlO);
        yxejkub(j10 + 1);
    }

    public final long rjljd6i() {
        return this.njNibPNp.get();
    }

    public final void uYRSwDm(AtomicReferenceArray atomicReferenceArray, AtomicReferenceArray atomicReferenceArray2) {
        uTIfLNK0(atomicReferenceArray, aXYSYCVY(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    public final long zDWsfFRp() {
        return this.pz7TsV.get();
    }

    public final Object zPJpxWz(AtomicReferenceArray atomicReferenceArray, long j10, int i10) {
        this.vskcqLTQ = atomicReferenceArray;
        int iELbhX59K = eLbhX59K(j10, i10);
        Object objDUI84 = dUI84(atomicReferenceArray, iELbhX59K);
        if (objDUI84 != null) {
            uTIfLNK0(atomicReferenceArray, iELbhX59K, null);
            q1ORKN(j10 + 1);
        }
        return objDUI84;
    }

    public static int aXYSYCVY(int i10) {
        return i10;
    }
}
