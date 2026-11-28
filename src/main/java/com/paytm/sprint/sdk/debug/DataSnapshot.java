package com.paytm.sprint.sdk.debug;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015¨\u0006!"}, d2 = {"Lcom/paytm/sprint/sdk/debug/DataSnapshot;", "", "providers", "", "Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$DataProviderEntry;", "prefetch", "Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$PrefetchTrace;", "pagination", "Lcom/paytm/sprint/sdk/debug/PaginationTraceBuffer$PaginationEntry;", "deactivated", "Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$DeactivatedRow;", "<init>", "(Ljava/util/List;Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$PrefetchTrace;Ljava/util/List;Ljava/util/List;)V", "getProviders", "()Ljava/util/List;", "getPrefetch", "()Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$PrefetchTrace;", "getPagination", "getDeactivated", "isEmpty", "", "()Z", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DataSnapshot {
    public static final int $stable = 8;
    private final List<DataTraceBuffer.DeactivatedRow> deactivated;
    private final List<PaginationTraceBuffer.PaginationEntry> pagination;
    private final DataTraceBuffer.PrefetchTrace prefetch;
    private final List<DataTraceBuffer.DataProviderEntry> providers;

    public DataSnapshot(List<DataTraceBuffer.DataProviderEntry> providers, DataTraceBuffer.PrefetchTrace prefetchTrace, List<PaginationTraceBuffer.PaginationEntry> pagination, List<DataTraceBuffer.DeactivatedRow> deactivated) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        Intrinsics.checkNotNullParameter(deactivated, "deactivated");
        this.providers = providers;
        this.prefetch = prefetchTrace;
        this.pagination = pagination;
        this.deactivated = deactivated;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DataSnapshot copy$default(DataSnapshot dataSnapshot, List list, DataTraceBuffer.PrefetchTrace prefetchTrace, List list2, List list3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = dataSnapshot.providers;
        }
        if ((i10 & 2) != 0) {
            prefetchTrace = dataSnapshot.prefetch;
        }
        if ((i10 & 4) != 0) {
            list2 = dataSnapshot.pagination;
        }
        if ((i10 & 8) != 0) {
            list3 = dataSnapshot.deactivated;
        }
        return dataSnapshot.copy(list, prefetchTrace, list2, list3);
    }

    public final List<DataTraceBuffer.DataProviderEntry> component1() {
        return this.providers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DataTraceBuffer.PrefetchTrace getPrefetch() {
        return this.prefetch;
    }

    public final List<PaginationTraceBuffer.PaginationEntry> component3() {
        return this.pagination;
    }

    public final List<DataTraceBuffer.DeactivatedRow> component4() {
        return this.deactivated;
    }

    public final DataSnapshot copy(List<DataTraceBuffer.DataProviderEntry> providers, DataTraceBuffer.PrefetchTrace prefetch, List<PaginationTraceBuffer.PaginationEntry> pagination, List<DataTraceBuffer.DeactivatedRow> deactivated) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        Intrinsics.checkNotNullParameter(deactivated, "deactivated");
        return new DataSnapshot(providers, prefetch, pagination, deactivated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataSnapshot)) {
            return false;
        }
        DataSnapshot dataSnapshot = (DataSnapshot) other;
        return Intrinsics.areEqual(this.providers, dataSnapshot.providers) && Intrinsics.areEqual(this.prefetch, dataSnapshot.prefetch) && Intrinsics.areEqual(this.pagination, dataSnapshot.pagination) && Intrinsics.areEqual(this.deactivated, dataSnapshot.deactivated);
    }

    public final List<DataTraceBuffer.DeactivatedRow> getDeactivated() {
        return this.deactivated;
    }

    public final List<PaginationTraceBuffer.PaginationEntry> getPagination() {
        return this.pagination;
    }

    public final DataTraceBuffer.PrefetchTrace getPrefetch() {
        return this.prefetch;
    }

    public final List<DataTraceBuffer.DataProviderEntry> getProviders() {
        return this.providers;
    }

    public int hashCode() {
        int iHashCode = this.providers.hashCode() * 31;
        DataTraceBuffer.PrefetchTrace prefetchTrace = this.prefetch;
        return ((((iHashCode + (prefetchTrace == null ? 0 : prefetchTrace.hashCode())) * 31) + this.pagination.hashCode()) * 31) + this.deactivated.hashCode();
    }

    public final boolean isEmpty() {
        return this.providers.isEmpty() && this.prefetch == null && this.pagination.isEmpty() && this.deactivated.isEmpty();
    }

    public String toString() {
        return "DataSnapshot(providers=" + this.providers + ", prefetch=" + this.prefetch + ", pagination=" + this.pagination + ", deactivated=" + this.deactivated + ")";
    }

    public /* synthetic */ DataSnapshot(List list, DataTraceBuffer.PrefetchTrace prefetchTrace, List list2, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, prefetchTrace, list2, (i10 & 8) != 0 ? CollectionsKt.emptyList() : list3);
    }
}
