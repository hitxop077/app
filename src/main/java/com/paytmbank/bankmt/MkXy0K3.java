package com.paytmbank.bankmt;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\rR$\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u0011\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/paytmbank/bankmt/MkXy0K3;", "Lcom/paytmbank/bankmt/Mxizm49z;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/bankmt/libalias/MTIJRDataModel;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "b", "Ljava/lang/String;", "getBankResultCode", "setBankResultCode", "(Ljava/lang/String;)V", "bankResultCode", "c", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "setBankResultMsg", "bankResultMsg", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MkXy0K3 extends Mxizm49z implements IJRDataModel {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @SerializedName("bankResultCode")
    private String bankResultCode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("bankResultMsg")
    private String bankResultMsg;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBankResultMsg() {
        return this.bankResultMsg;
    }

    public String toString() {
        return "ClassPojo [bankResultCode = " + this.bankResultCode + ", bankResultMsg = " + this.bankResultMsg + "]";
    }
}
