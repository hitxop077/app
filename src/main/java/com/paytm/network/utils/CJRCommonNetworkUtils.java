package com.paytm.network.utils;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.android.volley.toolbox.HttpClientStack;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.HttpStatusCodes;
import com.paytm.network.activity.AJRCommonNetworkDialogActivity;
import com.paytm.network.model.Header;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkResponse;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class CJRCommonNetworkUtils {
    public static String FLOW_NAME_INCORRECT_DATA_MODEL = "INCORRECT_MODEL_RESPONSE_DELIVERY";
    public static String TAG = "CJRCommonNetworkUtils";

    public static HashMap<String, String> decodeQueryParamMap(Map<String, String> map) {
        HashMap<String, String> map2 = new HashMap<>();
        if (map != null) {
            for (String str : map.keySet()) {
                map2.put(str, map.get(str));
            }
        }
        return map2;
    }

    public static void displayDialog(Context context, String str, boolean z10, String str2, String str3, String str4, String str5, String str6, String str7, boolean z11, String str8) {
        if (context == null || TextUtils.isEmpty(str2)) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) AJRCommonNetworkDialogActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("alert_title", str);
        intent.putExtra("alert_message", str2);
        intent.putExtra("vertical_error_code", str5);
        intent.putExtra("vertical_email_id", str6);
        intent.putExtra("vertical_url", str7);
        intent.putExtra("dde_found", z11);
        if (TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        intent.putExtra("positive-button-text", str3);
        if (TextUtils.isEmpty(str4)) {
            str4 = "";
        }
        intent.putExtra("negative-button-text", str4);
        intent.putExtra("should-display-title", z10);
        intent.putExtra("display_error_content", str8);
        context.startActivity(intent);
    }

    public static String getJsonFromResponse(NetworkResponse networkResponse) {
        String str;
        if (networkResponse == null || networkResponse.data == null) {
            return null;
        }
        Map<String, String> map = networkResponse.headers;
        String str2 = map != null ? map.get("Content-Encoding") : null;
        try {
            if (TextUtils.isEmpty(str2)) {
                str = new String(networkResponse.data);
            } else {
                if (str2.equals("gzip")) {
                    return GzipUtils.convertString(GzipUtils.convertReader(networkResponse.data));
                }
                if (str2.equals("br")) {
                    Reader readerConvertReader = BrotliUtils.convertReader(networkResponse.data);
                    Objects.requireNonNull(readerConvertReader);
                    return BrotliUtils.convertString(readerConvertReader);
                }
                str = new String(networkResponse.data);
            }
            return str;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static List<Header> getNetworkHeaderList(List<com.android.volley.Header> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (com.android.volley.Header header : list) {
            arrayList.add(new Header(header.getName(), header.getValue()));
        }
        return arrayList;
    }

    public static String getVerticalId(CJRCommonNetworkCall.VerticalId verticalId, String str) {
        if (verticalId != null) {
            return verticalId.toString();
        }
        if (str != null) {
            return str;
        }
        return null;
    }

    public static boolean isCachedModelMismatched(IJRPaytmDataModel iJRPaytmDataModel, IJRPaytmDataModel iJRPaytmDataModel2) {
        return (iJRPaytmDataModel == null || iJRPaytmDataModel2 == null || iJRPaytmDataModel.getClass() == iJRPaytmDataModel2.getClass()) ? false : true;
    }

    public static boolean isNonIdempotentMethodType(CJRCommonNetworkCall.MethodType methodType) {
        return methodType.name().equals("POST") || methodType.name().equals("PUT") || methodType.name().equals("DELETE") || methodType.name().equals(HttpClientStack.HttpPatch.METHOD_NAME);
    }

    public static boolean isNonIdempotentRequest(int i10) {
        return i10 == CJRCommonNetworkCall.MethodType.POST.value || i10 == CJRCommonNetworkCall.MethodType.DELETE.value || i10 == CJRCommonNetworkCall.MethodType.PUT.value || i10 == CJRCommonNetworkCall.MethodType.PATCH.value;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d A[PHI: r2
  0x002d: PHI (r2v1 int) = (r2v0 int), (r2v0 int), (r2v0 int), (r2v10 int) binds: [B:3:0x0005, B:4:0x0007, B:6:0x000d, B:11:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    public static IJRPaytmDataModel mapModel(Context context, String str, IJRPaytmDataModel iJRPaytmDataModel, IJRPaytmDataModel iJRPaytmDataModel2) {
        int i10;
        String str2;
        String message;
        IJRPaytmDataModel response = iJRPaytmDataModel2;
        int i11 = -1;
        boolean z10 = true;
        if (response == null || iJRPaytmDataModel == null || iJRPaytmDataModel.getNetworkResponse() == null) {
            i10 = i11;
            str2 = null;
        } else {
            Gson gson = new Gson();
            try {
                String jsonFromResponse = getJsonFromResponse(iJRPaytmDataModel.getNetworkResponse());
                i11 = iJRPaytmDataModel.getNetworkResponse().statusCode;
                if (HttpStatusCodes.isSuccess(i11) || i11 == 304) {
                    response.setNetworkResponse(iJRPaytmDataModel.getNetworkResponse());
                    response = response.parseResponse(jsonFromResponse, gson);
                    response.setNetworkResponse(iJRPaytmDataModel.getNetworkResponse());
                    message = "SUCCESS";
                    z10 = false;
                    str2 = message;
                    i10 = i11;
                } else {
                    i10 = i11;
                    str2 = null;
                }
            } catch (Exception e10) {
                e10.getMessage();
                message = e10.getMessage();
            }
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("source_vertical_name", FLOW_NAME_INCORRECT_DATA_MODEL);
        StringBuilder sb2 = new StringBuilder("Cache-");
        String simpleName = SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        sb2.append(iJRPaytmDataModel != null ? iJRPaytmDataModel.getClass().getSimpleName() : SFMiYa.ORDER_SUMMARY_STATUS_NULL);
        sb2.append("|Req-");
        if (response != null) {
            simpleName = response.getClass().getSimpleName();
        }
        sb2.append(simpleName);
        NetworkModule.getErrorListner().onApiError(context, i10, str, "", str2, -1L, null, map, null, null, sb2.toString(), null);
        if (z10) {
            return null;
        }
        return response;
    }
}
