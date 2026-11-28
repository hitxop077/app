package com.paytm.network.api.listener;

import com.paytm.network.api.model.ApiError;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface ApiListener {
    void onApiError(ApiError apiError);

    void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel);
}
