package com.paytmbank.networkmodule;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.android.volley.NetworkResponse;
import com.android.volley.Response;
import com.paytmbank.networkmodule.model.PBNetworkCustomVolleyError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class YcaGN extends PBCommonNetworkRequest {
    public YcaGN(Context context, String str, PBCommonNetworkCall.MethodType methodType, String str2, Map map, Response.Listener listener, Response.ErrorListener errorListener, PBNetworkDataModel pBNetworkDataModel, String str3, boolean z10, boolean z11, boolean z12) {
        super(context, str, methodType, str2, map, listener, errorListener, pBNetworkDataModel, str3, z10, z11, z12, false, null);
    }

    @Override // com.paytmbank.networkmodule.PBCommonNetworkRequest, com.android.volley.Request
    public final Response<PBNetworkDataModel> parseNetworkResponse(NetworkResponse networkResponse) {
        if (!this.cacheHit && this.mApiTime != 0) {
            updateNetworkSpeed(System.currentTimeMillis() - this.mApiTime, networkResponse);
        }
        networkResponse.headers.get("Content-Encoding");
        getMethodName(getMethod());
        Objects.toString(this.mHeaders);
        PBNetworkModule.getNetworkSpeed();
        int i10 = networkResponse.statusCode;
        PBNetworkCustomVolleyError pBNetworkCustomVolleyError = new PBNetworkCustomVolleyError("parsing_error", networkResponse);
        String string = this.mContext.getResources().getString(IMpOqqn.message_error_data_display);
        try {
            if (!TextUtils.isEmpty(((PBCommonNetworkRequest) this).mUrl)) {
                string = string + "(" + Uri.parse(((PBCommonNetworkRequest) this).mUrl).buildUpon().clearQuery().toString() + ")";
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        pBNetworkCustomVolleyError.setmAlertTitle(this.mContext.getResources().getString(IMpOqqn.error_data_display));
        pBNetworkCustomVolleyError.setAlertMessage(string);
        pBNetworkCustomVolleyError.setUrl(((PBCommonNetworkRequest) this).mUrl);
        pBNetworkCustomVolleyError.setUniqueReference(this.uniqueReference);
        if ((i10 < 200 || i10 >= 300) && i10 != 304) {
            return Response.error(pBNetworkCustomVolleyError);
        }
        PBNetworkResponse response = PBNetworkModule.getResponse(networkResponse);
        B7egvu b7egvu = (B7egvu) networkResponse;
        response.inputStream = b7egvu.eszJ2B0a;
        response.contentLength = b7egvu.aXYSYCVY;
        this.mDataModel.setNetworkResponse(response);
        if (!this.forceReceiveUiThread) {
            this.mListener.onResponse(this.mDataModel);
        }
        return Response.success(this.mDataModel, null);
    }
}
