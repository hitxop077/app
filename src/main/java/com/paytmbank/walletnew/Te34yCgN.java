package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Te34yCgN extends MYv3LMK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("subwalletStatusResponseList")
    private ArrayList<NkLCk> f3109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("status")
    private String f3110b;

    public ArrayList a() {
        return this.f3109a;
    }

    public String toString() {
        return "ClassPojo [subwalletStatusResponseList = " + this.f3109a + ", status = " + this.f3110b + "]";
    }
}
