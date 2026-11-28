package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableListIterator;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg extends MY3jR implements ListIterator, KMutableListIterator {
    public int fdmP9GD;
    public final XbU7b gmzPK;
    public Lx1jI xINpNt2d;
    public int zYD7SXW6;

    public GU39Hcg(XbU7b xbU7b, int i10) {
        super(i10, xbU7b.size());
        this.gmzPK = xbU7b;
        this.zYD7SXW6 = xbU7b.dUI84();
        this.fdmP9GD = -1;
        q1ORKN();
    }

    private final void qLLw0g() {
        oZ7qYn(this.gmzPK.size());
        this.zYD7SXW6 = this.gmzPK.dUI84();
        this.fdmP9GD = -1;
        q1ORKN();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.MY3jR, java.util.ListIterator
    public void add(Object obj) {
        rjljd6i();
        this.gmzPK.add(ivfTYNl(), obj);
        dUI84(ivfTYNl() + 1);
        qLLw0g();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        rjljd6i();
        eszJ2B0a();
        this.fdmP9GD = ivfTYNl();
        Lx1jI lx1jI = this.xINpNt2d;
        if (lx1jI == null) {
            Object[] objArrYxejkub = this.gmzPK.yxejkub();
            int iIvfTYNl = ivfTYNl();
            dUI84(iIvfTYNl + 1);
            return objArrYxejkub[iIvfTYNl];
        }
        if (lx1jI.hasNext()) {
            dUI84(ivfTYNl() + 1);
            return lx1jI.next();
        }
        Object[] objArrYxejkub2 = this.gmzPK.yxejkub();
        int iIvfTYNl2 = ivfTYNl();
        dUI84(iIvfTYNl2 + 1);
        return objArrYxejkub2[iIvfTYNl2 - lx1jI.osx7Pl0E()];
    }

    @Override // java.util.ListIterator
    public Object previous() {
        rjljd6i();
        eLbhX59K();
        this.fdmP9GD = ivfTYNl() - 1;
        Lx1jI lx1jI = this.xINpNt2d;
        if (lx1jI == null) {
            Object[] objArrYxejkub = this.gmzPK.yxejkub();
            dUI84(ivfTYNl() - 1);
            return objArrYxejkub[ivfTYNl()];
        }
        if (ivfTYNl() <= lx1jI.osx7Pl0E()) {
            dUI84(ivfTYNl() - 1);
            return lx1jI.previous();
        }
        Object[] objArrYxejkub2 = this.gmzPK.yxejkub();
        dUI84(ivfTYNl() - 1);
        return objArrYxejkub2[ivfTYNl() - lx1jI.osx7Pl0E()];
    }

    public final void q1ORKN() {
        Object[] objArrQLLw0g = this.gmzPK.qLLw0g();
        if (objArrQLLw0g == null) {
            this.xINpNt2d = null;
            return;
        }
        int iZDWsfFRp = Bv3FS.zDWsfFRp(this.gmzPK.size());
        int iCoerceAtMost = RangesKt.coerceAtMost(ivfTYNl(), iZDWsfFRp);
        int iQ1ORKN = (this.gmzPK.q1ORKN() / 5) + 1;
        Lx1jI lx1jI = this.xINpNt2d;
        if (lx1jI == null) {
            this.xINpNt2d = new Lx1jI(objArrQLLw0g, iCoerceAtMost, iZDWsfFRp, iQ1ORKN);
        } else {
            Intrinsics.checkNotNull(lx1jI);
            lx1jI.q1ORKN(objArrQLLw0g, iCoerceAtMost, iZDWsfFRp, iQ1ORKN);
        }
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.MY3jR, java.util.ListIterator, java.util.Iterator
    public void remove() {
        rjljd6i();
        zPJpxWz();
        this.gmzPK.remove(this.fdmP9GD);
        if (this.fdmP9GD < ivfTYNl()) {
            dUI84(this.fdmP9GD);
        }
        qLLw0g();
    }

    public final void rjljd6i() {
        if (this.zYD7SXW6 != this.gmzPK.dUI84()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.MY3jR, java.util.ListIterator
    public void set(Object obj) {
        rjljd6i();
        zPJpxWz();
        this.gmzPK.set(this.fdmP9GD, obj);
        this.zYD7SXW6 = this.gmzPK.dUI84();
        q1ORKN();
    }

    public final void zPJpxWz() {
        if (this.fdmP9GD == -1) {
            throw new IllegalStateException();
        }
    }
}
