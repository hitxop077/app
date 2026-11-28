package net.one97.paytm.nativesdk.network.response;

import com.android.volley.VolleyError;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/network/response/NativeSDKApiCallBack;", "", "onResponse", "", "response", "Lcom/paytm/network/model/IJRPaytmDataModel;", "onErrorResponse", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/android/volley/VolleyError;", "errorInfo", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface NativeSDKApiCallBack {
    void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo);

    void onResponse(IJRPaytmDataModel response);
}
