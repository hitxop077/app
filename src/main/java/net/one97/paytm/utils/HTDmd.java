package net.one97.paytm.utils;

import android.content.Context;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class HTDmd implements p496q6.AAnYcst {
    public final Context eszJ2B0a;

    public HTDmd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    public static final void aXYSYCVY(int i10, String str, String str2, String str3, Double d10, String str4, HTDmd hTDmd) {
        String string;
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.iqeJCB(i10);
        n1vNRFSd.cNOKsX(str);
        n1vNRFSd.hykDcAq(str2);
        n1vNRFSd.pIeOLUO0(str3);
        if (d10 == null || (string = d10.toString()) == null) {
            string = "";
        }
        n1vNRFSd.tV9jQB5(string);
        n1vNRFSd.vBYu1(str4);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.PushExtraLog.stringValue, hTDmd.eszJ2B0a);
    }

    @Override // p496q6.AAnYcst
    public void onSuccess(final int i10, final String str, final String str2, final Double d10, Double d11, Double d12, Double d13, Double d14, Double d15, final String str3, final String str4) {
        PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: net.one97.paytm.utils.HUx1xD
            @Override // java.lang.Runnable
            public final void run() {
                HTDmd.aXYSYCVY(i10, str3, str, str2, d10, str4, this);
            }
        });
    }

    @Override // p496q6.AAnYcst
    public void doAdditionalHawkeyeLogging(String id2, String str) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(str, YXAkFhvmrjl.coD);
        net.one97.paytm.network.AAnYcst.eszJ2B0a.aXYSYCVY(id2, MapsKt.mapOf(TuplesKt.to(net.one97.paytm.network.XbU7b.KEY1, str)));
    }
}
