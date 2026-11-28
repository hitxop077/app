package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.passbook.beans.CJRSubWallet;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class WEiZIW extends MYv3LMK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("amount")
    private double f3244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("walletGrade")
    private String f3245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("totalBalance")
    private double f3246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("paytmWalletBalance")
    private double f3247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("otherSubWalletBalance")
    private double f3248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("subWalletDetailsList")
    private List<CJRSubWallet> f3249f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("unClaimedGVCount")
    private int f3250g;

    public List a() {
        return this.f3249f;
    }

    public String b() {
        return this.f3245b;
    }
}
