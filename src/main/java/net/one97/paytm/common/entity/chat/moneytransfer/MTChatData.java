package net.one97.paytm.common.entity.chat.moneytransfer;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jz\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u00020\u00052\b\u00109\u001a\u0004\u0018\u00010:HÖ\u0003J\t\u0010;\u001a\u00020<HÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0004\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0013R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006>"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatData;", "Ljava/io/Serializable;", "bankVerifiedName", "", "isPaytmUser", "", "vpaChatPayeeUser", "Lnet/one97/paytm/common/entity/chat/moneytransfer/VpaChatPayeeUser;", "primaryBankDetail", "primaryBankIFSC", "primaryBankLogoURL", "receiverUserState", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;", "mid", "bankDetails", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverBankDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Lnet/one97/paytm/common/entity/chat/moneytransfer/VpaChatPayeeUser;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverBankDetails;)V", "getBankVerifiedName", "()Ljava/lang/String;", "setBankVerifiedName", "(Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "setPaytmUser", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getVpaChatPayeeUser", "()Lnet/one97/paytm/common/entity/chat/moneytransfer/VpaChatPayeeUser;", "setVpaChatPayeeUser", "(Lnet/one97/paytm/common/entity/chat/moneytransfer/VpaChatPayeeUser;)V", "getPrimaryBankDetail", "setPrimaryBankDetail", "getPrimaryBankIFSC", "setPrimaryBankIFSC", "getPrimaryBankLogoURL", "setPrimaryBankLogoURL", "getReceiverUserState", "()Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;", "setReceiverUserState", "(Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;)V", "getMid", "getBankDetails", "()Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverBankDetails;", "setBankDetails", "(Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverBankDetails;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Lnet/one97/paytm/common/entity/chat/moneytransfer/VpaChatPayeeUser;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverBankDetails;)Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatData;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MTChatData implements Serializable {
    private ReceiverBankDetails bankDetails;
    private String bankVerifiedName;
    private Boolean isPaytmUser;
    private final String mid;
    private String primaryBankDetail;
    private String primaryBankIFSC;
    private String primaryBankLogoURL;
    private ReceiverUserState receiverUserState;
    private VpaChatPayeeUser vpaChatPayeeUser;

    public MTChatData() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ MTChatData copy$default(MTChatData mTChatData, String str, Boolean bool, VpaChatPayeeUser vpaChatPayeeUser, String str2, String str3, String str4, ReceiverUserState receiverUserState, String str5, ReceiverBankDetails receiverBankDetails, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mTChatData.bankVerifiedName;
        }
        if ((i10 & 2) != 0) {
            bool = mTChatData.isPaytmUser;
        }
        if ((i10 & 4) != 0) {
            vpaChatPayeeUser = mTChatData.vpaChatPayeeUser;
        }
        if ((i10 & 8) != 0) {
            str2 = mTChatData.primaryBankDetail;
        }
        if ((i10 & 16) != 0) {
            str3 = mTChatData.primaryBankIFSC;
        }
        if ((i10 & 32) != 0) {
            str4 = mTChatData.primaryBankLogoURL;
        }
        if ((i10 & 64) != 0) {
            receiverUserState = mTChatData.receiverUserState;
        }
        if ((i10 & 128) != 0) {
            str5 = mTChatData.mid;
        }
        if ((i10 & 256) != 0) {
            receiverBankDetails = mTChatData.bankDetails;
        }
        String str6 = str5;
        ReceiverBankDetails receiverBankDetails2 = receiverBankDetails;
        String str7 = str4;
        ReceiverUserState receiverUserState2 = receiverUserState;
        String str8 = str3;
        VpaChatPayeeUser vpaChatPayeeUser2 = vpaChatPayeeUser;
        return mTChatData.copy(str, bool, vpaChatPayeeUser2, str2, str8, str7, receiverUserState2, str6, receiverBankDetails2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBankVerifiedName() {
        return this.bankVerifiedName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsPaytmUser() {
        return this.isPaytmUser;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VpaChatPayeeUser getVpaChatPayeeUser() {
        return this.vpaChatPayeeUser;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrimaryBankDetail() {
        return this.primaryBankDetail;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPrimaryBankIFSC() {
        return this.primaryBankIFSC;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPrimaryBankLogoURL() {
        return this.primaryBankLogoURL;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ReceiverUserState getReceiverUserState() {
        return this.receiverUserState;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMid() {
        return this.mid;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ReceiverBankDetails getBankDetails() {
        return this.bankDetails;
    }

    public final MTChatData copy(String bankVerifiedName, Boolean isPaytmUser, VpaChatPayeeUser vpaChatPayeeUser, String primaryBankDetail, String primaryBankIFSC, String primaryBankLogoURL, ReceiverUserState receiverUserState, String mid, ReceiverBankDetails bankDetails) {
        return new MTChatData(bankVerifiedName, isPaytmUser, vpaChatPayeeUser, primaryBankDetail, primaryBankIFSC, primaryBankLogoURL, receiverUserState, mid, bankDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MTChatData)) {
            return false;
        }
        MTChatData mTChatData = (MTChatData) other;
        return Intrinsics.areEqual(this.bankVerifiedName, mTChatData.bankVerifiedName) && Intrinsics.areEqual(this.isPaytmUser, mTChatData.isPaytmUser) && Intrinsics.areEqual(this.vpaChatPayeeUser, mTChatData.vpaChatPayeeUser) && Intrinsics.areEqual(this.primaryBankDetail, mTChatData.primaryBankDetail) && Intrinsics.areEqual(this.primaryBankIFSC, mTChatData.primaryBankIFSC) && Intrinsics.areEqual(this.primaryBankLogoURL, mTChatData.primaryBankLogoURL) && this.receiverUserState == mTChatData.receiverUserState && Intrinsics.areEqual(this.mid, mTChatData.mid) && Intrinsics.areEqual(this.bankDetails, mTChatData.bankDetails);
    }

    public final ReceiverBankDetails getBankDetails() {
        return this.bankDetails;
    }

    public final String getBankVerifiedName() {
        return this.bankVerifiedName;
    }

    public final String getMid() {
        return this.mid;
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

    public final VpaChatPayeeUser getVpaChatPayeeUser() {
        return this.vpaChatPayeeUser;
    }

    public int hashCode() {
        String str = this.bankVerifiedName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isPaytmUser;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        VpaChatPayeeUser vpaChatPayeeUser = this.vpaChatPayeeUser;
        int iHashCode3 = (iHashCode2 + (vpaChatPayeeUser == null ? 0 : vpaChatPayeeUser.hashCode())) * 31;
        String str2 = this.primaryBankDetail;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.primaryBankIFSC;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.primaryBankLogoURL;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ReceiverUserState receiverUserState = this.receiverUserState;
        int iHashCode7 = (iHashCode6 + (receiverUserState == null ? 0 : receiverUserState.hashCode())) * 31;
        String str5 = this.mid;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ReceiverBankDetails receiverBankDetails = this.bankDetails;
        return iHashCode8 + (receiverBankDetails != null ? receiverBankDetails.hashCode() : 0);
    }

    public final Boolean isPaytmUser() {
        return this.isPaytmUser;
    }

    public final void setBankDetails(ReceiverBankDetails receiverBankDetails) {
        this.bankDetails = receiverBankDetails;
    }

    public final void setBankVerifiedName(String str) {
        this.bankVerifiedName = str;
    }

    public final void setPaytmUser(Boolean bool) {
        this.isPaytmUser = bool;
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

    public final void setVpaChatPayeeUser(VpaChatPayeeUser vpaChatPayeeUser) {
        this.vpaChatPayeeUser = vpaChatPayeeUser;
    }

    public String toString() {
        return "MTChatData(bankVerifiedName=" + this.bankVerifiedName + ", isPaytmUser=" + this.isPaytmUser + ", vpaChatPayeeUser=" + this.vpaChatPayeeUser + ", primaryBankDetail=" + this.primaryBankDetail + ", primaryBankIFSC=" + this.primaryBankIFSC + ", primaryBankLogoURL=" + this.primaryBankLogoURL + ", receiverUserState=" + this.receiverUserState + ", mid=" + this.mid + ", bankDetails=" + this.bankDetails + ")";
    }

    public MTChatData(String str, Boolean bool, VpaChatPayeeUser vpaChatPayeeUser, String str2, String str3, String str4, ReceiverUserState receiverUserState, String str5, ReceiverBankDetails receiverBankDetails) {
        this.bankVerifiedName = str;
        this.isPaytmUser = bool;
        this.vpaChatPayeeUser = vpaChatPayeeUser;
        this.primaryBankDetail = str2;
        this.primaryBankIFSC = str3;
        this.primaryBankLogoURL = str4;
        this.receiverUserState = receiverUserState;
        this.mid = str5;
        this.bankDetails = receiverBankDetails;
    }

    public /* synthetic */ MTChatData(String str, Boolean bool, VpaChatPayeeUser vpaChatPayeeUser, String str2, String str3, String str4, ReceiverUserState receiverUserState, String str5, ReceiverBankDetails receiverBankDetails, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : vpaChatPayeeUser, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : receiverUserState, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? null : receiverBankDetails);
    }
}
