package Ma;

import Ja.VVpVRy;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class RFQ3AA8 extends W7Cnq5 {
    public RFQ3AA8(int i10) {
        super(i10);
    }

    @Override // Ja.VVpVRy
    public Object aXYSYCVY() {
        Object[] objArr = this.vo5p9AUA;
        long jSMxPLer = sMxPLer();
        long jAXYSYCVY = Na.N1vNRFSd.aXYSYCVY(jSMxPLer, this.njNibPNp);
        Object objIvfTYNl = Na.N1vNRFSd.ivfTYNl(objArr, jAXYSYCVY);
        if (objIvfTYNl == null) {
            return null;
        }
        Na.N1vNRFSd.dUI84(objArr, jAXYSYCVY, null);
        c1pvtY(jSMxPLer + 1);
        return objIvfTYNl;
    }

    @Override // Ma.MY3jR, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, Ja.VVpVRy
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // Ma.MY3jR, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // Ma.MY3jR, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return super.iterator();
    }

    @Override // Ja.VVpVRy
    public boolean ivfTYNl(Object obj) {
        return offer(obj);
    }

    @Override // java.util.Queue
    public boolean offer(Object obj) {
        long jELbhX59K;
        if (obj == null) {
            throw null;
        }
        long j10 = this.njNibPNp;
        long jYxejkub = yxejkub();
        do {
            jELbhX59K = eLbhX59K();
            if (jELbhX59K >= jYxejkub) {
                jYxejkub = dUI84() + j10 + 1;
                if (jELbhX59K >= jYxejkub) {
                    return false;
                }
                mTWLV(jYxejkub);
            }
        } while (!q1ORKN(jELbhX59K, 1 + jELbhX59K));
        Na.N1vNRFSd.osx7Pl0E(this.vo5p9AUA, Na.N1vNRFSd.aXYSYCVY(jELbhX59K, j10), obj);
        return true;
    }

    @Override // java.util.Queue
    public Object peek() {
        Object objIvfTYNl;
        Object[] objArr = this.vo5p9AUA;
        long jSMxPLer = sMxPLer();
        long jAXYSYCVY = Na.N1vNRFSd.aXYSYCVY(jSMxPLer, this.njNibPNp);
        Object objIvfTYNl2 = Na.N1vNRFSd.ivfTYNl(objArr, jAXYSYCVY);
        if (objIvfTYNl2 != null) {
            return objIvfTYNl2;
        }
        if (jSMxPLer == eLbhX59K()) {
            return null;
        }
        do {
            objIvfTYNl = Na.N1vNRFSd.ivfTYNl(objArr, jAXYSYCVY);
        } while (objIvfTYNl == null);
        return objIvfTYNl;
    }

    @Override // java.util.Queue, Ja.VVpVRy
    public Object poll() {
        long jSMxPLer = sMxPLer();
        long jAXYSYCVY = Na.N1vNRFSd.aXYSYCVY(jSMxPLer, this.njNibPNp);
        Object[] objArr = this.vo5p9AUA;
        Object objIvfTYNl = Na.N1vNRFSd.ivfTYNl(objArr, jAXYSYCVY);
        if (objIvfTYNl == null) {
            if (jSMxPLer == eLbhX59K()) {
                return null;
            }
            do {
                objIvfTYNl = Na.N1vNRFSd.ivfTYNl(objArr, jAXYSYCVY);
            } while (objIvfTYNl == null);
        }
        Na.N1vNRFSd.dUI84(objArr, jAXYSYCVY, null);
        c1pvtY(jSMxPLer + 1);
        return objIvfTYNl;
    }

    @Override // Ja.VVpVRy
    public int qLLw0g(VVpVRy.MY3jR mY3jR, int i10) {
        if (mY3jR == null) {
            throw new IllegalArgumentException("c is null");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("limit is negative: " + i10);
        }
        if (i10 == 0) {
            return 0;
        }
        Object[] objArr = this.vo5p9AUA;
        long j10 = this.njNibPNp;
        long jSMxPLer = sMxPLer();
        for (int i11 = 0; i11 < i10; i11++) {
            long j11 = ((long) i11) + jSMxPLer;
            long jAXYSYCVY = Na.N1vNRFSd.aXYSYCVY(j11, j10);
            Object objIvfTYNl = Na.N1vNRFSd.ivfTYNl(objArr, jAXYSYCVY);
            if (objIvfTYNl == null) {
                return i11;
            }
            Na.N1vNRFSd.dUI84(objArr, jAXYSYCVY, null);
            c1pvtY(j11 + 1);
            mY3jR.accept(objIvfTYNl);
        }
        return i10;
    }

    @Override // Ma.MY3jR, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // Ma.MY3jR, java.util.AbstractCollection
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // Ma.MY3jR, Ja.Lx1jI.MY3jR
    public /* bridge */ /* synthetic */ int zDWsfFRp() {
        return super.zDWsfFRp();
    }
}
