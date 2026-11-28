package wcdvx3jy;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class W7Cnq5 extends N1vNRFSd implements Iterator, KMutableIterator {
    public boolean fdmP9GD;
    public int vskcqLTQ;
    public Object xINpNt2d;
    public final XbU7b zYD7SXW6;

    public W7Cnq5(XbU7b xbU7b, JmXmcSi[] jmXmcSiArr) {
        super(xbU7b.dUI84(), jmXmcSiArr);
        this.zYD7SXW6 = xbU7b;
        this.vskcqLTQ = xbU7b.osx7Pl0E();
    }

    private final void rjljd6i() {
        if (this.zYD7SXW6.osx7Pl0E() != this.vskcqLTQ) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // wcdvx3jy.N1vNRFSd, java.util.Iterator
    public Object next() {
        rjljd6i();
        this.xINpNt2d = eLbhX59K();
        this.fdmP9GD = true;
        return super.next();
    }

    public final void q1ORKN(Object obj, Object obj2) {
        if (this.zYD7SXW6.containsKey(obj)) {
            if (hasNext()) {
                Object objELbhX59K = eLbhX59K();
                this.zYD7SXW6.put(obj, obj2);
                qLLw0g(objELbhX59K != null ? objELbhX59K.hashCode() : 0, this.zYD7SXW6.dUI84(), objELbhX59K, 0);
            } else {
                this.zYD7SXW6.put(obj, obj2);
            }
            this.vskcqLTQ = this.zYD7SXW6.osx7Pl0E();
        }
    }

    public final void qLLw0g(int i10, AXWzg4r aXWzg4r, Object obj, int i11) {
        int i12 = i11 * 5;
        if (i12 > 30) {
            osx7Pl0E()[i11].q1ORKN(aXWzg4r.mTWLV(), aXWzg4r.mTWLV().length, 0);
            while (!Intrinsics.areEqual(osx7Pl0E()[i11].eszJ2B0a(), obj)) {
                osx7Pl0E()[i11].rjljd6i();
            }
            oZ7qYn(i11);
            return;
        }
        int iOsx7Pl0E = 1 << H8UuVVi.osx7Pl0E(i10, i12);
        if (aXWzg4r.rJCQt16(iOsx7Pl0E)) {
            osx7Pl0E()[i11].q1ORKN(aXWzg4r.mTWLV(), aXWzg4r.uTIfLNK0() * 2, aXWzg4r.uYRSwDm(iOsx7Pl0E));
            oZ7qYn(i11);
        } else {
            int iANB31q = aXWzg4r.aNB31q(iOsx7Pl0E);
            AXWzg4r aXWzg4rYdGaB1bU = aXWzg4r.ydGaB1bU(iANB31q);
            osx7Pl0E()[i11].q1ORKN(aXWzg4r.mTWLV(), aXWzg4r.uTIfLNK0() * 2, iANB31q);
            qLLw0g(i10, aXWzg4rYdGaB1bU, obj, i11 + 1);
        }
    }

    @Override // wcdvx3jy.N1vNRFSd, java.util.Iterator
    public void remove() {
        zPJpxWz();
        if (hasNext()) {
            Object objELbhX59K = eLbhX59K();
            TypeIntrinsics.asMutableMap(this.zYD7SXW6).remove(this.xINpNt2d);
            qLLw0g(objELbhX59K != null ? objELbhX59K.hashCode() : 0, this.zYD7SXW6.dUI84(), objELbhX59K, 0);
        } else {
            TypeIntrinsics.asMutableMap(this.zYD7SXW6).remove(this.xINpNt2d);
        }
        this.xINpNt2d = null;
        this.fdmP9GD = false;
        this.vskcqLTQ = this.zYD7SXW6.osx7Pl0E();
    }

    public final void zPJpxWz() {
        if (!this.fdmP9GD) {
            throw new IllegalStateException();
        }
    }
}
