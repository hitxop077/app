package com.paytm.android.chat.bean;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000eJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/paytm/android/chat/bean/DBPinnedChannelData;", "", "channelUrl", "", "isPinned", "", "channelPinnedAt", "", "<init>", "(Ljava/lang/String;ZLjava/lang/Long;)V", "getChannelUrl", "()Ljava/lang/String;", "()Z", "getChannelPinnedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;ZLjava/lang/Long;)Lcom/paytm/android/chat/bean/DBPinnedChannelData;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DBPinnedChannelData {
    public static final int $stable = 0;
    private final Long channelPinnedAt;
    private final String channelUrl;
    private final boolean isPinned;

    public DBPinnedChannelData(String channelUrl, boolean z10, Long l10) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        this.channelUrl = channelUrl;
        this.isPinned = z10;
        this.channelPinnedAt = l10;
    }

    public static /* synthetic */ DBPinnedChannelData copy$default(DBPinnedChannelData dBPinnedChannelData, String str, boolean z10, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dBPinnedChannelData.channelUrl;
        }
        if ((i10 & 2) != 0) {
            z10 = dBPinnedChannelData.isPinned;
        }
        if ((i10 & 4) != 0) {
            l10 = dBPinnedChannelData.channelPinnedAt;
        }
        return dBPinnedChannelData.copy(str, z10, l10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChannelUrl() {
        return this.channelUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsPinned() {
        return this.isPinned;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getChannelPinnedAt() {
        return this.channelPinnedAt;
    }

    public final DBPinnedChannelData copy(String channelUrl, boolean isPinned, Long channelPinnedAt) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        return new DBPinnedChannelData(channelUrl, isPinned, channelPinnedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DBPinnedChannelData)) {
            return false;
        }
        DBPinnedChannelData dBPinnedChannelData = (DBPinnedChannelData) other;
        return Intrinsics.areEqual(this.channelUrl, dBPinnedChannelData.channelUrl) && this.isPinned == dBPinnedChannelData.isPinned && Intrinsics.areEqual(this.channelPinnedAt, dBPinnedChannelData.channelPinnedAt);
    }

    public final Long getChannelPinnedAt() {
        return this.channelPinnedAt;
    }

    public final String getChannelUrl() {
        return this.channelUrl;
    }

    public int hashCode() {
        int iHashCode = ((this.channelUrl.hashCode() * 31) + Boolean.hashCode(this.isPinned)) * 31;
        Long l10 = this.channelPinnedAt;
        return iHashCode + (l10 == null ? 0 : l10.hashCode());
    }

    public final boolean isPinned() {
        return this.isPinned;
    }

    public String toString() {
        return "DBPinnedChannelData(channelUrl=" + this.channelUrl + ", isPinned=" + this.isPinned + ", channelPinnedAt=" + this.channelPinnedAt + ")";
    }
}
