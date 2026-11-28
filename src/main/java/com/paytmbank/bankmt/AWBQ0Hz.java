package com.paytmbank.bankmt;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0012\u001a\u0004\b\n\u0010\u0013\"\u0004\b\u000e\u0010\u0014R$\u0010\u001c\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u000e\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\"\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010(\u001a\u0004\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R$\u00100\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/paytmbank/bankmt/AWBQ0Hz;", "Lcom/paytmbank/bankmt/Mxizm49z;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/bankmt/libalias/MTIJRDataModel;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "Lcom/paytmbank/bankmt/Jg4Z0Io9;", "b", "Lcom/paytmbank/bankmt/Jg4Z0Io9;", "c", "()Lcom/paytmbank/bankmt/Jg4Z0Io9;", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Lcom/paytmbank/bankmt/Jg4Z0Io9;)V", "txnInfo", "Lcom/paytmbank/bankmt/CkUmZ9;", "Lcom/paytmbank/bankmt/CkUmZ9;", "()Lcom/paytmbank/bankmt/CkUmZ9;", "(Lcom/paytmbank/bankmt/CkUmZ9;)V", SDKConstants.GA_KEY_RESULT_INFO, "Lcom/paytmbank/bankmt/MkXy0K3;", "d", "Lcom/paytmbank/bankmt/MkXy0K3;", "()Lcom/paytmbank/bankmt/MkXy0K3;", "setBankResultInfo", "(Lcom/paytmbank/bankmt/MkXy0K3;)V", "bankResultInfo", "Lcom/paytmbank/bankmt/CpUzy;", "e", "Lcom/paytmbank/bankmt/CpUzy;", "getBankForm", "()Lcom/paytmbank/bankmt/CpUzy;", "bankForm", "Lcom/paytmbank/bankmt/Kb9URZ;", "f", "Lcom/paytmbank/bankmt/Kb9URZ;", "getRetryInfo", "()Lcom/paytmbank/bankmt/Kb9URZ;", "retryInfo", "Lcom/paytmbank/bankmt/JQAVH;", "g", "Lcom/paytmbank/bankmt/JQAVH;", "getTipDetails", "()Lcom/paytmbank/bankmt/JQAVH;", "setTipDetails", "(Lcom/paytmbank/bankmt/JQAVH;)V", "tipDetails", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AWBQ0Hz extends Mxizm49z implements IJRDataModel {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @SerializedName("txnInfo")
    private Jg4Z0Io9 txnInfo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
    private CkUmZ9 resultInfo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("bankResultInfo")
    private MkXy0K3 bankResultInfo;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("bankForm")
    private final CpUzy bankForm;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("retryInfo")
    private final Kb9URZ retryInfo;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("tipDetails")
    private TipDetailsResponse tipDetails;

    public final void a(Jg4Z0Io9 jg4Z0Io9) {
        this.txnInfo = jg4Z0Io9;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CkUmZ9 getResultInfo() {
        return this.resultInfo;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Jg4Z0Io9 getTxnInfo() {
        return this.txnInfo;
    }

    public String toString() {
        return "ClassPojo [txnInfo = " + this.txnInfo + ", resultInfo = " + this.resultInfo + ", bankResultInfo = " + this.bankResultInfo + ", upiLiteResponseData = ]";
    }

    public final void a(CkUmZ9 ckUmZ9) {
        this.resultInfo = ckUmZ9;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final MkXy0K3 getBankResultInfo() {
        return this.bankResultInfo;
    }
}
