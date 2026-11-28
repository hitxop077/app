package net.one97.paytm.nativesdk.walletOtp.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lnet/one97/paytm/nativesdk/walletOtp/model/WalletOtpResponse;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", ScanNPayPaymentsConstants.HEAD, "Lnet/one97/paytm/nativesdk/walletOtp/model/Head;", "getHead", "()Lnet/one97/paytm/nativesdk/walletOtp/model/Head;", ScanNPayPaymentsConstants.BODY, "Lnet/one97/paytm/nativesdk/walletOtp/model/Body;", "getBody", "()Lnet/one97/paytm/nativesdk/walletOtp/model/Body;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WalletOtpResponse extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private final Body body;

    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private final Head head;

    public final Body getBody() {
        return this.body;
    }

    public final Head getHead() {
        return this.head;
    }
}
