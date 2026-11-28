package net.one97.storefront.network;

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
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.TimeUtils;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.StringResponseModel;
import net.one97.storefront.utils.NetworkManagerUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SFNetworkService {

    /* JADX INFO: compiled from: Obfuscated */
    public interface Callback<T> {
        void onError();

        void onSuccess();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface IResponseListener {
        void onError(VolleyError volleyError);

        void onSuccess(String str, JsonObject jsonObject);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Method {
        public static final int DELETE = 3;
        public static final int DEPRECATED_GET_OR_POST = -1;
        public static final int GET = 0;
        public static final int HEAD = 4;
        public static final int OPTIONS = 5;
        public static final int PATCH = 7;
        public static final int POST = 1;
        public static final int PUT = 2;
        public static final int TRACE = 6;

        private Method() {
        }
    }

    private CJRCommonNetworkCall.MethodType getMethod(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? CJRCommonNetworkCall.MethodType.GET : CJRCommonNetworkCall.MethodType.POST;
        }
        return CJRCommonNetworkCall.MethodType.GET;
    }

    private NetworkResponse getNetworkResponse(com.paytm.network.model.NetworkResponse networkResponse) {
        if (networkResponse != null) {
            return new NetworkResponse(networkResponse.statusCode, networkResponse.data, networkResponse.headers, networkResponse.notModified, networkResponse.networkTimeMs);
        }
        return null;
    }

    private VolleyError getVolleyError(NetworkCustomError networkCustomError) {
        if (networkCustomError != null) {
            return new VolleyError(getNetworkResponse(networkCustomError.networkResponse));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleErrorResponse(IResponseListener iResponseListener, NetworkCustomError networkCustomError) {
        if (iResponseListener != null) {
            iResponseListener.onError(getVolleyError(networkCustomError));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSuccessResponse(StringResponseModel stringResponseModel, IResponseListener iResponseListener) {
        Map<String, String> map;
        com.paytm.network.model.NetworkResponse networkResponse = stringResponseModel.getNetworkResponse();
        if (networkResponse != null && (map = networkResponse.headers) != null && map.containsKey("date")) {
            TimeUtils.setServerTime(networkResponse.headers.get("date"));
        }
        if (iResponseListener != null) {
            iResponseListener.onSuccess(stringResponseModel.getRawResponse(), new JsonObject());
        }
    }

    public void fetch(Context context, String str, int i10, String str2, Map<String, String> map, final IResponseListener iResponseListener) {
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        String sSOToken = communicationListener != null ? communicationListener.getSSOToken(context) : "";
        String userId = communicationListener != null ? communicationListener.getUserId(context) : "";
        if (!TextUtils.isEmpty(sSOToken) && i10 == 0) {
            if (map == null) {
                map = new HashMap<>();
            }
            map.put("user_id", userId);
        }
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = NetworkManagerUtil.getNetworkBuilder().setContext(context).setVerticalId(CJRCommonNetworkCall.VerticalId.MALL).setType(getMethod(i10)).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName(context.getClass().getSimpleName()).setUrl(str).setModel(new StringResponseModel()).setRequestBody(str2).setRequestHeaders(map).setPaytmCommonApiListener(new PaytmCommonApiListener() { // from class: net.one97.storefront.network.SFNetworkService.1
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i11, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                SFNetworkService.this.handleErrorResponse(iResponseListener, networkCustomError);
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                if (iJRPaytmDataModel instanceof StringResponseModel) {
                    SFNetworkService.this.handleSuccessResponse((StringResponseModel) iJRPaytmDataModel, iResponseListener);
                }
            }
        }).build();
        cJRCommonNetworkCallBuild.setDefaultParamsNeeded(false);
        cJRCommonNetworkCallBuild.performNetworkRequest();
    }
}
