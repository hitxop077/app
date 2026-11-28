package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.passbook.beans.CJRSubWallet;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class C8KKcBO6 extends CJRSubWallet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("effectiveBalance")
    private double f2244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName(AddMoneyConstants.EXTRA_SLFD_BALANCE)
    private double f2245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("status")
    private String f2246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("totalBalance")
    private String f2247d;

    public double a() {
        return this.f2244a;
    }

    public void b(double d10) {
        this.f2245b = d10;
    }

    public void a(double d10) {
        this.f2244a = d10;
    }

    public String b() {
        return this.f2247d;
    }

    public void a(String str) {
        this.f2247d = str;
    }
}
