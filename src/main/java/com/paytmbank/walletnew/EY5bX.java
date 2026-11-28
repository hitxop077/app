package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.auth.TncData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class EY5bX extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("status")
    private String f2300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("responseCode")
    private String f2301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("message")
    private String f2302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("data")
    private ArrayList<TncData> f2303d;

    public String a() {
        return this.f2302c;
    }

    public String b() {
        return this.f2300a;
    }

    public ArrayList c() {
        return this.f2303d;
    }
}
