package net.one97.paytm.scanner.QRHandler;

import android.content.Context;
import android.net.Uri;
import com.google.zxing.VI3TfJlk;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.controller.RiskInformationController;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 {
    public final Ec.AAnYcst aXYSYCVY;
    public final Context eszJ2B0a;

    public RFQ3AA8(Context mContext, Ec.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.eszJ2B0a = mContext;
        this.aXYSYCVY = aAnYcst;
    }

    public final XbU7b eszJ2B0a(String str, boolean z10, String str2, String str3) {
        int iQ1ORKN;
        if (str == null || (iQ1ORKN = p454op.MY3jR.q1ORKN(str, str3)) == -1) {
            return null;
        }
        Ec.AAnYcst aAnYcst = this.aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.sendGTMOpenScreenWithDeviceInfo(this.eszJ2B0a, "/wallet/pay-send/scan-code", SFMiYa.URL_TYPE_SCAN);
        }
        if (iQ1ORKN != 1) {
            if (iQ1ORKN == 4) {
                return new XbU7b.W7Cnq5(str);
            }
            if (iQ1ORKN == 10) {
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter("recipient");
                String queryParameter2 = uri.getQueryParameter("source");
                if (str2 == null) {
                    str2 = queryParameter2;
                }
                return (!Lx1jI.eGN7m5(this.eszJ2B0a) || queryParameter == null) ? new XbU7b.N1vNRFSd(str) : new XbU7b.LNd998w(queryParameter, false, str2);
            }
            if (iQ1ORKN == 6) {
                return new XbU7b.C1967XbU7b(str, new VI3TfJlk(str, null, null, com.google.zxing.MY3jR.QR_CODE));
            }
            if (iQ1ORKN == 7) {
                return new XbU7b.AAnYcst(str);
            }
            RiskInformationController.aXYSYCVY().ivfTYNl().setMode(SFMiYa.DYANMIC_CODE);
            RiskInformationController.aXYSYCVY().ivfTYNl().setRequestType("QR dynamic");
            return Lx1jI.eGN7m5(this.eszJ2B0a) ? new XbU7b.LNd998w(str, false, str2) : new XbU7b.N1vNRFSd(str);
        }
        RiskInformationController.aXYSYCVY().ivfTYNl().setMode(SFMiYa.STATIC_CODE);
        RiskInformationController.aXYSYCVY().ivfTYNl().setRequestType("QR Static");
        if (p454op.MY3jR.bsO5Vo(str)) {
            AAnYcst.eszJ2B0a.rJCQt16("deeplink - " + str, z10);
        } else if (Lx1jI.jcL6PiUV(str)) {
            AAnYcst.eszJ2B0a.rJCQt16("paytm url -" + str, z10);
        } else if (Lx1jI.yFlnvGrD(str)) {
            AAnYcst.eszJ2B0a.rJCQt16("url - " + str, z10);
        } else {
            AAnYcst.eszJ2B0a.rJCQt16("text - " + str, z10);
        }
        if (!Lx1jI.xtQACAHT(str)) {
            return new XbU7b.MY3jR(str);
        }
        Mm.LNd998w lNd998wUTIfLNK0 = p454op.MY3jR.uTIfLNK0(str);
        Intrinsics.checkNotNull(lNd998wUTIfLNK0);
        return new XbU7b.RFQ3AA8(lNd998wUTIfLNK0);
    }
}
