package Zj;

import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import java.util.Map;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public static final void aXYSYCVY(PaytmActivity paytmActivity, RFQ3AA8 upiDeBCallback, boolean z10, boolean z11, String str, String str2, String str3, String str4, String pspID, String accRefId) {
        Intrinsics.checkNotNullParameter(upiDeBCallback, "upiDeBCallback");
        Intrinsics.checkNotNullParameter(pspID, "pspID");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        zDWsfFRp(paytmActivity, upiDeBCallback, z10, z11, str, str2, str3, str4, pspID, accRefId, null, RedirectTrail.MAX_SERIALIZED_LEN, null);
    }

    public static /* synthetic */ boolean dUI84(LNd998w lNd998w, CJRCommonNetworkCall.VerticalId verticalId, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        if ((i10 & 8) != 0) {
            str3 = "";
        }
        return lNd998w.osx7Pl0E(verticalId, str, str2, str3);
    }

    public static final void eLbhX59K(PaytmActivity paytmActivity, RFQ3AA8 upiDeBCallback, boolean z10, boolean z11, String str, String str2, String str3, String str4, String pspID, String accRefId, String str5) {
        Intrinsics.checkNotNullParameter(upiDeBCallback, "upiDeBCallback");
        Intrinsics.checkNotNullParameter(pspID, "pspID");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E != null) {
            rfq3aa8Osx7Pl0E.jdF33N(paytmActivity, upiDeBCallback, Boolean.valueOf(z10), Boolean.valueOf(z11), str, str2, str3, str4, pspID, str5);
        }
    }

    public static final void eszJ2B0a(PaytmActivity paytmActivity, RFQ3AA8 upiDeBCallback, boolean z10, boolean z11, String str, String str2, String str3, String str4, String pspID) {
        Intrinsics.checkNotNullParameter(upiDeBCallback, "upiDeBCallback");
        Intrinsics.checkNotNullParameter(pspID, "pspID");
        zDWsfFRp(paytmActivity, upiDeBCallback, z10, z11, str, str2, str3, str4, pspID, null, null, 1536, null);
    }

    public static /* synthetic */ void zDWsfFRp(PaytmActivity paytmActivity, RFQ3AA8 rfq3aa8, boolean z10, boolean z11, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, Object obj) {
        if ((i10 & 256) != 0) {
            str5 = "";
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str6 = "";
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str7 = null;
        }
        eLbhX59K(paytmActivity, rfq3aa8, z10, z11, str, str2, str3, str4, str5, str6, str7);
    }

    public final Boolean ivfTYNl(String psp, String str, String str2) {
        Intrinsics.checkNotNullParameter(psp, "psp");
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E != null) {
            return Boolean.valueOf(rfq3aa8Osx7Pl0E.eTQUrp(psp, str, str2));
        }
        return null;
    }

    public final Map oZ7qYn(List pspList, String str, String str2) {
        Intrinsics.checkNotNullParameter(pspList, "pspList");
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E != null) {
            return rfq3aa8Osx7Pl0E.q1ORKN(pspList, str, str2);
        }
        return null;
    }

    public final boolean osx7Pl0E(CJRCommonNetworkCall.VerticalId verticalName, String psp, String str, String str2) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(psp, "psp");
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E != null) {
            return rfq3aa8Osx7Pl0E.eTQUrp(psp, str, str2);
        }
        return false;
    }
}
