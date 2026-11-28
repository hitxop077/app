package com.paytm.eventflux.sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GU39Hcg {
    public GU39Hcg parseJson(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Object objFromJson = W7Cnq5.eszJ2B0a.eszJ2B0a().fromJson(jsonString, (Class<Object>) getClass());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (GU39Hcg) objFromJson;
    }
}
