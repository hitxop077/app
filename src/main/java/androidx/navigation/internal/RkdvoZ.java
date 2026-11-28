package androidx.navigation.internal;

import androidx.collection.AL02fFI;
import androidx.collection.ZnYtB8l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import u7rjw8k1.B7egvu;
import u7rjw8k1.Q5YIo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RkdvoZ {
    public final AL02fFI aXYSYCVY;
    public int eLbhX59K;
    public final Q5YIo eszJ2B0a;
    public String ivfTYNl;
    public String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Iterator, KMutableIterator {
        public int njNibPNp = -1;
        public boolean vo5p9AUA;

        public MY3jR() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public B7egvu next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.vo5p9AUA = true;
            AL02fFI aL02fFIOZ7qYn = RkdvoZ.this.oZ7qYn();
            int i10 = this.njNibPNp + 1;
            this.njNibPNp = i10;
            return (B7egvu) aL02fFIOZ7qYn.rtsRj(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp + 1 < RkdvoZ.this.oZ7qYn().jAM6dcNA();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.vo5p9AUA) {
                throw new IllegalStateException("You must call next() before you can remove an element");
            }
            AL02fFI aL02fFIOZ7qYn = RkdvoZ.this.oZ7qYn();
            ((B7egvu) aL02fFIOZ7qYn.rtsRj(this.njNibPNp)).sVizei(null);
            aL02fFIOZ7qYn.mTWLV(this.njNibPNp);
            this.njNibPNp--;
            this.vo5p9AUA = false;
        }
    }

    public RkdvoZ(Q5YIo graph) {
        Intrinsics.checkNotNullParameter(graph, "graph");
        this.eszJ2B0a = graph;
        this.aXYSYCVY = new AL02fFI(0, 1, null);
    }

    public static /* synthetic */ B7egvu osx7Pl0E(RkdvoZ rkdvoZ, int i10, B7egvu b7egvu, boolean z10, B7egvu b7egvu2, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            b7egvu2 = null;
        }
        return rkdvoZ.ivfTYNl(i10, b7egvu, z10, b7egvu2);
    }

    public final B7egvu aXYSYCVY(int i10) {
        return osx7Pl0E(this, i10, this.eszJ2B0a, false, null, 8, null);
    }

    public final String dUI84(String superName) {
        Intrinsics.checkNotNullParameter(superName, "superName");
        return this.eszJ2B0a.eImdmIyv() != 0 ? superName : "the root navigation";
    }

    public final B7egvu eLbhX59K(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return zDWsfFRp(str, true);
    }

    public final void eszJ2B0a(B7egvu node) {
        Intrinsics.checkNotNullParameter(node, "node");
        int iEImdmIyv = node.eImdmIyv();
        String strEgsKh = node.egsKh();
        if (iEImdmIyv == 0 && strEgsKh == null) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
        }
        if (this.eszJ2B0a.egsKh() != null && Intrinsics.areEqual(strEgsKh, this.eszJ2B0a.egsKh())) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same route as graph " + this.eszJ2B0a).toString());
        }
        if (iEImdmIyv == this.eszJ2B0a.eImdmIyv()) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same id as graph " + this.eszJ2B0a).toString());
        }
        B7egvu b7egvu = (B7egvu) this.aXYSYCVY.ivfTYNl(iEImdmIyv);
        if (b7egvu == node) {
            return;
        }
        if (node.fk0tr() != null) {
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
        }
        if (b7egvu != null) {
            b7egvu.sVizei(null);
        }
        node.sVizei(this.eszJ2B0a);
        this.aXYSYCVY.uYRSwDm(node.eImdmIyv(), node);
    }

    public final B7egvu ivfTYNl(int i10, B7egvu b7egvu, boolean z10, B7egvu b7egvu2) {
        B7egvu b7egvu3 = (B7egvu) this.aXYSYCVY.ivfTYNl(i10);
        if (b7egvu2 != null) {
            if (Intrinsics.areEqual(b7egvu3, b7egvu2) && Intrinsics.areEqual(b7egvu3.fk0tr(), b7egvu2.fk0tr())) {
                return b7egvu3;
            }
            b7egvu3 = null;
        } else if (b7egvu3 != null) {
            return b7egvu3;
        }
        if (z10) {
            Iterator it2 = SequencesKt.asSequence(ZnYtB8l.aXYSYCVY(this.aXYSYCVY)).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    b7egvu3 = null;
                    break;
                }
                B7egvu b7egvu4 = (B7egvu) it2.next();
                B7egvu b7egvuOqgjooY = (!(b7egvu4 instanceof Q5YIo) || Intrinsics.areEqual(b7egvu4, b7egvu)) ? null : ((Q5YIo) b7egvu4).oqgjooY(i10, this.eszJ2B0a, true, b7egvu2);
                if (b7egvuOqgjooY != null) {
                    b7egvu3 = b7egvuOqgjooY;
                    break;
                }
            }
        }
        if (b7egvu3 != null) {
            return b7egvu3;
        }
        if (this.eszJ2B0a.fk0tr() == null || Intrinsics.areEqual(this.eszJ2B0a.fk0tr(), b7egvu)) {
            return null;
        }
        Q5YIo q5YIoFk0tr = this.eszJ2B0a.fk0tr();
        Intrinsics.checkNotNull(q5YIoFk0tr);
        return q5YIoFk0tr.oqgjooY(i10, this.eszJ2B0a, z10, b7egvu2);
    }

    public final void jAM6dcNA(int i10) {
        if (i10 != this.eszJ2B0a.eImdmIyv()) {
            if (this.ivfTYNl != null) {
                rtsRj(null);
            }
            this.eLbhX59K = i10;
            this.zDWsfFRp = null;
            return;
        }
        throw new IllegalArgumentException(("Start destination " + i10 + " cannot use the same id as the graph " + this.eszJ2B0a).toString());
    }

    public final B7egvu.AAnYcst mTWLV(B7egvu.AAnYcst aAnYcst, u7rjw8k1.ZnYtB8l navDeepLinkRequest, boolean z10, boolean z11, B7egvu lastVisited) {
        B7egvu.AAnYcst aAnYcst2;
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        Intrinsics.checkNotNullParameter(lastVisited, "lastVisited");
        B7egvu.AAnYcst aAnYcstOFBLnx7 = null;
        if (z10) {
            Q5YIo<B7egvu> q5YIo = this.eszJ2B0a;
            ArrayList arrayList = new ArrayList();
            for (B7egvu b7egvu : q5YIo) {
                B7egvu.AAnYcst aAnYcstD3penA = !Intrinsics.areEqual(b7egvu, lastVisited) ? b7egvu.d3penA(navDeepLinkRequest) : null;
                if (aAnYcstD3penA != null) {
                    arrayList.add(aAnYcstD3penA);
                }
            }
            aAnYcst2 = (B7egvu.AAnYcst) CollectionsKt.maxOrNull((Iterable) arrayList);
        } else {
            aAnYcst2 = null;
        }
        Q5YIo q5YIoFk0tr = this.eszJ2B0a.fk0tr();
        if (q5YIoFk0tr != null && z11 && !Intrinsics.areEqual(q5YIoFk0tr, lastVisited)) {
            aAnYcstOFBLnx7 = q5YIoFk0tr.oFBLnx7(navDeepLinkRequest, z10, true, this.eszJ2B0a);
        }
        return (B7egvu.AAnYcst) CollectionsKt.maxOrNull((Iterable) CollectionsKt.listOfNotNull((Object[]) new B7egvu.AAnYcst[]{aAnYcst, aAnYcst2, aAnYcstOFBLnx7}));
    }

    public final AL02fFI oZ7qYn() {
        return this.aXYSYCVY;
    }

    public final int q1ORKN() {
        return this.eLbhX59K;
    }

    public final String qLLw0g() {
        return this.zDWsfFRp;
    }

    public final void rJCQt16(String str) {
        this.zDWsfFRp = str;
    }

    public final String rjljd6i() {
        if (this.zDWsfFRp == null) {
            String strValueOf = this.ivfTYNl;
            if (strValueOf == null) {
                strValueOf = String.valueOf(this.eLbhX59K);
            }
            this.zDWsfFRp = strValueOf;
        }
        String str = this.zDWsfFRp;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public final void rtsRj(String str) {
        int iHashCode;
        if (str == null) {
            iHashCode = 0;
        } else {
            if (Intrinsics.areEqual(str, this.eszJ2B0a.egsKh())) {
                throw new IllegalArgumentException(("Start destination " + str + " cannot use the same route as the graph " + this.eszJ2B0a).toString());
            }
            if (StringsKt.isBlank(str)) {
                throw new IllegalArgumentException("Cannot have an empty start destination route");
            }
            iHashCode = B7egvu.fdmP9GD.eLbhX59K(str).hashCode();
        }
        this.eLbhX59K = iHashCode;
        this.ivfTYNl = str;
    }

    public final String uTIfLNK0() {
        return this.ivfTYNl;
    }

    public final Iterator uYRSwDm() {
        return new MY3jR();
    }

    public final B7egvu.AAnYcst yxejkub(B7egvu.AAnYcst aAnYcst, u7rjw8k1.ZnYtB8l navDeepLinkRequest) {
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        return mTWLV(aAnYcst, navDeepLinkRequest, true, false, this.eszJ2B0a);
    }

    public final B7egvu zDWsfFRp(String route, boolean z10) {
        Object next;
        B7egvu b7egvu;
        Intrinsics.checkNotNullParameter(route, "route");
        Iterator it2 = SequencesKt.asSequence(ZnYtB8l.aXYSYCVY(this.aXYSYCVY)).iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            b7egvu = (B7egvu) next;
            if (StringsKt.equals$default(b7egvu.egsKh(), route, false, 2, null)) {
                break;
            }
        } while (b7egvu.myMyVU(route) == null);
        B7egvu b7egvu2 = (B7egvu) next;
        if (b7egvu2 != null) {
            return b7egvu2;
        }
        if (!z10 || this.eszJ2B0a.fk0tr() == null) {
            return null;
        }
        Q5YIo q5YIoFk0tr = this.eszJ2B0a.fk0tr();
        Intrinsics.checkNotNull(q5YIoFk0tr);
        return q5YIoFk0tr.wZvYQ(route);
    }

    public final int zPJpxWz() {
        return this.eLbhX59K;
    }
}
