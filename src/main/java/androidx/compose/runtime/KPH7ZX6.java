package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class KPH7ZX6 extends androidx.compose.runtime.snapshots.Qq2TyU2J implements Wg91SLQ, androidx.compose.runtime.snapshots.JmXmcSi {
    public MY3jR vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.compose.runtime.snapshots.AfGFIA {
        public long eLbhX59K;

        public MY3jR(long j10) {
            this.eLbhX59K = j10;
        }

        @Override // androidx.compose.runtime.snapshots.AfGFIA
        public void eLbhX59K(androidx.compose.runtime.snapshots.AfGFIA afGFIA) {
            Intrinsics.checkNotNull(afGFIA, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
            this.eLbhX59K = ((MY3jR) afGFIA).eLbhX59K;
        }

        public final long rjljd6i() {
            return this.eLbhX59K;
        }

        @Override // androidx.compose.runtime.snapshots.AfGFIA
        public androidx.compose.runtime.snapshots.AfGFIA zDWsfFRp() {
            return new MY3jR(this.eLbhX59K);
        }

        public final void zPJpxWz(long j10) {
            this.eLbhX59K = j10;
        }
    }

    public KPH7ZX6(long j10) {
        MY3jR mY3jR = new MY3jR(j10);
        if (androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.ivfTYNl()) {
            MY3jR mY3jR2 = new MY3jR(j10);
            mY3jR2.oZ7qYn(1);
            mY3jR.dUI84(mY3jR2);
        }
        this.vo5p9AUA = mY3jR;
    }

    @Override // androidx.compose.runtime.snapshots.JmXmcSi
    public KeEzd6Yp eLbhX59K() {
        return SvaBAkIt.oyaOvpOs();
    }

    @Override // androidx.compose.runtime.Wg91SLQ, androidx.compose.runtime.IJQvNt
    public long ivfTYNl() {
        return ((MY3jR) androidx.compose.runtime.snapshots.VI3TfJlk.jNLC3lHE(this.vo5p9AUA, this)).rjljd6i();
    }

    @Override // androidx.compose.runtime.Wg91SLQ
    public void nyeBEo(long j10) {
        androidx.compose.runtime.snapshots.Lx1jI lx1jIELbhX59K;
        MY3jR mY3jR = (MY3jR) androidx.compose.runtime.snapshots.VI3TfJlk.fk0tr(this.vo5p9AUA);
        if (mY3jR.rjljd6i() != j10) {
            MY3jR mY3jR2 = this.vo5p9AUA;
            androidx.compose.runtime.snapshots.VI3TfJlk.d3penA();
            synchronized (androidx.compose.runtime.snapshots.VI3TfJlk.ceTXybVl()) {
                lx1jIELbhX59K = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.eLbhX59K();
                ((MY3jR) androidx.compose.runtime.snapshots.VI3TfJlk.rrOpSI(mY3jR2, this, lx1jIELbhX59K, mY3jR)).zPJpxWz(j10);
                Unit unit = Unit.INSTANCE;
            }
            androidx.compose.runtime.snapshots.VI3TfJlk.sVizei(lx1jIELbhX59K, this);
        }
    }

    @Override // androidx.compose.runtime.snapshots.EY5bX
    public void q1ORKN(androidx.compose.runtime.snapshots.AfGFIA afGFIA) {
        Intrinsics.checkNotNull(afGFIA, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.vo5p9AUA = (MY3jR) afGFIA;
    }

    @Override // androidx.compose.runtime.snapshots.EY5bX
    public androidx.compose.runtime.snapshots.AfGFIA sMxPLer() {
        return this.vo5p9AUA;
    }

    public String toString() {
        return "MutableLongState(value=" + ((MY3jR) androidx.compose.runtime.snapshots.VI3TfJlk.fk0tr(this.vo5p9AUA)).rjljd6i() + ")@" + hashCode();
    }

    @Override // androidx.compose.runtime.snapshots.EY5bX
    public androidx.compose.runtime.snapshots.AfGFIA yxejkub(androidx.compose.runtime.snapshots.AfGFIA afGFIA, androidx.compose.runtime.snapshots.AfGFIA afGFIA2, androidx.compose.runtime.snapshots.AfGFIA afGFIA3) {
        Intrinsics.checkNotNull(afGFIA2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        Intrinsics.checkNotNull(afGFIA3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        if (((MY3jR) afGFIA2).rjljd6i() == ((MY3jR) afGFIA3).rjljd6i()) {
            return afGFIA2;
        }
        return null;
    }
}
