package com.paytmbank.walletnew;

import com.google.gson.Gson;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HcxteB extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2397a;

    public HcxteB(String str) {
        this.f2397a = str;
    }

    public final String a() {
        return this.f2397a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HcxteB) && Intrinsics.areEqual(this.f2397a, ((HcxteB) obj).f2397a);
    }

    public int hashCode() {
        String str = this.f2397a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @Override // com.paytmbank.networkmodule.model.PBNetworkDataModel
    public PBNetworkDataModel parseResponse(String str, Gson gson) {
        this.f2397a = str;
        return this;
    }

    public String toString() {
        return "LandingSfJsonResponse(json=" + this.f2397a + ")";
    }

    public /* synthetic */ HcxteB(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str);
    }
}
