package com.paytm.network;

import android.content.Context;
import com.paytm.network.model.ConnectionMatrices;
import com.paytm.network.model.NetworkResponse;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface NetworkModuleErrorInterface {
    void onApiError(Context context, int i10, String str, String str2, String str3, long j10, CJRCommonNetworkCall.UserFacing userFacing, HashMap<String, String> map, String str4, ConnectionMatrices connectionMatrices, String str5, Map<String, String> map2);

    void onApiError(Context context, int i10, String str, String str2, String str3, long j10, CJRCommonNetworkCall.UserFacing userFacing, HashMap<String, String> map, String str4, ConnectionMatrices connectionMatrices, Map<String, String> map2);

    void onApiSuccess(Context context, int i10, String str, String str2, long j10, NetworkResponse networkResponse, CJRCommonNetworkCall.UserFacing userFacing, HashMap<String, String> map, String str3, ConnectionMatrices connectionMatrices, double d10, Map<String, String> map2);

    @Deprecated
    void onError(Context context, int i10, String str, String str2, String str3, long j10, CJRCommonNetworkCall.UserFacing userFacing, HashMap<String, String> map, CJRCommonNetworkCall.VerticalId verticalId, ConnectionMatrices connectionMatrices, String str4, Map<String, String> map2);

    @Deprecated
    void onError(Context context, int i10, String str, String str2, String str3, long j10, CJRCommonNetworkCall.UserFacing userFacing, HashMap<String, String> map, CJRCommonNetworkCall.VerticalId verticalId, ConnectionMatrices connectionMatrices, Map<String, String> map2);

    void onLowInternet(String str, String str2, String str3);

    @Deprecated
    void onSuccess(Context context, int i10, String str, String str2, long j10, NetworkResponse networkResponse, CJRCommonNetworkCall.UserFacing userFacing, HashMap<String, String> map, CJRCommonNetworkCall.VerticalId verticalId, ConnectionMatrices connectionMatrices, double d10, Map<String, String> map2);

    default void onSseEvent(Context context, String str, int i10, long j10, String str2, HashMap<String, String> map, String str3, Map<String, String> map2) {
    }
}
