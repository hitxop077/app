package com.paytm.network;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.android.volley.NetworkResponse;
import com.android.volley.Response;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomVolleyError;
import com.paytm.network.utils.NetworkModule;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class CJRCommonImageRequest extends CJRCommonNetworkRequest {
    private String TAG;

    public CJRCommonImageRequest(Context context, String str, CJRCommonNetworkCall.MethodType methodType, String str2, Map<String, String> map, Response.Listener<IJRPaytmDataModel> listener, Response.ErrorListener errorListener, IJRPaytmDataModel iJRPaytmDataModel, String str3, boolean z10, boolean z11, boolean z12) {
        super(context, str, methodType, str2, map, listener, errorListener, iJRPaytmDataModel, str3, z10, z11, z12, false, false, null, null, null);
        this.TAG = CJRCommonImageRequest.class.getName();
    }

    @Override // com.paytm.network.CJRCommonNetworkRequest, com.android.volley.Request
    public Response<IJRPaytmDataModel> parseNetworkResponse(NetworkResponse networkResponse) {
        if (!this.cacheHit && this.mApiTime != 0) {
            updateNetworkSpeed(System.currentTimeMillis() - this.mApiTime, networkResponse);
        }
        networkResponse.headers.get("Content-Encoding");
        getMethodName(getMethod());
        Objects.toString(this.mHeaders);
        NetworkModule.getNetworkSpeed();
        int i10 = networkResponse.statusCode;
        NetworkCustomVolleyError networkCustomVolleyError = new NetworkCustomVolleyError("parsing_error", networkResponse);
        String string = this.mContext.getResources().getString(W5.N1vNRFSd.message_error_data_display);
        try {
            if (!TextUtils.isEmpty(((CJRCommonNetworkRequest) this).mUrl)) {
                string = string + "(" + Uri.parse(((CJRCommonNetworkRequest) this).mUrl).buildUpon().clearQuery().toString() + ")";
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        networkCustomVolleyError.setmAlertTitle(this.mContext.getResources().getString(W5.N1vNRFSd.error_data_display));
        networkCustomVolleyError.setAlertMessage(string);
        networkCustomVolleyError.setUrl(((CJRCommonNetworkRequest) this).mUrl);
        networkCustomVolleyError.setUniqueReference(this.uniqueReference);
        if (!HttpStatusCodes.isSuccess(i10) && i10 != 304) {
            return Response.error(networkCustomVolleyError);
        }
        com.paytm.network.model.NetworkResponse response = NetworkModule.getResponse(networkResponse);
        CJRImageNetworkResponse cJRImageNetworkResponse = (CJRImageNetworkResponse) networkResponse;
        response.inputStream = cJRImageNetworkResponse.inputStream;
        response.contentLength = cJRImageNetworkResponse.contentLength;
        this.mDataModel.setNetworkResponse(response);
        if (!this.forceReceiveUiThread) {
            this.mListener.onResponse(this.mDataModel);
        }
        return Response.success(this.mDataModel, null);
    }
}
