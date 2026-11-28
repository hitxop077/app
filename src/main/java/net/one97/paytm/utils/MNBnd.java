package net.one97.paytm.utils;

import android.content.Context;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MNBnd implements p496q6.AAnYcst {
    public final Context eszJ2B0a;

    public MNBnd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    public static final void aXYSYCVY(int i10, String str, Double d10, Double d11, Double d12, Double d13, Double d14, Double d15, String str2, MNBnd mNBnd) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.iqeJCB(i10);
        n1vNRFSd.hykDcAq(p497q7.Lx1jI.sgsBv(str));
        n1vNRFSd.g6RGH0(d10 != null ? d10.doubleValue() : 0.0d);
        n1vNRFSd.pjLCAo(d11 != null ? d11.doubleValue() : 0.0d);
        n1vNRFSd.wzitIAJ8(d12 != null ? d12.doubleValue() : 0.0d);
        n1vNRFSd.ixFdeR(d13 != null ? d13.doubleValue() : 0.0d);
        n1vNRFSd.yeAakhkZ(d14 != null ? d14.doubleValue() : 0.0d);
        n1vNRFSd.nCkWf(d15 != null ? d15.doubleValue() : 0.0d);
        n1vNRFSd.vBYu1(str2);
        n1vNRFSd.tF6en9aP(d15 != null ? (long) d15.doubleValue() : 0L);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.ApiLog.stringValue, mNBnd.eszJ2B0a);
    }

    @Override // p496q6.AAnYcst
    public void doAdditionalHawkeyeLogging(String id2, String errorMessage) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        net.one97.paytm.network.AAnYcst.eszJ2B0a.aXYSYCVY(id2, MapsKt.mapOf(TuplesKt.to(net.one97.paytm.network.XbU7b.KEY1, errorMessage)));
    }

    @Override // p496q6.AAnYcst
    public void onSuccess(final int i10, final String str, String str2, final Double d10, final Double d11, final Double d12, final Double d13, final Double d14, final Double d15, String str3, final String str4) {
        PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: net.one97.paytm.utils.C7hy1o
            @Override // java.lang.Runnable
            public final void run() {
                MNBnd.aXYSYCVY(i10, str, d10, d11, d12, d13, d14, d15, str4, this);
            }
        });
    }
}
