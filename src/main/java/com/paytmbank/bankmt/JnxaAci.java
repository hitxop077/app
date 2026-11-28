package com.paytmbank.bankmt;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\t\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\f\u0010\u0014\"\u0004\b\u0015\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/paytmbank/bankmt/JnxaAci;", "Lcom/paytmbank/bankmt/Mxizm49z;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/bankmt/libalias/MTIJRDataModel;", "<init>", "()V", "Lcom/paytmbank/bankmt/O4Wup9pT;", "mResponse", "", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Lcom/paytmbank/bankmt/O4Wup9pT;)V", "Lcom/paytmbank/bankmt/RkdvoZ;", "b", "Lcom/paytmbank/bankmt/RkdvoZ;", "()Lcom/paytmbank/bankmt/RkdvoZ;", "setHead", "(Lcom/paytmbank/bankmt/RkdvoZ;)V", ScanNPayPaymentsConstants.HEAD, "c", "Lcom/paytmbank/bankmt/O4Wup9pT;", "()Lcom/paytmbank/bankmt/O4Wup9pT;", "setResponse", "response", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JnxaAci extends Mxizm49z implements IJRDataModel {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private RkdvoZ head;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private O4Wup9pT response;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final RkdvoZ getHead() {
        return this.head;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final O4Wup9pT getResponse() {
        return this.response;
    }

    public final void a(O4Wup9pT mResponse) {
        this.response = mResponse;
    }
}
