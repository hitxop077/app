package com.paytm.sprint.sdk.debug;

import Ac.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\tHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/paytm/sprint/sdk/debug/DebugEvent;", "", "timestampMs", "", Item.KEY_TAG, "", "message", "level", "count", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getTimestampMs", "()J", "getTag", "()Ljava/lang/String;", "getMessage", "getLevel", "getCount", "()I", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DebugEvent {
    public static final int $stable = 0;
    private final int count;
    private final String level;
    private final String message;
    private final String tag;
    private final long timestampMs;

    public DebugEvent(long j10, String tag, String message, String level, int i10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(level, "level");
        this.timestampMs = j10;
        this.tag = tag;
        this.message = message;
        this.level = level;
        this.count = i10;
    }

    public static /* synthetic */ DebugEvent copy$default(DebugEvent debugEvent, long j10, String str, String str2, String str3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j10 = debugEvent.timestampMs;
        }
        long j11 = j10;
        if ((i11 & 2) != 0) {
            str = debugEvent.tag;
        }
        String str4 = str;
        if ((i11 & 4) != 0) {
            str2 = debugEvent.message;
        }
        String str5 = str2;
        if ((i11 & 8) != 0) {
            str3 = debugEvent.level;
        }
        String str6 = str3;
        if ((i11 & 16) != 0) {
            i10 = debugEvent.count;
        }
        return debugEvent.copy(j11, str4, str5, str6, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimestampMs() {
        return this.timestampMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLevel() {
        return this.level;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    public final DebugEvent copy(long timestampMs, String tag, String message, String level, int count) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(level, "level");
        return new DebugEvent(timestampMs, tag, message, level, count);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DebugEvent)) {
            return false;
        }
        DebugEvent debugEvent = (DebugEvent) other;
        return this.timestampMs == debugEvent.timestampMs && Intrinsics.areEqual(this.tag, debugEvent.tag) && Intrinsics.areEqual(this.message, debugEvent.message) && Intrinsics.areEqual(this.level, debugEvent.level) && this.count == debugEvent.count;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getLevel() {
        return this.level;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTag() {
        return this.tag;
    }

    public final long getTimestampMs() {
        return this.timestampMs;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.timestampMs) * 31) + this.tag.hashCode()) * 31) + this.message.hashCode()) * 31) + this.level.hashCode()) * 31) + Integer.hashCode(this.count);
    }

    public String toString() {
        return "DebugEvent(timestampMs=" + this.timestampMs + ", tag=" + this.tag + ", message=" + this.message + ", level=" + this.level + ", count=" + this.count + ")";
    }

    public /* synthetic */ DebugEvent(long j10, String str, String str2, String str3, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, str, str2, (i11 & 8) != 0 ? RFQ3AA8.GTM_KEY_BUS_SEAT_SELECTION_SCREEN_INFO : str3, (i11 & 16) != 0 ? 1 : i10);
    }
}
