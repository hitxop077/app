package net.one97.paytm.common.entity.chat.split;

import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lnet/one97/paytm/common/entity/chat/split/SplitLaunchDetail;", "", "amount", "", "splitName", "", "splitDesc", "chatLaunchMode", "Lnet/one97/paytm/common/entity/chat/split/ChatLaunchMode;", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "<init>", "(DLjava/lang/String;Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/split/ChatLaunchMode;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;)V", "getAmount", "()D", "getSplitName", "()Ljava/lang/String;", "getSplitDesc", "getChatLaunchMode", "()Lnet/one97/paytm/common/entity/chat/split/ChatLaunchMode;", "getVerticalId", "()Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SplitLaunchDetail {
    private final double amount;
    private final ChatLaunchMode chatLaunchMode;
    private final String splitDesc;
    private final String splitName;
    private final CJRCommonNetworkCall.VerticalId verticalId;

    public SplitLaunchDetail(double d10, String splitName, String str, ChatLaunchMode chatLaunchMode, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(splitName, "splitName");
        Intrinsics.checkNotNullParameter(chatLaunchMode, "chatLaunchMode");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        this.amount = d10;
        this.splitName = splitName;
        this.splitDesc = str;
        this.chatLaunchMode = chatLaunchMode;
        this.verticalId = verticalId;
    }

    public static /* synthetic */ SplitLaunchDetail copy$default(SplitLaunchDetail splitLaunchDetail, double d10, String str, String str2, ChatLaunchMode chatLaunchMode, CJRCommonNetworkCall.VerticalId verticalId, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = splitLaunchDetail.amount;
        }
        double d11 = d10;
        if ((i10 & 2) != 0) {
            str = splitLaunchDetail.splitName;
        }
        String str3 = str;
        if ((i10 & 4) != 0) {
            str2 = splitLaunchDetail.splitDesc;
        }
        String str4 = str2;
        if ((i10 & 8) != 0) {
            chatLaunchMode = splitLaunchDetail.chatLaunchMode;
        }
        ChatLaunchMode chatLaunchMode2 = chatLaunchMode;
        if ((i10 & 16) != 0) {
            verticalId = splitLaunchDetail.verticalId;
        }
        return splitLaunchDetail.copy(d11, str3, str4, chatLaunchMode2, verticalId);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSplitName() {
        return this.splitName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSplitDesc() {
        return this.splitDesc;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ChatLaunchMode getChatLaunchMode() {
        return this.chatLaunchMode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CJRCommonNetworkCall.VerticalId getVerticalId() {
        return this.verticalId;
    }

    public final SplitLaunchDetail copy(double amount, String splitName, String splitDesc, ChatLaunchMode chatLaunchMode, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(splitName, "splitName");
        Intrinsics.checkNotNullParameter(chatLaunchMode, "chatLaunchMode");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        return new SplitLaunchDetail(amount, splitName, splitDesc, chatLaunchMode, verticalId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SplitLaunchDetail)) {
            return false;
        }
        SplitLaunchDetail splitLaunchDetail = (SplitLaunchDetail) other;
        return Double.compare(this.amount, splitLaunchDetail.amount) == 0 && Intrinsics.areEqual(this.splitName, splitLaunchDetail.splitName) && Intrinsics.areEqual(this.splitDesc, splitLaunchDetail.splitDesc) && this.chatLaunchMode == splitLaunchDetail.chatLaunchMode && this.verticalId == splitLaunchDetail.verticalId;
    }

    public final double getAmount() {
        return this.amount;
    }

    public final ChatLaunchMode getChatLaunchMode() {
        return this.chatLaunchMode;
    }

    public final String getSplitDesc() {
        return this.splitDesc;
    }

    public final String getSplitName() {
        return this.splitName;
    }

    public final CJRCommonNetworkCall.VerticalId getVerticalId() {
        return this.verticalId;
    }

    public int hashCode() {
        int iHashCode = ((Double.hashCode(this.amount) * 31) + this.splitName.hashCode()) * 31;
        String str = this.splitDesc;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.chatLaunchMode.hashCode()) * 31) + this.verticalId.hashCode();
    }

    public String toString() {
        return "SplitLaunchDetail(amount=" + this.amount + ", splitName=" + this.splitName + ", splitDesc=" + this.splitDesc + ", chatLaunchMode=" + this.chatLaunchMode + ", verticalId=" + this.verticalId + ")";
    }
}
