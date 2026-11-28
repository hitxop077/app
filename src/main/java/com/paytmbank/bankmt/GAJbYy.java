package com.paytmbank.bankmt;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/paytmbank/bankmt/GAJbYy;", "Lcom/paytmbank/bankmt/Mxizm49z;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/bankmt/libalias/MTIJRDataModel;", "<init>", "()V", "Lcom/paytmbank/bankmt/XR9Xco;", "b", "Lcom/paytmbank/bankmt/XR9Xco;", "()Lcom/paytmbank/bankmt/XR9Xco;", "setHead", "(Lcom/paytmbank/bankmt/XR9Xco;)V", ScanNPayPaymentsConstants.HEAD, "Lcom/paytmbank/bankmt/S9Hj6Bxi;", "c", "Lcom/paytmbank/bankmt/S9Hj6Bxi;", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "()Lcom/paytmbank/bankmt/S9Hj6Bxi;", "setFastForwardResponseDetail", "(Lcom/paytmbank/bankmt/S9Hj6Bxi;)V", "fastForwardResponseDetail", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GAJbYy extends Mxizm49z implements IJRDataModel {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private XR9Xco head;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private S9Hj6Bxi fastForwardResponseDetail;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final S9Hj6Bxi getFastForwardResponseDetail() {
        return this.fastForwardResponseDetail;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final XR9Xco getHead() {
        return this.head;
    }
}
