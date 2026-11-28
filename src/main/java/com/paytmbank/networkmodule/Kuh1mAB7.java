package com.paytmbank.networkmodule;

import android.content.Context;
import android.text.TextUtils;
import com.android.volley.toolbox.HttpClientStack;
import com.google.gson.Gson;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.networkmodule.utils.PBNetworkGzipUtils;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class Kuh1mAB7 {
    public static String aXYSYCVY(PBNetworkResponse pBNetworkResponse) {
        if (pBNetworkResponse == null || pBNetworkResponse.data == null) {
            return null;
        }
        Map<String, String> map = pBNetworkResponse.headers;
        String str = map != null ? map.get("Content-Encoding") : null;
        try {
            if (TextUtils.isEmpty(str)) {
                return new String(pBNetworkResponse.data);
            }
            if (str.equals("gzip")) {
                return PBNetworkGzipUtils.convertString(PBNetworkGzipUtils.convertReader(pBNetworkResponse.data));
            }
            if (!str.equals("br")) {
                return new String(pBNetworkResponse.data);
            }
            InputStreamReader inputStreamReaderEszJ2B0a = BcXKTU.eszJ2B0a(pBNetworkResponse.data);
            Objects.requireNonNull(inputStreamReaderEszJ2B0a);
            return BcXKTU.aXYSYCVY(inputStreamReaderEszJ2B0a);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static boolean eLbhX59K(PBCommonNetworkCall.MethodType methodType) {
        return methodType.name().equals("POST") || methodType.name().equals("PUT") || methodType.name().equals("DELETE") || methodType.name().equals(HttpClientStack.HttpPatch.METHOD_NAME);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0049 A[PHI: r2
  0x0049: PHI (r2v1 int) = (r2v0 int), (r2v0 int), (r2v0 int), (r2v10 int) binds: [B:3:0x0005, B:4:0x0007, B:6:0x000d, B:14:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    public static PBNetworkDataModel eszJ2B0a(Context context, String str, PBNetworkDataModel pBNetworkDataModel, PBNetworkDataModel pBNetworkDataModel2) {
        int i10;
        String str2;
        String message;
        PBNetworkDataModel response = pBNetworkDataModel2;
        int i11 = -1;
        boolean z10 = true;
        if (response == null || pBNetworkDataModel == null || pBNetworkDataModel.getNetworkResponse() == null) {
            i10 = i11;
            str2 = null;
        } else {
            Gson gson = new Gson();
            try {
                String strAXYSYCVY = aXYSYCVY(pBNetworkDataModel.getNetworkResponse());
                i11 = pBNetworkDataModel.getNetworkResponse().statusCode;
                if ((i11 < 200 || i11 >= 300) && i11 != 304) {
                    i10 = i11;
                    str2 = null;
                } else {
                    response.setNetworkResponse(pBNetworkDataModel.getNetworkResponse());
                    response = response.parseResponse(strAXYSYCVY, gson);
                    response.setNetworkResponse(pBNetworkDataModel.getNetworkResponse());
                    message = "SUCCESS";
                    z10 = false;
                    str2 = message;
                    i10 = i11;
                }
            } catch (Exception e10) {
                e10.getMessage();
                message = e10.getMessage();
            }
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("source_vertical_name", "INCORRECT_MODEL_RESPONSE_DELIVERY");
        StringBuilder sb2 = new StringBuilder("Cache-");
        String simpleName = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        sb2.append(pBNetworkDataModel != null ? pBNetworkDataModel.getClass().getSimpleName() : p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL);
        sb2.append("|Req-");
        if (response != null) {
            simpleName = response.getClass().getSimpleName();
        }
        sb2.append(simpleName);
        PBNetworkModule.getErrorListner().onApiError(context, i10, str, "", str2, -1L, null, map, null, null, sb2.toString(), null);
        if (z10) {
            return null;
        }
        return response;
    }
}
