package net.one97.paytm.common.entity.chat.moneytransfer;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverBankDetails;", "", "accountNumber", "", "ifscCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAccountNumber", "()Ljava/lang/String;", "getIfscCode", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ReceiverBankDetails {
    private final String accountNumber;
    private final String ifscCode;

    public ReceiverBankDetails(String accountNumber, String ifscCode) {
        Intrinsics.checkNotNullParameter(accountNumber, "accountNumber");
        Intrinsics.checkNotNullParameter(ifscCode, "ifscCode");
        this.accountNumber = accountNumber;
        this.ifscCode = ifscCode;
    }

    public static /* synthetic */ ReceiverBankDetails copy$default(ReceiverBankDetails receiverBankDetails, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = receiverBankDetails.accountNumber;
        }
        if ((i10 & 2) != 0) {
            str2 = receiverBankDetails.ifscCode;
        }
        return receiverBankDetails.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccountNumber() {
        return this.accountNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIfscCode() {
        return this.ifscCode;
    }

    public final ReceiverBankDetails copy(String accountNumber, String ifscCode) {
        Intrinsics.checkNotNullParameter(accountNumber, "accountNumber");
        Intrinsics.checkNotNullParameter(ifscCode, "ifscCode");
        return new ReceiverBankDetails(accountNumber, ifscCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReceiverBankDetails)) {
            return false;
        }
        ReceiverBankDetails receiverBankDetails = (ReceiverBankDetails) other;
        return Intrinsics.areEqual(this.accountNumber, receiverBankDetails.accountNumber) && Intrinsics.areEqual(this.ifscCode, receiverBankDetails.ifscCode);
    }

    public final String getAccountNumber() {
        return this.accountNumber;
    }

    public final String getIfscCode() {
        return this.ifscCode;
    }

    public int hashCode() {
        return (this.accountNumber.hashCode() * 31) + this.ifscCode.hashCode();
    }

    public String toString() {
        return "ReceiverBankDetails(accountNumber=" + this.accountNumber + ", ifscCode=" + this.ifscCode + ")";
    }
}
