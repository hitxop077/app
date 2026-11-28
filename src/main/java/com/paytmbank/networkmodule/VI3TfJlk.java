package com.paytmbank.networkmodule;

import android.content.Context;
import android.content.res.Resources;
import com.google.gson.Gson;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkError;
import com.paytmbank.networkmodule.model.PBNetworkHeader;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class VI3TfJlk {
    public static final PBNetworkError aXYSYCVY(Context inContext, PBNetworkCustomError error) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(inContext, "inContext");
        Intrinsics.checkNotNullParameter(error, "error");
        PBNetworkError pBNetworkError = new PBNetworkError();
        PBNetworkCustomError.ErrorType errorType = error.mErrorType;
        switch (errorType == null ? -1 : U080F.eszJ2B0a[errorType.ordinal()]) {
            case 1:
                string = inContext.getString(IMpOqqn.error_title_auth_failure);
                string2 = inContext.getString(IMpOqqn.error_msg_auth_failure);
                break;
            case 2:
                string = inContext.getString(IMpOqqn.network_error_heading);
                string2 = inContext.getString(IMpOqqn.network_error_message);
                break;
            case 3:
            case 4:
            case 5:
                string = inContext.getString(IMpOqqn.error_title_inconvenience);
                string2 = inContext.getString(IMpOqqn.error_msg_default);
                break;
            case 6:
                string = inContext.getString(IMpOqqn.error_data_display);
                string2 = inContext.getString(IMpOqqn.parse_error);
                break;
            case 7:
                string = inContext.getString(IMpOqqn.error_title_api_limit_exceeded);
                string2 = inContext.getString(IMpOqqn.error_msg_api_limit_exceeded);
                break;
            case 8:
                string = inContext.getString(IMpOqqn.error_title_invalid_arg);
                string2 = inContext.getString(IMpOqqn.error_msg_invalid_arg);
                break;
            default:
                string = inContext.getString(IMpOqqn.error_title_inconvenience);
                string2 = inContext.getString(IMpOqqn.error_msg_default);
                break;
        }
        int statusCode = error.getStatusCode();
        if (statusCode == 400) {
            string = inContext.getString(IMpOqqn.error_title_inconvenience);
            string2 = inContext.getString(IMpOqqn.error_msg_400);
        } else if (statusCode == 404) {
            string = inContext.getString(IMpOqqn.error_title_inconvenience);
            string2 = inContext.getString(IMpOqqn.error_msg_404);
        } else if (statusCode == 408) {
            string = inContext.getString(IMpOqqn.error_title_inconvenience);
            string2 = inContext.getString(IMpOqqn.error_msg_408);
        } else if (statusCode == 429) {
            string = inContext.getString(IMpOqqn.error_title_inconvenience);
            string2 = inContext.getString(IMpOqqn.error_msg_429);
        } else if (statusCode == 500) {
            string = inContext.getString(IMpOqqn.error_title_inconvenience);
            string2 = inContext.getString(IMpOqqn.error_msg_500);
        } else if (statusCode == 503) {
            string = inContext.getString(IMpOqqn.error_title_inconvenience);
            string2 = inContext.getString(IMpOqqn.error_msg_503);
        }
        pBNetworkError.setTitle(string);
        pBNetworkError.setMessage(string2);
        return pBNetworkError;
    }

    public static PBNetworkCustomError eszJ2B0a(Context context, String str, String str2, PBNetworkCustomError.ErrorType mErrorType, Integer num, QChIE25g qChIE25g, boolean z10, boolean z11) {
        Resources resources;
        Resources resources2;
        Intrinsics.checkNotNullParameter(mErrorType, "mErrorType");
        PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError(str2);
        pBNetworkCustomError.setUrl(str);
        String string = null;
        pBNetworkCustomError.setmAlertTitle((context == null || (resources2 = context.getResources()) == null) ? null : resources2.getString(IMpOqqn.error_dialog_body));
        if (context != null && (resources = context.getResources()) != null) {
            string = resources.getString(IMpOqqn.error_dialog_title);
        }
        pBNetworkCustomError.setAlertMessage(string);
        pBNetworkCustomError.setErrorType(mErrorType);
        pBNetworkCustomError.setRecoverable(z10);
        pBNetworkCustomError.setRequestSent(z11);
        if (num != null) {
            pBNetworkCustomError.setStatusCode(num.intValue());
            if (qChIE25g != null) {
                Gson gson = XbU7b.eszJ2B0a;
                ArrayList arrayList = qChIE25g.ivfTYNl;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    PBNetworkHeader pBNetworkHeader = (PBNetworkHeader) obj;
                    linkedHashMap.put(pBNetworkHeader.getName(), pBNetworkHeader.getValue());
                }
                linkedHashMap.remove("Content-Encoding");
                linkedHashMap.remove("content-encoding");
                ArrayList arrayList2 = new ArrayList();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    arrayList2.add(new PBNetworkHeader((String) entry.getKey(), (String) entry.getValue()));
                }
                pBNetworkCustomError.networkResponse = new PBNetworkResponse(num.intValue(), qChIE25g.eLbhX59K, false, qChIE25g.zDWsfFRp, (Map<String, String>) linkedHashMap, (List<PBNetworkHeader>) arrayList2);
            }
        }
        if (context != null) {
            PBNetworkError pBNetworkErrorAXYSYCVY = aXYSYCVY(context, pBNetworkCustomError);
            pBNetworkCustomError.setmAlertTitle(pBNetworkErrorAXYSYCVY.getTitle());
            pBNetworkCustomError.setAlertMessage(pBNetworkErrorAXYSYCVY.getMessage());
        }
        Objects.toString(pBNetworkCustomError.getErrorType());
        pBNetworkCustomError.getStatusCode();
        Objects.toString(pBNetworkCustomError.networkResponse);
        pBNetworkCustomError.getMessage();
        return pBNetworkCustomError;
    }
}
