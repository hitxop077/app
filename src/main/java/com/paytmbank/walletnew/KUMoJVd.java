package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class KUMoJVd extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("isa")
    private MY3jR f2586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("vdc")
    private LNd998w f2587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName(AddMoneyConstants.EXTRA_SLFD_STATUS)
    private RFQ3AA8 f2588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("pdc")
    private AAnYcst f2589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("errorMessage")
    private String f2590e;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends LNd998w implements IJRDataModel {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("imageId")
        String f2591e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @SerializedName("walletQRCode")
        String f2592f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @SerializedName("orderId")
        String f2593g;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends IJRPaytmDataModel implements IJRDataModel {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("status")
        String f2594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("maskedCardNumber")
        String f2595b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("cardAlias")
        String f2596c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("cardStatus")
        String f2597d;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends IJRPaytmDataModel implements IJRDataModel {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("status")
        String f2598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("accountNumber")
        String f2599b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("ifscCode")
        String f2600c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("productType")
        String f2601d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName(PaymentBankConstants.PB_ACCOUNT_STATUS)
        String f2602e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @SerializedName("freezeDescriptionList")
        public List<Object> f2603f;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends IJRPaytmDataModel implements IJRDataModel {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("status")
        String f2604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("iblCifId")
        String f2605b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("productType")
        String f2606c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("slfdStatus")
        String f2607d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("processId")
        String f2608e;
    }

    public String a() {
        MY3jR mY3jR = this.f2586a;
        if (mY3jR != null) {
            return mY3jR.f2599b;
        }
        return null;
    }

    public String b() {
        MY3jR mY3jR = this.f2586a;
        if (mY3jR != null) {
            return mY3jR.f2600c;
        }
        return null;
    }

    public String c() {
        MY3jR mY3jR = this.f2586a;
        if (mY3jR != null) {
            return mY3jR.f2598a;
        }
        return null;
    }

    public String d() {
        LNd998w lNd998w = this.f2587b;
        if (lNd998w != null) {
            return lNd998w.f2595b;
        }
        return null;
    }
}
