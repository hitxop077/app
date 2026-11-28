package com.paytmbank.walletnew;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class RImouE extends MYv3LMK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("totalBlockedAmount")
    @Expose
    private Double f2875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("merchantWiseDetails")
    @Expose
    private ArrayList<Object> f2876b = null;

    public ArrayList a() {
        return this.f2876b;
    }
}
