package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class S9Hj6Bxi extends androidx.compose.runtime.snapshots.Qq2TyU2J implements androidx.compose.runtime.snapshots.JmXmcSi {
    public MY3jR gmzPK;
    public final KeEzd6Yp vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.compose.runtime.snapshots.AfGFIA {
        public Object eLbhX59K;

        public MY3jR(Object obj) {
            this.eLbhX59K = obj;
        }

        @Override // androidx.compose.runtime.snapshots.AfGFIA
        public void eLbhX59K(androidx.compose.runtime.snapshots.AfGFIA afGFIA) {
            Intrinsics.checkNotNull(afGFIA, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
            this.eLbhX59K = ((MY3jR) afGFIA).eLbhX59K;
        }

        public final Object rjljd6i() {
            return this.eLbhX59K;
        }

        @Override // androidx.compose.runtime.snapshots.AfGFIA
        public androidx.compose.runtime.snapshots.AfGFIA zDWsfFRp() {
            return new MY3jR(this.eLbhX59K);
        }

        public final void zPJpxWz(Object obj) {
            this.eLbhX59K = obj;
        }
    }

    public S9Hj6Bxi(Object obj, KeEzd6Yp keEzd6Yp) {
        this.vo5p9AUA = keEzd6Yp;
        MY3jR mY3jR = new MY3jR(obj);
        if (androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.ivfTYNl()) {
            MY3jR mY3jR2 = new MY3jR(obj);
            mY3jR2.oZ7qYn(1);
            mY3jR.dUI84(mY3jR2);
        }
        this.gmzPK = mY3jR;
    }

    @Override // androidx.compose.runtime.snapshots.JmXmcSi
    public KeEzd6Yp eLbhX59K() {
        return this.vo5p9AUA;
    }

    @Override // androidx.compose.runtime.FjjWA4N, androidx.compose.runtime.QwG7ExJ
    public Object getValue() {
        return ((MY3jR) androidx.compose.runtime.snapshots.VI3TfJlk.jNLC3lHE(this.gmzPK, this)).rjljd6i();
    }

    @Override // androidx.compose.runtime.snapshots.EY5bX
    public void q1ORKN(androidx.compose.runtime.snapshots.AfGFIA afGFIA) {
        Intrinsics.checkNotNull(afGFIA, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.gmzPK = (MY3jR) afGFIA;
    }

    @Override // androidx.compose.runtime.snapshots.EY5bX
    public androidx.compose.runtime.snapshots.AfGFIA sMxPLer() {
        return this.gmzPK;
    }

    @Override // androidx.compose.runtime.FjjWA4N
    public void setValue(Object obj) {
        androidx.compose.runtime.snapshots.Lx1jI lx1jIELbhX59K;
        MY3jR mY3jR = (MY3jR) androidx.compose.runtime.snapshots.VI3TfJlk.fk0tr(this.gmzPK);
        if (eLbhX59K().eszJ2B0a(mY3jR.rjljd6i(), obj)) {
            return;
        }
        MY3jR mY3jR2 = this.gmzPK;
        androidx.compose.runtime.snapshots.VI3TfJlk.d3penA();
        synchronized (androidx.compose.runtime.snapshots.VI3TfJlk.ceTXybVl()) {
            lx1jIELbhX59K = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.eLbhX59K();
            ((MY3jR) androidx.compose.runtime.snapshots.VI3TfJlk.rrOpSI(mY3jR2, this, lx1jIELbhX59K, mY3jR)).zPJpxWz(obj);
            Unit unit = Unit.INSTANCE;
        }
        androidx.compose.runtime.snapshots.VI3TfJlk.sVizei(lx1jIELbhX59K, this);
    }

    public String toString() {
        return "MutableState(value=" + ((MY3jR) androidx.compose.runtime.snapshots.VI3TfJlk.fk0tr(this.gmzPK)).rjljd6i() + ")@" + hashCode();
    }

    @Override // androidx.compose.runtime.snapshots.EY5bX
    public androidx.compose.runtime.snapshots.AfGFIA yxejkub(androidx.compose.runtime.snapshots.AfGFIA afGFIA, androidx.compose.runtime.snapshots.AfGFIA afGFIA2, androidx.compose.runtime.snapshots.AfGFIA afGFIA3) {
        Intrinsics.checkNotNull(afGFIA, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        MY3jR mY3jR = (MY3jR) afGFIA;
        Intrinsics.checkNotNull(afGFIA2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        MY3jR mY3jR2 = (MY3jR) afGFIA2;
        Intrinsics.checkNotNull(afGFIA3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        MY3jR mY3jR3 = (MY3jR) afGFIA3;
        if (eLbhX59K().eszJ2B0a(mY3jR2.rjljd6i(), mY3jR3.rjljd6i())) {
            return afGFIA2;
        }
        Object objAXYSYCVY = eLbhX59K().aXYSYCVY(mY3jR.rjljd6i(), mY3jR2.rjljd6i(), mY3jR3.rjljd6i());
        if (objAXYSYCVY == null) {
            return null;
        }
        androidx.compose.runtime.snapshots.AfGFIA afGFIAZDWsfFRp = mY3jR3.zDWsfFRp();
        Intrinsics.checkNotNull(afGFIAZDWsfFRp, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.mergeRecords$lambda$4>");
        ((MY3jR) afGFIAZDWsfFRp).zPJpxWz(objAXYSYCVY);
        return afGFIAZDWsfFRp;
    }
}
