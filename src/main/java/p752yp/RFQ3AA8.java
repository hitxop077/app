package p752yp;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst;
import net.one97.paytm.v2.features.cashbacklanding.ui.MY3jR;
import net.one97.paytm.v2.features.cashbacklanding.ui.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 {
    public final int aXYSYCVY;
    public final MY3jR eszJ2B0a;

    public RFQ3AA8(MY3jR adapter, int i10) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.eszJ2B0a = adapter;
        this.aXYSYCVY = i10;
    }

    public final MY3jR aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final AAnYcst eszJ2B0a(MY3jR adapterHelper) {
        Intrinsics.checkNotNullParameter(adapterHelper, "adapterHelper");
        int i10 = this.aXYSYCVY;
        Zp.RFQ3AA8.AAnYcst.MY3jR mY3jR = Zp.RFQ3AA8.AAnYcst.eszJ2B0a;
        return (i10 == mY3jR.osx7Pl0E() || this.aXYSYCVY == mY3jR.oZ7qYn()) ? new net.one97.paytm.v2.features.cashbacklanding.ui.RFQ3AA8() : new VI3TfJlk(adapterHelper);
    }
}
