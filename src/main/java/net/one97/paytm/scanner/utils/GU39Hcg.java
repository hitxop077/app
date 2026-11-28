package net.one97.paytm.scanner.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.activity.PaySendActivityV2;
import net.one97.paytm.scannpay.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class GU39Hcg {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String aXYSYCVY(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -250353122:
                if (str.equals("PAYTM_DIGITAL_CREDIT")) {
                    return context.getString(R.string.wallet_p2m_rating_postpaid);
                }
                return null;
            case 84238:
                if (str.equals("UPI")) {
                    return context.getString(R.string.wallet_p2m_rating_upi);
                }
                return null;
            case 100545:
                if (str.equals(ScanNPayPaymentsConstants.EMI)) {
                    return context.getString(R.string.wallet_p2m_rating_emi);
                }
                return null;
            case 2462282:
                if (str.equals("PPBL")) {
                    return context.getString(R.string.wallet_p2m_rating_ppbl);
                }
                return null;
            case 378796732:
                if (str.equals("BALANCE")) {
                    return context.getString(R.string.wallet_p2m_rating_wallet);
                }
                return null;
            case 1280945827:
                if (str.equals("DEBIT_CARD")) {
                    return context.getString(R.string.wallet_p2m_rating_dc);
                }
                return null;
            case 1878720662:
                if (str.equals("CREDIT_CARD")) {
                    return context.getString(R.string.wallet_p2m_rating_cc);
                }
                return null;
            case 2134027076:
                if (str.equals("NET_BANKING")) {
                    return context.getString(R.string.wallet_p2m_rating_nb);
                }
                return null;
            default:
                return null;
        }
    }

    public final boolean eLbhX59K(String qrString) {
        Intrinsics.checkNotNullParameter(qrString, "qrString");
        if (qrString.length() == 0) {
            return false;
        }
        if (p454op.MY3jR.uTIfLNK0(qrString).aXYSYCVY() == 1) {
            return true;
        }
        return HicDZW.eszJ2B0a.eszJ2B0a(p454op.AAnYcst.eLbhX59K(), Ec.MY3jR.eszJ2B0a().getIntegerFromGTM(ScanPayGtmKeys.KEY_NEW_PAYTM_QR_ROLLOUT_ENABLED, -1)) && p454op.MY3jR.n84TFkA9(Uri.parse(qrString).getQueryParameter("pa"));
    }

    public final Intent eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LksRT6 lksRT6 = LksRT6.eszJ2B0a;
        lksRT6.eszJ2B0a("PAYSENDACTIVITYV2_TRACE");
        lksRT6.eszJ2B0a("SCANNER_TRACE");
        return new Intent(context, (Class<?>) PaySendActivityV2.class);
    }

    public final void zDWsfFRp(Context context, String result) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(result, "result");
        String stringFromGTM = p454op.AAnYcst.zDWsfFRp().getStringFromGTM(ScanPayGtmKeys.KEY_MT_EDCPOS_AID, "acc9f3a784734bb2aafddc4c0b00a379");
        String stringFromGTM2 = p454op.AAnYcst.zDWsfFRp().getStringFromGTM(ScanPayGtmKeys.KEY_MT_EDCPOS_STATIC_URL, "https://staticpg.paytm.in/edc-reward-qr/");
        Uri uri = Uri.parse(result);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        Bundle bundle = new Bundle();
        bundle.putString(p497q7.SFMiYa.EDC_ACQUIRMENT_ID, uri.getQueryParameter(p497q7.SFMiYa.EDC_ACQUIRMENT_ID));
        bundle.putString(p497q7.SFMiYa.EDC_TID, uri.getQueryParameter(p497q7.SFMiYa.EDC_TID));
        bundle.putString("mid", uri.getQueryParameter("mid"));
        bundle.putString("dsn", uri.getQueryParameter("dsn"));
        bundle.putBoolean("showTitleBar", false);
        bundle.putBoolean("showBackButton", false);
        p454op.AAnYcst.zDWsfFRp().launchH5Page(context, stringFromGTM, stringFromGTM2, bundle);
    }
}
