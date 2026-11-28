package net.one97.paytm.common.entity.chat.moneytransfer;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\f\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/BankingInfo;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "bankVerifiedName", "", "primaryBankDetail", "primaryBankIFSC", "primaryBankLogoURL", "receiverUserState", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;)V", "getBankVerifiedName", "()Ljava/lang/String;", "getPrimaryBankDetail", "setPrimaryBankDetail", "(Ljava/lang/String;)V", "getPrimaryBankIFSC", "setPrimaryBankIFSC", "getPrimaryBankLogoURL", "setPrimaryBankLogoURL", "getReceiverUserState", "()Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;", "setReceiverUserState", "(Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;)V", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankingInfo implements IJRDataModel {
    private final String bankVerifiedName;
    private String primaryBankDetail;
    private String primaryBankIFSC;
    private String primaryBankLogoURL;
    private ReceiverUserState receiverUserState;

    public BankingInfo(String str, String str2, String str3, String str4, ReceiverUserState receiverUserState) {
        this.bankVerifiedName = str;
        this.primaryBankDetail = str2;
        this.primaryBankIFSC = str3;
        this.primaryBankLogoURL = str4;
        this.receiverUserState = receiverUserState;
    }

    public static /* synthetic */ BankingInfo copy$default(BankingInfo bankingInfo, String str, String str2, String str3, String str4, ReceiverUserState receiverUserState, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankingInfo.bankVerifiedName;
        }
        if ((i10 & 2) != 0) {
            str2 = bankingInfo.primaryBankDetail;
        }
        if ((i10 & 4) != 0) {
            str3 = bankingInfo.primaryBankIFSC;
        }
        if ((i10 & 8) != 0) {
            str4 = bankingInfo.primaryBankLogoURL;
        }
        if ((i10 & 16) != 0) {
            receiverUserState = bankingInfo.receiverUserState;
        }
        ReceiverUserState receiverUserState2 = receiverUserState;
        String str5 = str3;
        return bankingInfo.copy(str, str2, str5, str4, receiverUserState2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBankVerifiedName() {
        return this.bankVerifiedName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrimaryBankDetail() {
        return this.primaryBankDetail;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrimaryBankIFSC() {
        return this.primaryBankIFSC;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrimaryBankLogoURL() {
        return this.primaryBankLogoURL;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ReceiverUserState getReceiverUserState() {
        return this.receiverUserState;
    }

    public final BankingInfo copy(String bankVerifiedName, String primaryBankDetail, String primaryBankIFSC, String primaryBankLogoURL, ReceiverUserState receiverUserState) {
        return new BankingInfo(bankVerifiedName, primaryBankDetail, primaryBankIFSC, primaryBankLogoURL, receiverUserState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankingInfo)) {
            return false;
        }
        BankingInfo bankingInfo = (BankingInfo) other;
        return Intrinsics.areEqual(this.bankVerifiedName, bankingInfo.bankVerifiedName) && Intrinsics.areEqual(this.primaryBankDetail, bankingInfo.primaryBankDetail) && Intrinsics.areEqual(this.primaryBankIFSC, bankingInfo.primaryBankIFSC) && Intrinsics.areEqual(this.primaryBankLogoURL, bankingInfo.primaryBankLogoURL) && this.receiverUserState == bankingInfo.receiverUserState;
    }

    public final String getBankVerifiedName() {
        return this.bankVerifiedName;
    }

    public final String getPrimaryBankDetail() {
        return this.primaryBankDetail;
    }

    public final String getPrimaryBankIFSC() {
        return this.primaryBankIFSC;
    }

    public final String getPrimaryBankLogoURL() {
        return this.primaryBankLogoURL;
    }

    public final ReceiverUserState getReceiverUserState() {
        return this.receiverUserState;
    }

    public int hashCode() {
        String str = this.bankVerifiedName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.primaryBankDetail;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.primaryBankIFSC;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.primaryBankLogoURL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ReceiverUserState receiverUserState = this.receiverUserState;
        return iHashCode4 + (receiverUserState != null ? receiverUserState.hashCode() : 0);
    }

    public final void setPrimaryBankDetail(String str) {
        this.primaryBankDetail = str;
    }

    public final void setPrimaryBankIFSC(String str) {
        this.primaryBankIFSC = str;
    }

    public final void setPrimaryBankLogoURL(String str) {
        this.primaryBankLogoURL = str;
    }

    public final void setReceiverUserState(ReceiverUserState receiverUserState) {
        this.receiverUserState = receiverUserState;
    }

    public String toString() {
        return "BankingInfo(bankVerifiedName=" + this.bankVerifiedName + ", primaryBankDetail=" + this.primaryBankDetail + ", primaryBankIFSC=" + this.primaryBankIFSC + ", primaryBankLogoURL=" + this.primaryBankLogoURL + ", receiverUserState=" + this.receiverUserState + ")";
    }
}
