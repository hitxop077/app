package androidx.lifecycle;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class NUIvmoc {
    public final VI3TfJlk.AAnYcst aXYSYCVY;
    public final GU39Hcg eLbhX59K;
    public final VI3TfJlk eszJ2B0a;
    public final XR9Xco zDWsfFRp;

    public NUIvmoc(VI3TfJlk lifecycle, VI3TfJlk.AAnYcst minState, GU39Hcg dispatchQueue, final IDClkQ0 parentJob) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(minState, "minState");
        Intrinsics.checkNotNullParameter(dispatchQueue, "dispatchQueue");
        Intrinsics.checkNotNullParameter(parentJob, "parentJob");
        this.eszJ2B0a = lifecycle;
        this.aXYSYCVY = minState;
        this.eLbhX59K = dispatchQueue;
        XR9Xco xR9Xco = new XR9Xco() { // from class: androidx.lifecycle.Gyx10a
            @Override // androidx.lifecycle.XR9Xco
            public final void onStateChanged(RkdvoZ rkdvoZ, VI3TfJlk.MY3jR mY3jR) {
                NUIvmoc.eLbhX59K(this.njNibPNp, parentJob, rkdvoZ, mY3jR);
            }
        };
        this.zDWsfFRp = xR9Xco;
        if (lifecycle.aXYSYCVY() != VI3TfJlk.AAnYcst.DESTROYED) {
            lifecycle.eszJ2B0a(xR9Xco);
        } else {
            IDClkQ0.MY3jR.eszJ2B0a(parentJob, null, 1, null);
            aXYSYCVY();
        }
    }

    public static final void eLbhX59K(NUIvmoc nUIvmoc, IDClkQ0 iDClkQ0, RkdvoZ source, VI3TfJlk.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(mY3jR, "<unused var>");
        if (source.getLifecycle().aXYSYCVY() == VI3TfJlk.AAnYcst.DESTROYED) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            nUIvmoc.aXYSYCVY();
        } else if (source.getLifecycle().aXYSYCVY().compareTo(nUIvmoc.aXYSYCVY) < 0) {
            nUIvmoc.eLbhX59K.oZ7qYn();
        } else {
            nUIvmoc.eLbhX59K.rjljd6i();
        }
    }

    public final void aXYSYCVY() {
        this.eszJ2B0a.zDWsfFRp(this.zDWsfFRp);
        this.eLbhX59K.dUI84();
    }
}
