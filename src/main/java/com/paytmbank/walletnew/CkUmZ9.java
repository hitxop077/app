package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.wallet.P2BCommissionMetaObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CkUmZ9 extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("txnWiseResponse")
    private TYys0Y f2265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("txnWiseMessages")
    private ArrayList<String> f2266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("commissionMetaObject")
    private P2BCommissionMetaObject f2267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("validForTxn")
    private boolean f2268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("displayMsg")
    private String f2269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("feeDescriptionText")
    private String f2270f;

    public String a() {
        return this.f2270f;
    }

    public P2BCommissionMetaObject b() {
        return this.f2267c;
    }

    public TYys0Y c() {
        return this.f2265a;
    }

    public boolean d() {
        return this.f2268d;
    }
}
