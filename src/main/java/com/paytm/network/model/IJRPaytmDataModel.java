package com.paytm.network.model;

import com.google.gson.Gson;
import com.paytm.network.MY3jR;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class IJRPaytmDataModel implements IJRDataModel {
    private NetworkResponse networkResponse;
    private String uniqueRequestId;

    public NetworkResponse getNetworkResponse() {
        return this.networkResponse;
    }

    public String getUniqueRequestId() {
        return this.uniqueRequestId;
    }

    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        return (str == null || MY3jR.eszJ2B0a(str)) ? this : (IJRPaytmDataModel) gson.fromJson(str, (Class) getClass());
    }

    public void setNetworkResponse(NetworkResponse networkResponse) {
        this.networkResponse = networkResponse;
    }

    public void setUniqueRequestId(String str) {
        this.uniqueRequestId = str;
    }
}
