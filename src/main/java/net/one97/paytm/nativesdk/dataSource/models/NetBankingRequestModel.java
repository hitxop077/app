package net.one97.paytm.nativesdk.dataSource.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/dataSource/models/NetBankingRequestModel;", "Lnet/one97/paytm/nativesdk/dataSource/models/PaymentRequestModel;", "paymentFlow", "", SDKConstants.KEY_BANK_CODE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBankCode", "()Ljava/lang/String;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetBankingRequestModel extends PaymentRequestModel {
    public static final int $stable = 0;
    private final String bankCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetBankingRequestModel(String paymentFlow, String bankCode) {
        super(paymentFlow);
        Intrinsics.checkNotNullParameter(paymentFlow, "paymentFlow");
        Intrinsics.checkNotNullParameter(bankCode, "bankCode");
        this.bankCode = bankCode;
    }

    public final String getBankCode() {
        return this.bankCode;
    }
}
