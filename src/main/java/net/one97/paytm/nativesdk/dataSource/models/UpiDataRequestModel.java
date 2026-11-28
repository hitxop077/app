package net.one97.paytm.nativesdk.dataSource.models;

import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/nativesdk/dataSource/models/UpiDataRequestModel;", "", "upiId", "", "bankAccountJson", CJRWalletConstants.REQUEST_CODE, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getUpiId", "()Ljava/lang/String;", "getBankAccountJson", "getRequestCode", "()I", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiDataRequestModel {
    public static final int $stable = 0;
    private final String bankAccountJson;
    private final int requestCode;
    private final String upiId;

    public UpiDataRequestModel(String upiId, String bankAccountJson, int i10) {
        Intrinsics.checkNotNullParameter(upiId, "upiId");
        Intrinsics.checkNotNullParameter(bankAccountJson, "bankAccountJson");
        this.upiId = upiId;
        this.bankAccountJson = bankAccountJson;
        this.requestCode = i10;
    }

    public final String getBankAccountJson() {
        return this.bankAccountJson;
    }

    public final int getRequestCode() {
        return this.requestCode;
    }

    public final String getUpiId() {
        return this.upiId;
    }
}
