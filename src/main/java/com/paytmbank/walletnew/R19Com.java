package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.common.entity.wallet.CJRSubWallet;
import net.one97.paytm.common.entity.wallet.TwoFADetails;
import net.one97.paytm.common.entity.wallet.UserWalletFreezeDetails;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class R19Com extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("amount")
    private double f2860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("addableAmount")
    private double f2861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("walletGrade")
    private String f2862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("totalBalance")
    private double f2863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("paytmWalletBalance")
    private double f2864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("otherSubWalletBalance")
    private double f2865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("subWalletDetailsList")
    private List<CJRSubWallet> f2866g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("twoFaDetails")
    private TwoFADetails f2867h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SerializedName("userWalletFreezeDetails")
    private UserWalletFreezeDetails f2868i;

    public void a(UserWalletFreezeDetails userWalletFreezeDetails) {
        this.f2868i = userWalletFreezeDetails;
    }

    public void b(double d10) {
        this.f2860a = d10;
    }

    public TwoFADetails c() {
        return this.f2867h;
    }

    public String d() {
        return this.f2862c;
    }

    public void e(double d10) {
        this.f2863d = d10;
    }

    public void a(String str) {
        this.f2862c = str;
    }

    public List b() {
        return this.f2866g;
    }

    public void c(double d10) {
        this.f2865f = d10;
    }

    public void d(double d10) {
        this.f2864e = d10;
    }

    public double a() {
        return this.f2864e;
    }

    public void a(List list) {
        this.f2866g = list;
    }

    public void a(double d10) {
        this.f2861b = d10;
    }
}
