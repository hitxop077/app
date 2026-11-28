package com.paytm.android.pd.common.network;

import com.google.gson.Gson;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w extends IJRPaytmDataModel {
    public static final int $stable = 0;

    public final byte[] getByteArray() {
        byte[] data = getNetworkResponse().data;
        Intrinsics.checkNotNullExpressionValue(data, "data");
        return data;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) {
        return this;
    }
}
