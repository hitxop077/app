package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.networkmodule.utils.PBNetworkGzipUtils;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import java.io.Reader;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LiQxZ8 {
    public static final LiQxZ8 eszJ2B0a = new LiQxZ8();

    public final void aXYSYCVY(Activity activity, String str, Bundle bundle, Exception exc, boolean z10, boolean z11) {
        if (activity == null || activity.isFinishing() || !(exc instanceof PBNetworkCustomError)) {
            return;
        }
        DI9ngyW1.eszJ2B0a.eszJ2B0a();
        PassbookHelper.getImplListener().showSessionTimeoutAlert(activity, activity.getClass().getName(), bundle, (PBNetworkCustomError) exc, z10, z11);
    }

    public final void eLbhX59K(Activity activity, Throwable th2, String str) {
        PBNetworkCustomError pBNetworkCustomError;
        if (activity == null || activity.isFinishing() || (pBNetworkCustomError = (PBNetworkCustomError) th2) == null) {
            return;
        }
        pBNetworkCustomError.getAlertMessage();
        if (pBNetworkCustomError.getStatusCode() != -1 && (pBNetworkCustomError.getStatusCode() == 404 || pBNetworkCustomError.getStatusCode() == 400 || pBNetworkCustomError.getStatusCode() == 503)) {
            eszJ2B0a(activity, pBNetworkCustomError);
            return;
        }
        if (pBNetworkCustomError.getStatusCode() != -1 && (pBNetworkCustomError.getStatusCode() == 410 || pBNetworkCustomError.getStatusCode() == 401 || pBNetworkCustomError.getStatusCode() == 403)) {
            aXYSYCVY(activity, str, null, pBNetworkCustomError, false, true);
            return;
        }
        if (pBNetworkCustomError.getStatusCode() == -1 || PassbookHelper.getImplListener().checkErrorCodeFromCommonUtility(activity, pBNetworkCustomError)) {
            PBNetworkCustomError.ErrorType errorType = pBNetworkCustomError.mErrorType;
            if (errorType == null || TextUtils.isEmpty(errorType.name()) || !StringsKt.equals(pBNetworkCustomError.mErrorType.name(), "NoConnectionError", true)) {
                p497q7.Lx1jI.vX83xAS8(activity, pBNetworkCustomError.getAlertTitle(), pBNetworkCustomError.getAlertMessage());
                return;
            }
            String string = activity.getResources().getString(KOcix7AQ.wallet_passbook_network_error_message);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            p497q7.Lx1jI.vX83xAS8(activity, activity.getResources().getString(KOcix7AQ.wallet_passbook_network_error_heading), string);
            return;
        }
        if (pBNetworkCustomError.getStatusCode() != -1) {
            p497q7.Lx1jI.dalcauvV(activity, pBNetworkCustomError.getUrl(), String.valueOf(pBNetworkCustomError.getStatusCode()));
            return;
        }
        p497q7.Lx1jI.vX83xAS8(activity, activity.getResources().getString(KOcix7AQ.wallet_passbook_network_error_heading), activity.getResources().getString(KOcix7AQ.wallet_passbook_network_error_message) + " " + pBNetworkCustomError.getUrl());
    }

    public final void eszJ2B0a(Activity activity, PBNetworkCustomError pBNetworkCustomError) {
        try {
            if (activity.isFinishing()) {
                return;
            }
            if (pBNetworkCustomError.getStatusCode() == 404 || pBNetworkCustomError.getStatusCode() == 400 || pBNetworkCustomError.getStatusCode() == 503) {
                String string = activity.getResources().getString(KOcix7AQ.wallet_passbook_message_400);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = activity.getResources().getString(KOcix7AQ.wallet_passbook_title_400);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                p497q7.Lx1jI.vX83xAS8(activity, string2, string);
            }
        } catch (Exception unused) {
        }
    }

    public final boolean zDWsfFRp(Context context, PBNetworkCustomError networkCustomError) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
        PBNetworkResponse pBNetworkResponse = networkCustomError.networkResponse;
        if (pBNetworkResponse == null) {
            pBNetworkResponse = null;
        }
        String str = "";
        if (pBNetworkResponse != null) {
            int i10 = pBNetworkResponse.statusCode;
            if (i10 == 401 || i10 == 403 || i10 == 410) {
                return false;
            }
            String str2 = pBNetworkResponse.headers.get("Content-Encoding");
            if (str2 == null) {
                str2 = "";
            }
            if (pBNetworkResponse.data != null) {
                if (Intrinsics.areEqual(str2, "gzip")) {
                    Reader readerConvertReader = PBNetworkGzipUtils.convertReader(pBNetworkResponse.data);
                    if (readerConvertReader != null) {
                        str = PBNetworkGzipUtils.convertString(readerConvertReader);
                    }
                } else {
                    byte[] data = pBNetworkResponse.data;
                    Intrinsics.checkNotNullExpressionValue(data, "data");
                    str = new String(data, Charsets.UTF_8);
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("errorMessage")) {
                    String string = jSONObject.getString("errorMessage");
                    if (!TextUtils.isEmpty(string)) {
                        p497q7.Lx1jI.iu8f9oI(context, context.getString(KOcix7AQ.wallet_passbook_error), string);
                        return true;
                    }
                } else if (jSONObject.has("message")) {
                    String string2 = jSONObject.getString("message");
                    if (!TextUtils.isEmpty(string2)) {
                        p497q7.Lx1jI.iu8f9oI(context, context.getString(KOcix7AQ.wallet_passbook_error), string2);
                        return true;
                    }
                }
            } catch (JSONException unused) {
            }
        }
        p497q7.Lx1jI.iu8f9oI(context, context.getString(KOcix7AQ.wallet_passbook_error), context.getString(KOcix7AQ.wallet_passbook_some_went_wrong));
        return false;
    }
}
