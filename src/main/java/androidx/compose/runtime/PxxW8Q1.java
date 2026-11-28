package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class PxxW8Q1 extends androidx.compose.runtime.snapshots.Qq2TyU2J implements AjKBk, androidx.compose.runtime.snapshots.JmXmcSi {
    public MY3jR vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.compose.runtime.snapshots.AfGFIA {
        public int eLbhX59K;

        public MY3jR(int i10) {
            this.eLbhX59K = i10;
        }

        @Override // androidx.compose.runtime.snapshots.AfGFIA
        public void eLbhX59K(androidx.compose.runtime.snapshots.AfGFIA afGFIA) {
            Intrinsics.checkNotNull(afGFIA, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
            this.eLbhX59K = ((MY3jR) afGFIA).eLbhX59K;
        }

        public final int rjljd6i() {
            return this.eLbhX59K;
        }

        @Override // androidx.compose.runtime.snapshots.AfGFIA
        public androidx.compose.runtime.snapshots.AfGFIA zDWsfFRp() {
            return new MY3jR(this.eLbhX59K);
        }

        public final void zPJpxWz(int i10) {
            this.eLbhX59K = i10;
        }
    }

    public PxxW8Q1(int i10) {
        MY3jR mY3jR = new MY3jR(i10);
        if (androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.ivfTYNl()) {
            MY3jR mY3jR2 = new MY3jR(i10);
            mY3jR2.oZ7qYn(1);
            mY3jR.dUI84(mY3jR2);
        }
        this.vo5p9AUA = mY3jR;
    }

    @Override // androidx.compose.runtime.AjKBk
    public void dUI84(int i10) {
        androidx.compose.runtime.snapshots.Lx1jI lx1jIELbhX59K;
        MY3jR mY3jR = (MY3jR) androidx.compose.runtime.snapshots.VI3TfJlk.fk0tr(this.vo5p9AUA);
        if (mY3jR.rjljd6i() != i10) {
            MY3jR mY3jR2 = this.vo5p9AUA;
            androidx.compose.runtime.snapshots.VI3TfJlk.d3penA();
            synchronized (androidx.compose.runtime.snapshots.VI3TfJlk.ceTXybVl()) {
                lx1jIELbhX59K = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.eLbhX59K();
                ((MY3jR) androidx.compose.runtime.snapshots.VI3TfJlk.rrOpSI(mY3jR2, this, lx1jIELbhX59K, mY3jR)).zPJpxWz(i10);
                Unit unit = Unit.INSTANCE;
            }
            androidx.compose.runtime.snapshots.VI3TfJlk.sVizei(lx1jIELbhX59K, this);
        }
    }

    @Override // androidx.compose.runtime.snapshots.JmXmcSi
    public KeEzd6Yp eLbhX59K() {
        return SvaBAkIt.oyaOvpOs();
    }

    @Override // androidx.compose.runtime.snapshots.EY5bX
    public void q1ORKN(androidx.compose.runtime.snapshots.AfGFIA afGFIA) {
        Intrinsics.checkNotNull(afGFIA, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.vo5p9AUA = (MY3jR) afGFIA;
    }

    @Override // androidx.compose.runtime.snapshots.EY5bX
    public androidx.compose.runtime.snapshots.AfGFIA sMxPLer() {
        return this.vo5p9AUA;
    }

    public String toString() {
        return "MutableIntState(value=" + ((MY3jR) androidx.compose.runtime.snapshots.VI3TfJlk.fk0tr(this.vo5p9AUA)).rjljd6i() + ")@" + hashCode();
    }

    @Override // androidx.compose.runtime.snapshots.EY5bX
    public androidx.compose.runtime.snapshots.AfGFIA yxejkub(androidx.compose.runtime.snapshots.AfGFIA afGFIA, androidx.compose.runtime.snapshots.AfGFIA afGFIA2, androidx.compose.runtime.snapshots.AfGFIA afGFIA3) {
        Intrinsics.checkNotNull(afGFIA2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        Intrinsics.checkNotNull(afGFIA3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        if (((MY3jR) afGFIA2).rjljd6i() == ((MY3jR) afGFIA3).rjljd6i()) {
            return afGFIA2;
        }
        return null;
    }

    @Override // androidx.compose.runtime.AjKBk, androidx.compose.runtime.AL02fFI
    public int zDWsfFRp() {
        return ((MY3jR) androidx.compose.runtime.snapshots.VI3TfJlk.jNLC3lHE(this.vo5p9AUA, this)).rjljd6i();
    }
}
