package com.paytm.android.chat.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: com.paytm.android.chat.bean.jsonbean.W7Cnq5, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/paytm/android/chat/bean/jsonbean/W7Cnq5;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "channelUrl", "", "channelPinnedAt", "<init>", "(Ljava/lang/String;J)V", "component1", "()Ljava/lang/String;", "component2", "()J", "copy", "(Ljava/lang/String;J)Lcom/paytm/android/chat/bean/jsonbean/W7Cnq5;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getChannelUrl", "J", "getChannelPinnedAt", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PinnedChat extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("timestamp")
    private final long channelPinnedAt;

    @SerializedName("channelUrl")
    private final String channelUrl;

    public PinnedChat(String channelUrl, long j10) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        this.channelUrl = channelUrl;
        this.channelPinnedAt = j10;
    }

    public static /* synthetic */ PinnedChat copy$default(PinnedChat pinnedChat, String str, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pinnedChat.channelUrl;
        }
        if ((i10 & 2) != 0) {
            j10 = pinnedChat.channelPinnedAt;
        }
        return pinnedChat.copy(str, j10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChannelUrl() {
        return this.channelUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getChannelPinnedAt() {
        return this.channelPinnedAt;
    }

    public final PinnedChat copy(String channelUrl, long channelPinnedAt) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        return new PinnedChat(channelUrl, channelPinnedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PinnedChat)) {
            return false;
        }
        PinnedChat pinnedChat = (PinnedChat) other;
        return Intrinsics.areEqual(this.channelUrl, pinnedChat.channelUrl) && this.channelPinnedAt == pinnedChat.channelPinnedAt;
    }

    public final long getChannelPinnedAt() {
        return this.channelPinnedAt;
    }

    public final String getChannelUrl() {
        return this.channelUrl;
    }

    public int hashCode() {
        return (this.channelUrl.hashCode() * 31) + Long.hashCode(this.channelPinnedAt);
    }

    public String toString() {
        return "PinnedChat(channelUrl=" + this.channelUrl + ", channelPinnedAt=" + this.channelPinnedAt + ")";
    }
}
