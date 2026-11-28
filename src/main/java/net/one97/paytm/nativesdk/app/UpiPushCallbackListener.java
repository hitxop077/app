package net.one97.paytm.nativesdk.app;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.android.volley.NetworkResponse;
import java.util.HashMap;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.common.model.NativePostpaidEligibilityResponse;
import net.one97.paytm.nativesdk.instruments.upipush.model.UpiProfile;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface UpiPushCallbackListener {

    /* JADX INFO: compiled from: Obfuscated */
    public interface CheckBalanceListener {
        void onError(int i10, String str, boolean z10);

        void onFetchBalanceSuccess(String str);

        void onRequestEnd();

        void onRequestStart();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface CheckPaytmVpaListener {
        void onResponse(VpaBankAccountDetail vpaBankAccountDetail);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface CommonPayResponseListener {
        void onError(String str, String str2);

        void onResponse();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface FetchUpiSeqNoListener {
        void setUpiMetaData(HashMap<String, String> map);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface PostpaidEligibilityCallback {
        void onError(NetworkResponse networkResponse, boolean z10);

        void onSuccess(String str, NativePostpaidEligibilityResponse nativePostpaidEligibilityResponse);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface UpiProfileListener {
        void onError();

        void onSuccess(UpiProfile upiProfile);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface authenticateDeBAndShieldListener {
        void onError(String str, String str2);

        void onResponse(String str);
    }

    void authenticateDeBAndShield(Activity activity, String str, authenticateDeBAndShieldListener authenticatedebandshieldlistener);

    void callMtForCommonPay(Context context, boolean z10, JSONObject jSONObject, CommonPayResponseListener commonPayResponseListener);

    void checkBalance(Activity activity, String str, int i10, CheckBalanceListener checkBalanceListener, String str2, boolean z10);

    void checkPaytmVpa(Activity activity, String str, CheckPaytmVpaListener checkPaytmVpaListener);

    void fetchNewUpiProfile(Activity activity, UpiProfileListener upiProfileListener);

    void fetchPostpaidEligibility(Context context, PostpaidEligibilityCallback postpaidEligibilityCallback);

    void fetchUpiSeqNo(Context context, FetchUpiSeqNoListener fetchUpiSeqNoListener);

    void onUpiPushTxnFailure(Activity activity, String str, CustomVolleyError customVolleyError);

    void openMPINScreen(Activity activity, Bundle bundle);

    void openMTUPIIntentFlow(Context context, String str);

    void setUpiPin(Activity activity, String str, int i10, String str2);

    void startUpiOnBoarding(Context context, String str);
}
