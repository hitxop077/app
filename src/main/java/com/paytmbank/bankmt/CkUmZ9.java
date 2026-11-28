package com.paytmbank.bankmt;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\rR$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\n\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\rR$\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\rR$\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u0010\u0010\b\"\u0004\b\t\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/paytmbank/bankmt/CkUmZ9;", "Lcom/paytmbank/bankmt/Mxizm49z;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/bankmt/libalias/MTIJRDataModel;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "b", "Ljava/lang/String;", "getResultStatus", "c", "(Ljava/lang/String;)V", "resultStatus", "getResultCode", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, SDKConstants.GA_KEY_RESULT_CODE, "d", "getRetry", "setRetry", "retry", "e", "resultMsg", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CkUmZ9 extends Mxizm49z implements IJRDataModel {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @SerializedName("resultStatus")
    private String resultStatus;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName(SDKConstants.GA_KEY_RESULT_CODE)
    private String resultCode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("retry")
    private String retry;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("resultMsg")
    private String resultMsg;

    public final void a(String str) {
        this.resultCode = str;
    }

    public final void b(String str) {
        this.resultMsg = str;
    }

    public final void c(String str) {
        this.resultStatus = str;
    }

    public String toString() {
        return "ClassPojo [resultStatus = " + this.resultStatus + ", resultCode = " + this.resultCode + ", retry = " + this.retry + ", resultMsg = " + this.resultMsg + "]";
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getResultMsg() {
        return this.resultMsg;
    }
}
