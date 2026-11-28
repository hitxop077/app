package net.one97.paytm.utils;

import android.content.Context;
import com.paytm.network.utils.NetworkModule;
import com.paytm.utility.imagelib.PaytmLibraryGlideModule;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AjKBk implements p648v7.N1vNRFSd {
    public static final AjKBk eszJ2B0a = new AjKBk();

    @Override // p648v7.N1vNRFSd
    public void aXYSYCVY(Object obj, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.paytm.utility.helper.ImgLibHawkeyeEvents");
        p648v7.GU39Hcg gU39Hcg = (p648v7.GU39Hcg) obj;
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.iqeJCB(gU39Hcg.zDWsfFRp());
        n1vNRFSd.yRR2N(gU39Hcg.osx7Pl0E());
        n1vNRFSd.pfHToxF(gU39Hcg.aXYSYCVY());
        n1vNRFSd.hykDcAq(gU39Hcg.rjljd6i());
        n1vNRFSd.vBYu1(gU39Hcg.qLLw0g());
        n1vNRFSd.qTUhfZ(gU39Hcg.oZ7qYn());
        n1vNRFSd.pIeOLUO0(gU39Hcg.eszJ2B0a());
        n1vNRFSd.ksKCnVS(PI2oT3rO.XbU7b.USER_FACING.toString());
        n1vNRFSd.tF6en9aP(gU39Hcg.dUI84());
        n1vNRFSd.yRhi0ouT(gU39Hcg.q1ORKN());
        n1vNRFSd.u4hrVG5i = NetworkModule.getNetworkThreadCount();
        n1vNRFSd.cNOKsX(gU39Hcg.eLbhX59K());
        n1vNRFSd.u4hrVG5i(gU39Hcg.ivfTYNl());
        n1vNRFSd.aB0u11(PaytmLibraryGlideModule.INSTANCE.aXYSYCVY() ? 1 : 0);
        n1vNRFSd.zgyCN88q(gU39Hcg.zPJpxWz());
        PI2oT3rO.qLLw0g(n1vNRFSd, gU39Hcg.uTIfLNK0() ? PI2oT3rO.RFQ3AA8.ImgLog.stringValue : PI2oT3rO.RFQ3AA8.ImgLogNew.stringValue, context);
    }

    @Override // p648v7.N1vNRFSd
    public void eszJ2B0a(Object obj, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        p648v7.LNd998w lNd998w = obj instanceof p648v7.LNd998w ? (p648v7.LNd998w) obj : null;
        if (lNd998w != null) {
            PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
            n1vNRFSd.hykDcAq(lNd998w.ivfTYNl());
            n1vNRFSd.vBYu1(lNd998w.osx7Pl0E());
            n1vNRFSd.pfHToxF(lNd998w.zDWsfFRp());
            n1vNRFSd.pIeOLUO0("Downloading image in backgroud : " + lNd998w.aXYSYCVY());
            n1vNRFSd.cNOKsX("Downloading image as gif : " + lNd998w.eszJ2B0a());
            n1vNRFSd.aB0u11(lNd998w.eLbhX59K() ? 1 : 0);
            PI2oT3rO.qLLw0g(n1vNRFSd, "GlideError", context);
        }
    }
}
