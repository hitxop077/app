package com.paytm.android.chat.bean;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/paytm/android/chat/bean/PinnedChannelData;", "", "channelUrl", "", "channelPinnedAt", "", "<init>", "(Ljava/lang/String;J)V", "getChannelUrl", "()Ljava/lang/String;", "getChannelPinnedAt", "()J", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PinnedChannelData {
    public static final int $stable = 0;
    private final long channelPinnedAt;
    private final String channelUrl;

    public PinnedChannelData(String channelUrl, long j10) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        this.channelUrl = channelUrl;
        this.channelPinnedAt = j10;
    }

    public static /* synthetic */ PinnedChannelData copy$default(PinnedChannelData pinnedChannelData, String str, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pinnedChannelData.channelUrl;
        }
        if ((i10 & 2) != 0) {
            j10 = pinnedChannelData.channelPinnedAt;
        }
        return pinnedChannelData.copy(str, j10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChannelUrl() {
        return this.channelUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getChannelPinnedAt() {
        return this.channelPinnedAt;
    }

    public final PinnedChannelData copy(String channelUrl, long channelPinnedAt) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        return new PinnedChannelData(channelUrl, channelPinnedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PinnedChannelData)) {
            return false;
        }
        PinnedChannelData pinnedChannelData = (PinnedChannelData) other;
        return Intrinsics.areEqual(this.channelUrl, pinnedChannelData.channelUrl) && this.channelPinnedAt == pinnedChannelData.channelPinnedAt;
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
        return "PinnedChannelData(channelUrl=" + this.channelUrl + ", channelPinnedAt=" + this.channelPinnedAt + ")";
    }
}
