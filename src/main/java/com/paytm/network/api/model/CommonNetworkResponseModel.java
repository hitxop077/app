package com.paytm.network.api.model;

import com.paytm.network.api.listener.ApiListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class CommonNetworkResponseModel {
    private ApiListener mApiListener;

    public CommonNetworkResponseModel(ApiListener apiListener) {
        this.mApiListener = apiListener;
    }

    public ApiListener getApiListener() {
        return this.mApiListener;
    }

    public void setApiListener(ApiListener apiListener) {
        this.mApiListener = apiListener;
    }
}
