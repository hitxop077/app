package com.paytm.network.errorlogging;

import Jq.nWf.npHpAFFKC;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.NetworkModuleErrorInterface;
import com.paytm.network.listener.MatricesEventListener;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.ConnectionMatrices;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.NetworkModule;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class ErrorTracer {
    public static final byte DIRECT = 1;
    public static final byte NO_ACTION = 3;
    public static final String TAG = "ErrorTracer";
    public static final byte VIA_ERROR_TRACER = 2;
    public static String errorMsgExtra = null;
    public static final String url = "https://www.google.com";

    public static byte getLoggingType(String str, VolleyError volleyError, String str2) {
        if (url.equals(str)) {
            return (byte) 3;
        }
        return str2.contains("Exception") ? (byte) 2 : (byte) 1;
    }

    public static void onError(final android.content.Context context, final int i10, final String str, final String str2, final String str3, final long j10, final CJRCommonNetworkCall.UserFacing userFacing, final HashMap<String, String> map, final String str4, ConnectionMatrices connectionMatrices, final MatricesEventListener matricesEventListener, final NetworkModuleErrorInterface networkModuleErrorInterface, final Map<String, String> map2) {
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(context).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setUrl(url).setScreenName("Network").setSubVertical(npHpAFFKC.bmyJQKsX).setmEnableHeaderCaching(false).setDefaultParamsNeeded(false).setShouldSkipCache(true).setShouldAddSiteIdInUrl(false).setVerticalId(CJRCommonNetworkCall.VerticalId.NETWORK_INTERNAL).setModel(new ErrorSimpleModel()).setPaytmCommonApiListener(new PaytmCommonApiListener() { // from class: com.paytm.network.errorlogging.ErrorTracer.1
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i11, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                if (networkModuleErrorInterface != null) {
                    networkCustomError.getUrl();
                    if (str4.equals(CJRCommonNetworkCall.VerticalId.ERROR_SDK.toString())) {
                        return;
                    }
                    NetworkModuleErrorInterface errorListner = NetworkModule.getErrorListner();
                    android.content.Context context2 = context;
                    String str5 = str;
                    String str6 = str2;
                    String str7 = str3;
                    long j11 = j10;
                    CJRCommonNetworkCall.UserFacing userFacing2 = userFacing;
                    HashMap<String, String> map3 = map;
                    String str8 = str4;
                    MatricesEventListener matricesEventListener2 = matricesEventListener;
                    errorListner.onApiError(context2, i11, str5, str6, str7, j11, userFacing2, map3, str8, matricesEventListener2 == null ? null : matricesEventListener2.getMatricesObject(), "https://www.google.com|" + ErrorTracer.errorMsgExtra + "|" + i11, map2);
                }
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                if (networkModuleErrorInterface != null) {
                    int i11 = iJRPaytmDataModel.getNetworkResponse().statusCode;
                    if (str4.equals(CJRCommonNetworkCall.VerticalId.ERROR_SDK.toString())) {
                        return;
                    }
                    NetworkModuleErrorInterface errorListner = NetworkModule.getErrorListner();
                    android.content.Context context2 = context;
                    int i12 = i10;
                    String str5 = str;
                    String str6 = str2;
                    String str7 = str3;
                    long j11 = j10;
                    CJRCommonNetworkCall.UserFacing userFacing2 = userFacing;
                    HashMap<String, String> map3 = map;
                    String str8 = str4;
                    MatricesEventListener matricesEventListener2 = matricesEventListener;
                    errorListner.onApiError(context2, i12, str5, str6, str7, j11, userFacing2, map3, str8, matricesEventListener2 == null ? null : matricesEventListener2.getMatricesObject(), "https://www.google.com|" + iJRPaytmDataModel.getNetworkResponse().statusCode, map2);
                }
            }
        }).setTimeOut(30).setShouldSkipCache(true).setRetryCount(0).setType(CJRCommonNetworkCall.MethodType.HEAD).build();
        cJRCommonNetworkCallBuild.setTag(TAG);
        cJRCommonNetworkCallBuild.performNetworkRequest();
    }

    public static void pingAnUrl(String str) {
    }
}
