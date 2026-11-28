package com.paytmbank.networkmodule;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkError;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class PNhZ1c implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("result")
    private String f1902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("message")
    private PBNetworkError f1903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("code")
    private int f1904c;

    public final PBNetworkError a() {
        return this.f1903b;
    }
}
