package com.paytmbank.networkmodule;

import android.content.Context;
import com.paytmbank.networkmodule.model.PBNetworkConnectionMatrices;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface PBNetworkModuleErrorInterface {
    void onApiError(Context context, int i10, String str, String str2, String str3, long j10, PBCommonNetworkCall.UserFacing userFacing, HashMap<String, String> map, String str4, PBNetworkConnectionMatrices pBNetworkConnectionMatrices, String str5, Map<String, String> map2);

    void onApiError(Context context, int i10, String str, String str2, String str3, long j10, PBCommonNetworkCall.UserFacing userFacing, HashMap<String, String> map, String str4, PBNetworkConnectionMatrices pBNetworkConnectionMatrices, Map<String, String> map2);

    void onApiSuccess(Context context, int i10, String str, String str2, long j10, PBNetworkResponse pBNetworkResponse, PBCommonNetworkCall.UserFacing userFacing, HashMap<String, String> map, String str3, PBNetworkConnectionMatrices pBNetworkConnectionMatrices, double d10, Map<String, String> map2);

    @Deprecated
    void onError(Context context, int i10, String str, String str2, String str3, long j10, PBCommonNetworkCall.UserFacing userFacing, HashMap<String, String> map, PBCommonNetworkCall.VerticalId verticalId, PBNetworkConnectionMatrices pBNetworkConnectionMatrices, String str4, Map<String, String> map2);

    @Deprecated
    void onError(Context context, int i10, String str, String str2, String str3, long j10, PBCommonNetworkCall.UserFacing userFacing, HashMap<String, String> map, PBCommonNetworkCall.VerticalId verticalId, PBNetworkConnectionMatrices pBNetworkConnectionMatrices, Map<String, String> map2);

    void onLowInternet(String str, String str2, String str3);

    @Deprecated
    void onSuccess(Context context, int i10, String str, String str2, long j10, PBNetworkResponse pBNetworkResponse, PBCommonNetworkCall.UserFacing userFacing, HashMap<String, String> map, PBCommonNetworkCall.VerticalId verticalId, PBNetworkConnectionMatrices pBNetworkConnectionMatrices, double d10, Map<String, String> map2);
}
