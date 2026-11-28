package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.CJRWWalletKYCDetailsKeys;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class TEyEX extends MYv3LMK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("ica")
    private AAnYcst f3055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("isa")
    private AAnYcst f3056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("vdc")
    private N1vNRFSd f3057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName(AddMoneyConstants.EXTRA_SLFD_STATUS)
    private LNd998w f3058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("pdc")
    private RFQ3AA8 f3059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("errorMessage")
    private String f3060f;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends MYv3LMK {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("status")
        String f3061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("accountNumber")
        String f3062b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("ifscCode")
        String f3063c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("productType")
        String f3064d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName(PaymentBankConstants.PB_ACCOUNT_STATUS)
        String f3065e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @SerializedName("freezeDescriptionList")
        ArrayList<MY3jR> f3066f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @SerializedName("caId")
        String f3067g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @SerializedName("txnActivityStatus")
        public String f3068h;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends MYv3LMK {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("status")
        String f3069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("iblCifId")
        String f3070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("productType")
        String f3071c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("slfdStatus")
        String f3072d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("processId")
        String f3073e;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends MYv3LMK {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName(CJRWWalletKYCDetailsKeys.FREEZE_CODE)
        public String f3074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName(CJRWWalletKYCDetailsKeys.FREEZE_REASON)
        public String f3075b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("actionable")
        public boolean f3076c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("actionDescription")
        public String f3077d;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends MYv3LMK {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("status")
        String f3078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("maskedCardNumber")
        String f3079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("cardAlias")
        String f3080c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("cardStatus")
        String f3081d;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends N1vNRFSd implements Serializable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("imageId")
        String f3082e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @SerializedName("walletQRCode")
        String f3083f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @SerializedName("orderId")
        String f3084g;
    }

    public MY3jR a() {
        ArrayList<MY3jR> arrayList;
        AAnYcst aAnYcst = this.f3056b;
        if (aAnYcst == null || (arrayList = aAnYcst.f3066f) == null || arrayList.size() <= 0) {
            return null;
        }
        return this.f3056b.f3066f.get(0);
    }

    public String b() {
        return this.f3060f;
    }

    public String c() {
        AAnYcst aAnYcst = this.f3056b;
        if (aAnYcst != null) {
            return aAnYcst.f3062b;
        }
        return null;
    }

    public String d() {
        AAnYcst aAnYcst = this.f3056b;
        if (aAnYcst != null) {
            return aAnYcst.f3065e;
        }
        return null;
    }

    public String e() {
        AAnYcst aAnYcst = this.f3056b;
        if (aAnYcst != null) {
            return aAnYcst.f3061a;
        }
        return null;
    }

    public String f() {
        AAnYcst aAnYcst = this.f3056b;
        if (aAnYcst != null) {
            return aAnYcst.f3068h;
        }
        return null;
    }

    public static boolean a(TEyEX tEyEX) {
        return (tEyEX.d() == null || "CREDIT_FREEZED".equals(tEyEX.d()) || "DEBIT_FREEZED".equals(tEyEX.d()) || "TOTAL_FREEZED".equals(tEyEX.d()) || "DORMANT".equals(tEyEX.f())) && tEyEX.a() != null;
    }
}
