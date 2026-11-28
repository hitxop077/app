package com.paytm.sprint.sdk.debug;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001eB3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0012HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/paytm/sprint/sdk/debug/AnalyticsSnapshot;", "", "emitted", "", "Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry;", "gated", "perEmitKey", "Lcom/paytm/sprint/sdk/debug/AnalyticsSnapshot$EmitKeyCounter;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getEmitted", "()Ljava/util/List;", "getGated", "getPerEmitKey", "isEmpty", "", "()Z", "totalGated", "", "getTotalGated", "()I", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "EmitKeyCounter", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AnalyticsSnapshot {
    public static final int $stable = 8;
    private final List<AnalyticsTraceEntry> emitted;
    private final List<AnalyticsTraceEntry> gated;
    private final List<EmitKeyCounter> perEmitKey;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/paytm/sprint/sdk/debug/AnalyticsSnapshot$EmitKeyCounter;", "", "key", "", "emitted", "", "dropped", "<init>", "(Ljava/lang/String;II)V", "getKey", "()Ljava/lang/String;", "getEmitted", "()I", "getDropped", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class EmitKeyCounter {
        public static final int $stable = 0;
        private final int dropped;
        private final int emitted;
        private final String key;

        public EmitKeyCounter(String key, int i10, int i11) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.key = key;
            this.emitted = i10;
            this.dropped = i11;
        }

        public static /* synthetic */ EmitKeyCounter copy$default(EmitKeyCounter emitKeyCounter, String str, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                str = emitKeyCounter.key;
            }
            if ((i12 & 2) != 0) {
                i10 = emitKeyCounter.emitted;
            }
            if ((i12 & 4) != 0) {
                i11 = emitKeyCounter.dropped;
            }
            return emitKeyCounter.copy(str, i10, i11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getEmitted() {
            return this.emitted;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getDropped() {
            return this.dropped;
        }

        public final EmitKeyCounter copy(String key, int emitted, int dropped) {
            Intrinsics.checkNotNullParameter(key, "key");
            return new EmitKeyCounter(key, emitted, dropped);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmitKeyCounter)) {
                return false;
            }
            EmitKeyCounter emitKeyCounter = (EmitKeyCounter) other;
            return Intrinsics.areEqual(this.key, emitKeyCounter.key) && this.emitted == emitKeyCounter.emitted && this.dropped == emitKeyCounter.dropped;
        }

        public final int getDropped() {
            return this.dropped;
        }

        public final int getEmitted() {
            return this.emitted;
        }

        public final String getKey() {
            return this.key;
        }

        public int hashCode() {
            return (((this.key.hashCode() * 31) + Integer.hashCode(this.emitted)) * 31) + Integer.hashCode(this.dropped);
        }

        public String toString() {
            return "EmitKeyCounter(key=" + this.key + ", emitted=" + this.emitted + ", dropped=" + this.dropped + ")";
        }
    }

    public AnalyticsSnapshot(List<AnalyticsTraceEntry> emitted, List<AnalyticsTraceEntry> gated, List<EmitKeyCounter> perEmitKey) {
        Intrinsics.checkNotNullParameter(emitted, "emitted");
        Intrinsics.checkNotNullParameter(gated, "gated");
        Intrinsics.checkNotNullParameter(perEmitKey, "perEmitKey");
        this.emitted = emitted;
        this.gated = gated;
        this.perEmitKey = perEmitKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnalyticsSnapshot copy$default(AnalyticsSnapshot analyticsSnapshot, List list, List list2, List list3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = analyticsSnapshot.emitted;
        }
        if ((i10 & 2) != 0) {
            list2 = analyticsSnapshot.gated;
        }
        if ((i10 & 4) != 0) {
            list3 = analyticsSnapshot.perEmitKey;
        }
        return analyticsSnapshot.copy(list, list2, list3);
    }

    public final List<AnalyticsTraceEntry> component1() {
        return this.emitted;
    }

    public final List<AnalyticsTraceEntry> component2() {
        return this.gated;
    }

    public final List<EmitKeyCounter> component3() {
        return this.perEmitKey;
    }

    public final AnalyticsSnapshot copy(List<AnalyticsTraceEntry> emitted, List<AnalyticsTraceEntry> gated, List<EmitKeyCounter> perEmitKey) {
        Intrinsics.checkNotNullParameter(emitted, "emitted");
        Intrinsics.checkNotNullParameter(gated, "gated");
        Intrinsics.checkNotNullParameter(perEmitKey, "perEmitKey");
        return new AnalyticsSnapshot(emitted, gated, perEmitKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsSnapshot)) {
            return false;
        }
        AnalyticsSnapshot analyticsSnapshot = (AnalyticsSnapshot) other;
        return Intrinsics.areEqual(this.emitted, analyticsSnapshot.emitted) && Intrinsics.areEqual(this.gated, analyticsSnapshot.gated) && Intrinsics.areEqual(this.perEmitKey, analyticsSnapshot.perEmitKey);
    }

    public final List<AnalyticsTraceEntry> getEmitted() {
        return this.emitted;
    }

    public final List<AnalyticsTraceEntry> getGated() {
        return this.gated;
    }

    public final List<EmitKeyCounter> getPerEmitKey() {
        return this.perEmitKey;
    }

    public final int getTotalGated() {
        Iterator<T> it2 = this.gated.iterator();
        int count = 0;
        while (it2.hasNext()) {
            count += ((AnalyticsTraceEntry) it2.next()).getCount();
        }
        return count;
    }

    public int hashCode() {
        return (((this.emitted.hashCode() * 31) + this.gated.hashCode()) * 31) + this.perEmitKey.hashCode();
    }

    public final boolean isEmpty() {
        return this.emitted.isEmpty() && this.gated.isEmpty();
    }

    public String toString() {
        return "AnalyticsSnapshot(emitted=" + this.emitted + ", gated=" + this.gated + ", perEmitKey=" + this.perEmitKey + ")";
    }

    public /* synthetic */ AnalyticsSnapshot(List list, List list2, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, (i10 & 4) != 0 ? CollectionsKt.emptyList() : list3);
    }
}
