package com.aa.perfiossdk;

import com.aa.AnumatiCallback;
import com.aa.PerfiosSDKCallback;
import com.aa.beans.EventResponse;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AnumatiListener implements AnumatiCallback, Serializable {
    private static final String TAG = "AnumatiListener";
    private PerfiosSDKCallback mListener;

    public AnumatiListener(PerfiosSDKCallback perfiosSDKCallback) {
        this.mListener = perfiosSDKCallback;
    }

    @Override // com.aa.AnumatiCallback
    public void onAnumatiError(String str, String str2) {
        this.mListener.onError(str, str2, "");
        PerfiosSDK.reportErrorAnalytics(str, str2, "");
    }

    @Override // com.aa.AnumatiCallback
    public void onAnumatiEvent(String str, EventResponse eventResponse) {
        if (eventResponse.getType().equals("__on_authentication") && eventResponse.getCode() == "1") {
            onAnumatiError(str, "OTP_VALIDATION_FAILED");
        } else if (eventResponse.getType().equals("__on_discovery") && eventResponse.getCode() == "1") {
            onAnumatiError(str, "NO_ACCOUNTS_DISCOVERED");
        } else {
            this.mListener.onEvent(str, PerfiosSDK.RequestType.INITIATE_SDK, eventResponse.toString());
        }
    }
}
