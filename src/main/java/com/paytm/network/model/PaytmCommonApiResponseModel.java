package com.paytm.network.model;

import com.paytm.network.listener.PaytmCommonApiListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class PaytmCommonApiResponseModel {
    private PaytmCommonApiListener mApiListener;

    public PaytmCommonApiResponseModel(PaytmCommonApiListener paytmCommonApiListener) {
        this.mApiListener = paytmCommonApiListener;
    }

    public PaytmCommonApiListener getApiListener() {
        return this.mApiListener;
    }

    public void setApiListener(PaytmCommonApiListener paytmCommonApiListener) {
        this.mApiListener = paytmCommonApiListener;
    }
}
