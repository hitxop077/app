package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletwrapper.WalletIJRDataModel;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class XbZQF extends MYv3LMK implements WalletIJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("status")
    private String f3291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("message")
    private String f3292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("response_code")
    private int f3293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName(p497q7.SFMiYa.TYPE_DIGITAL_GOLD_KEY_TXN_ID)
    private String f3294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("accountNumber")
    private String f3295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("effectiveBalance")
    private double f3296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName(AddMoneyConstants.EXTRA_SLFD_BALANCE)
    private double f3297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("accounts")
    @Deprecated
    private ArrayList<OQe6H> f3298h;

    public ArrayList a() {
        ArrayList<OQe6H> arrayList = this.f3298h;
        if (arrayList != null && arrayList.size() > 0) {
            return this.f3298h;
        }
        ArrayList arrayList2 = new ArrayList();
        OQe6H oQe6H = new OQe6H();
        oQe6H.setAccountNumber(this.f3295e);
        oQe6H.a(this.f3296f);
        oQe6H.b(this.f3297g);
        arrayList2.add(oQe6H);
        return arrayList2;
    }

    public double b() {
        return this.f3297g;
    }

    public String c() {
        return this.f3291a;
    }
}
