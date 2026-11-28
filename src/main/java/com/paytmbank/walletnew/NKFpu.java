package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class NKFpu extends MYv3LMK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("status")
    private String f2723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("message")
    private String f2724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("response_code")
    private int f2725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName(p497q7.SFMiYa.TYPE_DIGITAL_GOLD_KEY_TXN_ID)
    private String f2726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("totalBalance")
    private String f2727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("accountNumber")
    private String f2728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("effectiveBalance")
    private double f2729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName(AddMoneyConstants.EXTRA_SLFD_BALANCE)
    private double f2730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SerializedName("lienBalance")
    private double f2731i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SerializedName("accounts")
    @Deprecated
    private ArrayList<C8KKcBO6> f2732j;

    public ArrayList a() {
        ArrayList<C8KKcBO6> arrayList = this.f2732j;
        if (arrayList != null && arrayList.size() > 0) {
            return this.f2732j;
        }
        ArrayList arrayList2 = new ArrayList();
        C8KKcBO6 c8KKcBO6 = new C8KKcBO6();
        c8KKcBO6.setAccountNumber(this.f2728f);
        c8KKcBO6.a(this.f2729g);
        c8KKcBO6.b(this.f2730h);
        c8KKcBO6.a(this.f2727e);
        arrayList2.add(c8KKcBO6);
        return arrayList2;
    }

    public String b() {
        return this.f2723a;
    }
}
