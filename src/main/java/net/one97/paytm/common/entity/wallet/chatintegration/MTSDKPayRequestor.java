package net.one97.paytm.common.entity.wallet.chatintegration;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKPayRequestor;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "source", "", "receiverDetails", "Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKReceiverDetail;", "mpcChatSourceTracker", "Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "<init>", "(ILnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKReceiverDetail;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;)V", "getSource", "()I", "getReceiverDetails", "()Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKReceiverDetail;", "getMpcChatSourceTracker", "()Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MTSDKPayRequestor extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("mpcChatSourceTracker")
    private final MPCChatSourceTracker mpcChatSourceTracker;

    @SerializedName("receiverDetails")
    private final MTSDKReceiverDetail receiverDetails;

    @SerializedName("source")
    private final int source;

    public MTSDKPayRequestor(int i10, MTSDKReceiverDetail receiverDetails, MPCChatSourceTracker mpcChatSourceTracker) {
        Intrinsics.checkNotNullParameter(receiverDetails, "receiverDetails");
        Intrinsics.checkNotNullParameter(mpcChatSourceTracker, "mpcChatSourceTracker");
        this.source = i10;
        this.receiverDetails = receiverDetails;
        this.mpcChatSourceTracker = mpcChatSourceTracker;
    }

    public static /* synthetic */ MTSDKPayRequestor copy$default(MTSDKPayRequestor mTSDKPayRequestor, int i10, MTSDKReceiverDetail mTSDKReceiverDetail, MPCChatSourceTracker mPCChatSourceTracker, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = mTSDKPayRequestor.source;
        }
        if ((i11 & 2) != 0) {
            mTSDKReceiverDetail = mTSDKPayRequestor.receiverDetails;
        }
        if ((i11 & 4) != 0) {
            mPCChatSourceTracker = mTSDKPayRequestor.mpcChatSourceTracker;
        }
        return mTSDKPayRequestor.copy(i10, mTSDKReceiverDetail, mPCChatSourceTracker);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MTSDKReceiverDetail getReceiverDetails() {
        return this.receiverDetails;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MPCChatSourceTracker getMpcChatSourceTracker() {
        return this.mpcChatSourceTracker;
    }

    public final MTSDKPayRequestor copy(int source, MTSDKReceiverDetail receiverDetails, MPCChatSourceTracker mpcChatSourceTracker) {
        Intrinsics.checkNotNullParameter(receiverDetails, "receiverDetails");
        Intrinsics.checkNotNullParameter(mpcChatSourceTracker, "mpcChatSourceTracker");
        return new MTSDKPayRequestor(source, receiverDetails, mpcChatSourceTracker);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MTSDKPayRequestor)) {
            return false;
        }
        MTSDKPayRequestor mTSDKPayRequestor = (MTSDKPayRequestor) other;
        return this.source == mTSDKPayRequestor.source && Intrinsics.areEqual(this.receiverDetails, mTSDKPayRequestor.receiverDetails) && Intrinsics.areEqual(this.mpcChatSourceTracker, mTSDKPayRequestor.mpcChatSourceTracker);
    }

    public final MPCChatSourceTracker getMpcChatSourceTracker() {
        return this.mpcChatSourceTracker;
    }

    public final MTSDKReceiverDetail getReceiverDetails() {
        return this.receiverDetails;
    }

    public final int getSource() {
        return this.source;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.source) * 31) + this.receiverDetails.hashCode()) * 31) + this.mpcChatSourceTracker.hashCode();
    }

    public String toString() {
        return "MTSDKPayRequestor(source=" + this.source + ", receiverDetails=" + this.receiverDetails + ", mpcChatSourceTracker=" + this.mpcChatSourceTracker + ")";
    }
}
