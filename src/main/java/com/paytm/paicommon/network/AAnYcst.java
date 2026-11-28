package com.paytm.paicommon.network;

import com.google.gson.Gson;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst extends IJRPaytmDataModel {
    private String jsonData;

    public final String getJsonData() {
        return this.jsonData;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String response, Gson gson) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.jsonData = response;
        return this;
    }

    public final void setJsonData(String str) {
        this.jsonData = str;
    }
}
