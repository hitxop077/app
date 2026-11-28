package net.one97.paytm.nativesdk.common.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.ProcessTransactionInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0002\u0013\u0014B!\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/BankOTPPageRedirection;", "", "payMode", "", "vertical", SDKConstants.EXTRA_PROCESSTRANSACTION_INFO, "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ProcessTransactionInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ProcessTransactionInfo;)V", "getPayMode", "()Ljava/lang/String;", "setPayMode", "(Ljava/lang/String;)V", "getVertical", "setVertical", "getProcessTransactionInfo", "()Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ProcessTransactionInfo;", "setProcessTransactionInfo", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ProcessTransactionInfo;)V", "Companion", "Vertical", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankOTPPageRedirection {
    public static final String CCH = "CCH";
    public static final String Other = "Other";
    public static final String RU = "RechargeUtilities";
    private String payMode;
    private ProcessTransactionInfo processTransactionInfo;
    private String vertical;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/BankOTPPageRedirection$Vertical;", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface Vertical {
    }

    public BankOTPPageRedirection(@BaseViewModel.PaymentType String payMode, String vertical, ProcessTransactionInfo processTransactionInfo) {
        Intrinsics.checkNotNullParameter(payMode, "payMode");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        Intrinsics.checkNotNullParameter(processTransactionInfo, "processTransactionInfo");
        this.payMode = payMode;
        this.vertical = vertical;
        this.processTransactionInfo = processTransactionInfo;
    }

    public final String getPayMode() {
        return this.payMode;
    }

    public final ProcessTransactionInfo getProcessTransactionInfo() {
        return this.processTransactionInfo;
    }

    public final String getVertical() {
        return this.vertical;
    }

    public final void setPayMode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payMode = str;
    }

    public final void setProcessTransactionInfo(ProcessTransactionInfo processTransactionInfo) {
        Intrinsics.checkNotNullParameter(processTransactionInfo, "<set-?>");
        this.processTransactionInfo = processTransactionInfo;
    }

    public final void setVertical(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vertical = str;
    }
}
