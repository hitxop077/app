package net.one97.storefront.repositories;

import android.content.Context;
import android.text.TextUtils;
import com.android.volley.NetworkResponse;
import com.android.volley.VolleyError;
import com.google.gson.JsonObject;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.TimeUtils;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.StringResponseModel;
import net.one97.storefront.network.SFNetworkService;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.NetworkManagerUtil;
import net.one97.storefront.utils.UrlUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJX\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\"\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0011j\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\u00122\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u001a\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u001a\u0010\u0016\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\t2\u0006\u0010 \u001a\u00020\tH\u0002¨\u0006!"}, d2 = {"Lnet/one97/storefront/repositories/SFTabbed1Repository;", "", "<init>", "()V", "getGridResponse", "", "context", "Landroid/content/Context;", "url", "", "responseListener", "Lnet/one97/storefront/network/SFNetworkService$IResponseListener;", "fetch", "method", "", ScanNPayPaymentsConstants.BODY, "headers", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "handleSuccessResponse", "response", "Lnet/one97/storefront/modal/StringResponseModel;", "handleErrorResponse", "networkCustomError", "Lcom/paytm/network/model/NetworkCustomError;", "getVolleyError", "Lcom/android/volley/VolleyError;", "getNetworkResponse", "Lcom/android/volley/NetworkResponse;", "networkResponse", "Lcom/paytm/network/model/NetworkResponse;", "getREBody", "currentPage", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFTabbed1Repository {
    public static final int $stable = 0;

    private final NetworkResponse getNetworkResponse(com.paytm.network.model.NetworkResponse networkResponse) {
        if (networkResponse != null) {
            return new NetworkResponse(networkResponse.statusCode, networkResponse.data, networkResponse.headers, networkResponse.notModified, networkResponse.networkTimeMs);
        }
        return null;
    }

    private final String getREBody(String currentPage) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        String userId = SFArtifact.getInstance().getCommunicationListener().getUserId(SFArtifact.getInstance().getContext());
        if (userId != null) {
            try {
                jSONObject2.put("user_id", userId);
            } catch (JSONException e10) {
                LogUtils.printStackTrace(e10);
            }
        }
        jSONObject2.put("pincode", "");
        try {
            jSONObject3.put("ga_id", SFArtifact.getInstance().getCommunicationListener().getGAId(SFArtifact.getInstance().getContext()));
        } catch (JSONException e11) {
            LogUtils.printStackTrace(e11);
        }
        try {
            jSONObject4.put("name", SFArtifact.getInstance().getCommunicationListener().getAppName());
        } catch (JSONException e12) {
            LogUtils.printStackTrace(e12);
        }
        try {
            jSONObject5.put(GAUtil.ITEM_COUNT, "");
            jSONObject5.put("current_page", currentPage);
            jSONObject5.put("id", "");
        } catch (JSONException e13) {
            LogUtils.printStackTrace(e13);
        }
        try {
            jSONObject.put(PaytmDbTables$ContactLogColumns.USER, jSONObject2);
            jSONObject.put(SFMiYa.COUNTLY_KEY_DEVICE, jSONObject3);
            jSONObject.put("channel", jSONObject4);
            jSONObject.put("custom", jSONObject5);
        } catch (JSONException e14) {
            LogUtils.printStackTrace(e14);
        }
        return jSONObject.toString();
    }

    private final VolleyError getVolleyError(NetworkCustomError networkCustomError) {
        if (networkCustomError != null) {
            return new VolleyError(getNetworkResponse(networkCustomError.networkResponse));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleErrorResponse(SFNetworkService.IResponseListener responseListener, NetworkCustomError networkCustomError) {
        if (responseListener != null) {
            responseListener.onError(getVolleyError(networkCustomError));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSuccessResponse(StringResponseModel response, SFNetworkService.IResponseListener responseListener) {
        Map<String, String> map;
        com.paytm.network.model.NetworkResponse networkResponse = response.getNetworkResponse();
        if (networkResponse != null && (map = networkResponse.headers) != null && map.containsKey("date")) {
            TimeUtils.setServerTime(networkResponse.headers.get("date"));
        }
        if (responseListener != null) {
            responseListener.onSuccess(response.getRawResponse(), new JsonObject());
        }
    }

    public final void fetch(Context context, String url, int method, String body, HashMap<String, String> headers, final SFNetworkService.IResponseListener responseListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headers, "headers");
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        String sSOToken = communicationListener != null ? communicationListener.getSSOToken(context) : "";
        String userId = communicationListener != null ? communicationListener.getUserId(context) : "";
        if (!TextUtils.isEmpty(sSOToken) && method == 0) {
            headers.put("user_id", userId);
        }
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = NetworkManagerUtil.getNetworkBuilder().setContext(context).setVerticalId(CJRCommonNetworkCall.VerticalId.MALL).setType(CJRCommonNetworkCall.MethodType.POST).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName(context.getClass().getSimpleName()).setUrl(url).setModel(new StringResponseModel()).setRequestBody(body).setRequestHeaders(headers).setPaytmCommonApiListener(new PaytmCommonApiListener() { // from class: net.one97.storefront.repositories.SFTabbed1Repository$fetch$networkCall$1
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
                Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
                Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
                this.this$0.handleErrorResponse(responseListener, networkCustomError);
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel ijrPaytmDataModel) {
                Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
                if (ijrPaytmDataModel instanceof StringResponseModel) {
                    this.this$0.handleSuccessResponse((StringResponseModel) ijrPaytmDataModel, responseListener);
                }
            }
        }).build();
        cJRCommonNetworkCallBuild.setDefaultParamsNeeded(false);
        cJRCommonNetworkCallBuild.performNetworkRequest();
    }

    public final void getGridResponse(Context context, String url, SFNetworkService.IResponseListener responseListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap<String, String> map = new HashMap<>();
        map.put("Content-Type", "application/json");
        String strAppendQueryParameter = UrlUtils.appendQueryParameter(url, "user_id", SFArtifact.getInstance().getCommunicationListener().getUserId(context));
        String queryParameter = UrlUtils.getQueryParameter(strAppendQueryParameter, "current_page");
        String string = new JsonObject().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Intrinsics.checkNotNull(strAppendQueryParameter);
        if (StringsKt.contains$default((CharSequence) strAppendQueryParameter, (CharSequence) "api_type=re", false, 2, (Object) null)) {
            Intrinsics.checkNotNull(queryParameter);
            getREBody(queryParameter);
            string = getREBody(queryParameter);
            Intrinsics.checkNotNull(string);
        }
        fetch(context, strAppendQueryParameter, 1, string, map, responseListener);
    }
}
