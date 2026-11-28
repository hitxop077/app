package com.paytmbank.networkmodule.model;

import com.google.gson.Gson;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class PBNetworkDataModel implements Serializable {
    private PBNetworkResponse networkResponse;
    private String uniqueRequestId;

    public PBNetworkResponse getNetworkResponse() {
        return this.networkResponse;
    }

    public String getUniqueRequestId() {
        return this.uniqueRequestId;
    }

    public PBNetworkDataModel parseResponse(String str, Gson gson) throws Exception {
        return (PBNetworkDataModel) gson.fromJson(str, (Class) getClass());
    }

    public void setNetworkResponse(PBNetworkResponse pBNetworkResponse) {
        this.networkResponse = pBNetworkResponse;
    }

    public void setUniqueRequestId(String str) {
        this.uniqueRequestId = str;
    }
}
