package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.paymentslimit.helper.PaymentsLimitHelper;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class QcDUa5 {
    public static final QcDUa5 eszJ2B0a = new QcDUa5();

    public static final void eLbhX59K(Activity activity, String str, Bundle bundle, boolean z10, boolean z11) {
        PaymentsLimitHelper.getProvider().signOut(activity, false, null);
        Intent intent = new Intent(activity, PaymentsLimitHelper.getProvider().getAuthActivityClassFromMap());
        if (p497q7.AliKj1I.eszJ2B0a()) {
            intent.setFlags(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
        }
        intent.putExtra("authError", true);
        if (str != null) {
            intent.putExtra(p497q7.SFMiYa.EXTRA_INTENT_SIGN_IN_WITH_STEP_2, true);
            if (bundle != null) {
                intent.putExtra("resultant activity_bundle", bundle);
            }
        }
        intent.putExtra("VERTICAL_NAME", "marketplace");
        if (z10) {
            activity.startActivityForResult(intent, 3);
            return;
        }
        activity.startActivity(intent);
        if (z11) {
            activity.finish();
        }
    }

    public static final void zDWsfFRp(Activity activity, Throwable th2, String str) {
        PBNetworkCustomError pBNetworkCustomError;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing() || (pBNetworkCustomError = (PBNetworkCustomError) th2) == null) {
            return;
        }
        pBNetworkCustomError.getAlertMessage();
        if ((pBNetworkCustomError.getStatusCode() != -1 && pBNetworkCustomError.getStatusCode() == 404) || pBNetworkCustomError.getStatusCode() == 400 || pBNetworkCustomError.getStatusCode() == 503) {
            eszJ2B0a.eszJ2B0a(activity, pBNetworkCustomError);
            return;
        }
        if ((pBNetworkCustomError.getStatusCode() != -1 && pBNetworkCustomError.getStatusCode() == 410) || pBNetworkCustomError.getStatusCode() == 401 || pBNetworkCustomError.getStatusCode() == 403) {
            eszJ2B0a.aXYSYCVY(activity, str, null, pBNetworkCustomError, false, true);
            return;
        }
        if (pBNetworkCustomError.getStatusCode() == -1 || PaymentsLimitHelper.getProvider().checkErrorCodeFromCommonUtility(activity, pBNetworkCustomError)) {
            CJRWalletUtility.INSTANCE.showCustomAlert(activity, pBNetworkCustomError.getAlertTitle(), pBNetworkCustomError.getAlertMessage(), null);
            return;
        }
        if (pBNetworkCustomError.getStatusCode() != -1) {
            String url = pBNetworkCustomError.getUrl();
            int statusCode = pBNetworkCustomError.getStatusCode();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(statusCode);
            p497q7.Lx1jI.dalcauvV(activity, url, sb2.toString());
            return;
        }
        CJRWalletUtility.INSTANCE.showCustomAlert(activity, activity.getResources().getString(KOcix7AQ.network_error_heading), activity.getResources().getString(KOcix7AQ.network_error_message) + " " + pBNetworkCustomError.getUrl(), null);
    }

    public final void aXYSYCVY(final Activity activity, final String str, final Bundle bundle, Exception exc, final boolean z10, final boolean z11) {
        if (activity == null || activity.isFinishing() || !(exc instanceof PBNetworkCustomError)) {
            return;
        }
        String string = TextUtils.isEmpty(null) ? activity.getResources().getString(KOcix7AQ.message_401_410) : null;
        String string2 = TextUtils.isEmpty(null) ? activity.getResources().getString(KOcix7AQ.title_401_410) : null;
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(activity);
        Intrinsics.checkNotNullExpressionValue(strZDWsfFRp, "getSSOToken(...)");
        if (!TextUtils.isEmpty(strZDWsfFRp)) {
            String str2 = "/" + strZDWsfFRp;
            if (!TextUtils.isEmpty(string)) {
                Intrinsics.checkNotNull(string);
                if (StringsKt.contains$default((CharSequence) string, (CharSequence) str2, false, 2, (Object) null)) {
                    string = StringsKt.replace$default(string, str2, "", false, 4, (Object) null);
                }
            }
        }
        String strReplace$default = string;
        String strELbhX59K = p497q7.VVpVRy.eLbhX59K(activity);
        Intrinsics.checkNotNullExpressionValue(strELbhX59K, "getCartID(...)");
        if (!TextUtils.isEmpty(strELbhX59K)) {
            String str3 = "/" + strELbhX59K;
            if (!TextUtils.isEmpty(strReplace$default)) {
                Intrinsics.checkNotNull(strReplace$default);
                if (StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) str3, false, 2, (Object) null)) {
                    strReplace$default = StringsKt.replace$default(strReplace$default, str3, "", false, 4, (Object) null);
                }
            }
        }
        p497q7.AXWzg4r.rtsRj(activity, string2, strReplace$default, new q7.AXWzg4r.U080F() { // from class: com.paytmbank.walletnew.GuNhC3jP
            @Override // q7.AXWzg4r.U080F
            public final void onDialogDismissed() {
                QcDUa5.eLbhX59K(activity, str, bundle, z11, z10);
            }
        });
    }

    public final void eszJ2B0a(Activity activity, PBNetworkCustomError pBNetworkCustomError) {
        try {
            if (activity.isFinishing()) {
                return;
            }
            if (pBNetworkCustomError.getStatusCode() != 404 && pBNetworkCustomError.getStatusCode() != 400 && pBNetworkCustomError.getStatusCode() != 503) {
                return;
            }
            String string = activity.getResources().getString(KOcix7AQ.wallet_message_400);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = activity.getResources().getString(KOcix7AQ.title_400);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            CJRWalletUtility.INSTANCE.showCustomAlert(activity, string2, string);
        } catch (Exception e10) {
            e10.toString();
        }
    }
}
