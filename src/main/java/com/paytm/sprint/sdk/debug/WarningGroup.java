package com.paytm.sprint.sdk.debug;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/paytm/sprint/sdk/debug/WarningGroup;", "", Item.KEY_TAG, "", "isError", "", "count", "", "latestMessage", "latestTimestampMs", "", "<init>", "(Ljava/lang/String;ZILjava/lang/String;J)V", "getTag", "()Ljava/lang/String;", "()Z", "getCount", "()I", "getLatestMessage", "getLatestTimestampMs", "()J", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WarningGroup {
    public static final int $stable = 0;
    private final int count;
    private final boolean isError;
    private final String latestMessage;
    private final long latestTimestampMs;
    private final String tag;

    public WarningGroup(String tag, boolean z10, int i10, String latestMessage, long j10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(latestMessage, "latestMessage");
        this.tag = tag;
        this.isError = z10;
        this.count = i10;
        this.latestMessage = latestMessage;
        this.latestTimestampMs = j10;
    }

    public static /* synthetic */ WarningGroup copy$default(WarningGroup warningGroup, String str, boolean z10, int i10, String str2, long j10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = warningGroup.tag;
        }
        if ((i11 & 2) != 0) {
            z10 = warningGroup.isError;
        }
        if ((i11 & 4) != 0) {
            i10 = warningGroup.count;
        }
        if ((i11 & 8) != 0) {
            str2 = warningGroup.latestMessage;
        }
        if ((i11 & 16) != 0) {
            j10 = warningGroup.latestTimestampMs;
        }
        long j11 = j10;
        return warningGroup.copy(str, z10, i10, str2, j11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsError() {
        return this.isError;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLatestMessage() {
        return this.latestMessage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getLatestTimestampMs() {
        return this.latestTimestampMs;
    }

    public final WarningGroup copy(String tag, boolean isError, int count, String latestMessage, long latestTimestampMs) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(latestMessage, "latestMessage");
        return new WarningGroup(tag, isError, count, latestMessage, latestTimestampMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WarningGroup)) {
            return false;
        }
        WarningGroup warningGroup = (WarningGroup) other;
        return Intrinsics.areEqual(this.tag, warningGroup.tag) && this.isError == warningGroup.isError && this.count == warningGroup.count && Intrinsics.areEqual(this.latestMessage, warningGroup.latestMessage) && this.latestTimestampMs == warningGroup.latestTimestampMs;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getLatestMessage() {
        return this.latestMessage;
    }

    public final long getLatestTimestampMs() {
        return this.latestTimestampMs;
    }

    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        return (((((((this.tag.hashCode() * 31) + Boolean.hashCode(this.isError)) * 31) + Integer.hashCode(this.count)) * 31) + this.latestMessage.hashCode()) * 31) + Long.hashCode(this.latestTimestampMs);
    }

    public final boolean isError() {
        return this.isError;
    }

    public String toString() {
        return "WarningGroup(tag=" + this.tag + ", isError=" + this.isError + ", count=" + this.count + ", latestMessage=" + this.latestMessage + ", latestTimestampMs=" + this.latestTimestampMs + ")";
    }
}
