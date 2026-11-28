package com.paytmbank.walletnew;

import com.google.gson.Gson;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.coreModel.PBDataModelItem;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RVm1H extends PBDataModelItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2914a;

    @Override // com.paytmbank.walletnew.coreModel.PBDataModelItem
    public String getName() {
        String name = RVm1H.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.paytmbank.networkmodule.model.PBNetworkDataModel
    public PBNetworkDataModel parseResponse(String str, Gson gson) {
        this.f2914a = str;
        return this;
    }
}
