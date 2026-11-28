package com.paytmbank.walletnew;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class SSStvurU extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("type")
    private String f2991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("requestGuid")
    private String f2992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("orderId")
    private String f2993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("status")
    private String f2994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("statusCode")
    private String f2995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("statusMessage")
    private String f2996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("response")
    private ArrayList<net.one97.paytm.P2B.LNd998w> f2997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("metadata")
    private Object f2998h;

    public ArrayList a() {
        return this.f2997g;
    }

    public String toString() {
        return new Gson().toJson(this);
    }
}
