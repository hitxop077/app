package La;

import Ja.VVpVRy;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR extends N1vNRFSd {
    public MY3jR(int i10) {
        super(i10);
    }

    @Override // Ja.VVpVRy
    public Object aXYSYCVY() {
        AtomicReferenceArray atomicReferenceArray = this.njNibPNp;
        long jSMxPLer = sMxPLer();
        int iELbhX59K = Ka.MY3jR.eLbhX59K(jSMxPLer, this.vo5p9AUA);
        Object objOZ7qYn = Ka.MY3jR.oZ7qYn(atomicReferenceArray, iELbhX59K);
        if (objOZ7qYn == null) {
            return null;
        }
        Ka.MY3jR.q1ORKN(atomicReferenceArray, iELbhX59K, null);
        c1pvtY(jSMxPLer + 1);
        return objOZ7qYn;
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
        int i10 = this.vo5p9AUA;
        long jYxejkub = yxejkub();
        do {
            jELbhX59K = eLbhX59K();
            if (jELbhX59K >= jYxejkub) {
                jYxejkub = dUI84() + ((long) i10) + 1;
                if (jELbhX59K >= jYxejkub) {
                    return false;
                }
                mTWLV(jYxejkub);
            }
        } while (!q1ORKN(jELbhX59K, 1 + jELbhX59K));
        Ka.MY3jR.qLLw0g(this.njNibPNp, Ka.MY3jR.eLbhX59K(jELbhX59K, i10), obj);
        return true;
    }

    @Override // java.util.Queue
    public Object peek() {
        Object objOZ7qYn;
        AtomicReferenceArray atomicReferenceArray = this.njNibPNp;
        long jSMxPLer = sMxPLer();
        int iELbhX59K = Ka.MY3jR.eLbhX59K(jSMxPLer, this.vo5p9AUA);
        Object objOZ7qYn2 = Ka.MY3jR.oZ7qYn(atomicReferenceArray, iELbhX59K);
        if (objOZ7qYn2 != null) {
            return objOZ7qYn2;
        }
        if (jSMxPLer == eLbhX59K()) {
            return null;
        }
        do {
            objOZ7qYn = Ka.MY3jR.oZ7qYn(atomicReferenceArray, iELbhX59K);
        } while (objOZ7qYn == null);
        return objOZ7qYn;
    }

    @Override // java.util.Queue, Ja.VVpVRy
    public Object poll() {
        long jSMxPLer = sMxPLer();
        int iELbhX59K = Ka.MY3jR.eLbhX59K(jSMxPLer, this.vo5p9AUA);
        AtomicReferenceArray atomicReferenceArray = this.njNibPNp;
        Object objOZ7qYn = Ka.MY3jR.oZ7qYn(atomicReferenceArray, iELbhX59K);
        if (objOZ7qYn == null) {
            if (jSMxPLer == eLbhX59K()) {
                return null;
            }
            do {
                objOZ7qYn = Ka.MY3jR.oZ7qYn(atomicReferenceArray, iELbhX59K);
            } while (objOZ7qYn == null);
        }
        Ka.MY3jR.q1ORKN(atomicReferenceArray, iELbhX59K, null);
        c1pvtY(jSMxPLer + 1);
        return objOZ7qYn;
    }

    @Override // Ja.VVpVRy
    public int qLLw0g(VVpVRy.MY3jR mY3jR, int i10) {
        if (mY3jR == null) {
            throw new IllegalArgumentException(zkhTrzmEWKTQ.TqWZoza);
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("limit is negative: " + i10);
        }
        if (i10 == 0) {
            return 0;
        }
        AtomicReferenceArray atomicReferenceArray = this.njNibPNp;
        int i11 = this.vo5p9AUA;
        long jSMxPLer = sMxPLer();
        for (int i12 = 0; i12 < i10; i12++) {
            long j10 = ((long) i12) + jSMxPLer;
            int iELbhX59K = Ka.MY3jR.eLbhX59K(j10, i11);
            Object objOZ7qYn = Ka.MY3jR.oZ7qYn(atomicReferenceArray, iELbhX59K);
            if (objOZ7qYn == null) {
                return i12;
            }
            Ka.MY3jR.q1ORKN(atomicReferenceArray, iELbhX59K, null);
            c1pvtY(j10 + 1);
            mY3jR.accept(objOZ7qYn);
        }
        return i10;
    }
}
