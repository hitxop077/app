package com.paytm.sprint.sdk.debug;

import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 >2\u00020\u0001:\u0005>?@ABB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0011J'\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0018JC\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010!\u001a\u00020\u001c¢\u0006\u0004\b\"\u0010#J\u0013\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040\u001e¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b'\u0010(J\u0013\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u001e¢\u0006\u0004\b*\u0010%J\r\u0010+\u001a\u00020\u000b¢\u0006\u0004\b+\u0010\u0003R\"\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00040,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u001c\u00101\u001a\b\u0012\u0004\u0012\u00020)0\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\u001c068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0011\u0010=\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006C"}, d2 = {"Lcom/paytm/sprint/sdk/debug/DataTraceBuffer;", "", "<init>", "()V", "Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$DataProviderEntry;", "prev", "next", "", "contentChanged", "(Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$DataProviderEntry;Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$DataProviderEntry;)Z", "entry", "", "trace", "(Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$DataProviderEntry;)V", "", "storeAt", "incrementCoalescing", "(Ljava/lang/String;)V", "incrementReactiveEmission", "storeAtTemplate", "", "rowIndex", "field", "traceDeactivated", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "requested", DataTraceBuffer.STATUS_SEEDED, "failed", "", "durationMs", "", "Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$PrefetchTaskOutcome;", "taskOutcomes", "timestampMs", "tracePrefetch", "(IIIJLjava/util/List;J)V", "snapshotProviders", "()Ljava/util/List;", "Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$PrefetchTrace;", "snapshotPrefetch", "()Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$PrefetchTrace;", "Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$DeactivatedRow;", "snapshotDeactivated", "clear", "", "providers", "Ljava/util/Map;", "_prefetch", "Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$PrefetchTrace;", "deactivated", "Ljava/util/List;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_version", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lkotlinx/coroutines/flow/CWlPQz9u;", "version", "Lkotlinx/coroutines/flow/CWlPQz9u;", "getVersion", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "getSize", "()I", "size", "Companion", "DataProviderEntry", "DeactivatedRow", "PrefetchTaskOutcome", "PrefetchTrace", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DataTraceBuffer {
    private static final int MAX_DEACTIVATED = 50;
    private static final int MAX_ENTRIES = 50;
    public static final String OUTCOME_JOINED_IN_FLIGHT = "joined-in-flight";
    public static final String OUTCOME_OWN_RESOLVE = "own-resolve";
    public static final String OUTCOME_PREFETCHED_SKIP = "prefetched-skip";
    public static final String OUTCOME_REACTIVE = "reactive";
    public static final String STATUS_EMPTY = "empty";
    public static final String STATUS_FAILED = "failed";
    public static final String STATUS_LOADING = "loading";
    public static final String STATUS_PREFETCHED = "prefetched";
    public static final String STATUS_REACTIVE = "reactive";
    public static final String STATUS_SEEDED = "seeded";
    private volatile PrefetchTrace _prefetch;
    private final ItX6BnZf _version;
    private final CWlPQz9u version;
    public static final int $stable = 8;
    private volatile Map<String, DataProviderEntry> providers = MapsKt.emptyMap();
    private volatile List<DeactivatedRow> deactivated = CollectionsKt.emptyList();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b,\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010/\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010 J\t\u00100\u001a\u00020\u000eHÆ\u0003J\t\u00101\u001a\u00020\u000eHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\u000bHÆ\u0003J\u008c\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u00105J\u0013\u00106\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\u000eHÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0015R\u0011\u0010\u0011\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006:"}, d2 = {"Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$DataProviderEntry;", "", "storeAt", "", "sources", "status", "outcomeBranch", "renderMode", "prefetch", "", "resolveDurationMs", "", "cacheHit", "coalescingHits", "", "reactiveEmissions", "lastError", "timestampMs", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Boolean;IILjava/lang/String;J)V", "getStoreAt", "()Ljava/lang/String;", "getSources", "getStatus", "getOutcomeBranch", "getRenderMode", "getPrefetch", "()Z", "getResolveDurationMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCacheHit", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCoalescingHits", "()I", "getReactiveEmissions", "getLastError", "getTimestampMs", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Boolean;IILjava/lang/String;J)Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$DataProviderEntry;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DataProviderEntry {
        public static final int $stable = 0;
        private final Boolean cacheHit;
        private final int coalescingHits;
        private final String lastError;
        private final String outcomeBranch;
        private final boolean prefetch;
        private final int reactiveEmissions;
        private final String renderMode;
        private final Long resolveDurationMs;
        private final String sources;
        private final String status;
        private final String storeAt;
        private final long timestampMs;

        public DataProviderEntry(String storeAt, String sources, String status, String outcomeBranch, String renderMode, boolean z10, Long l10, Boolean bool, int i10, int i11, String str, long j10) {
            Intrinsics.checkNotNullParameter(storeAt, "storeAt");
            Intrinsics.checkNotNullParameter(sources, "sources");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(outcomeBranch, "outcomeBranch");
            Intrinsics.checkNotNullParameter(renderMode, "renderMode");
            this.storeAt = storeAt;
            this.sources = sources;
            this.status = status;
            this.outcomeBranch = outcomeBranch;
            this.renderMode = renderMode;
            this.prefetch = z10;
            this.resolveDurationMs = l10;
            this.cacheHit = bool;
            this.coalescingHits = i10;
            this.reactiveEmissions = i11;
            this.lastError = str;
            this.timestampMs = j10;
        }

        public static /* synthetic */ DataProviderEntry copy$default(DataProviderEntry dataProviderEntry, String str, String str2, String str3, String str4, String str5, boolean z10, Long l10, Boolean bool, int i10, int i11, String str6, long j10, int i12, Object obj) {
            return dataProviderEntry.copy((i12 & 1) != 0 ? dataProviderEntry.storeAt : str, (i12 & 2) != 0 ? dataProviderEntry.sources : str2, (i12 & 4) != 0 ? dataProviderEntry.status : str3, (i12 & 8) != 0 ? dataProviderEntry.outcomeBranch : str4, (i12 & 16) != 0 ? dataProviderEntry.renderMode : str5, (i12 & 32) != 0 ? dataProviderEntry.prefetch : z10, (i12 & 64) != 0 ? dataProviderEntry.resolveDurationMs : l10, (i12 & 128) != 0 ? dataProviderEntry.cacheHit : bool, (i12 & 256) != 0 ? dataProviderEntry.coalescingHits : i10, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? dataProviderEntry.reactiveEmissions : i11, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? dataProviderEntry.lastError : str6, (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? dataProviderEntry.timestampMs : j10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStoreAt() {
            return this.storeAt;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final int getReactiveEmissions() {
            return this.reactiveEmissions;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getLastError() {
            return this.lastError;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final long getTimestampMs() {
            return this.timestampMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSources() {
            return this.sources;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getOutcomeBranch() {
            return this.outcomeBranch;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getRenderMode() {
            return this.renderMode;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getPrefetch() {
            return this.prefetch;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Long getResolveDurationMs() {
            return this.resolveDurationMs;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Boolean getCacheHit() {
            return this.cacheHit;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int getCoalescingHits() {
            return this.coalescingHits;
        }

        public final DataProviderEntry copy(String storeAt, String sources, String status, String outcomeBranch, String renderMode, boolean prefetch, Long resolveDurationMs, Boolean cacheHit, int coalescingHits, int reactiveEmissions, String lastError, long timestampMs) {
            Intrinsics.checkNotNullParameter(storeAt, "storeAt");
            Intrinsics.checkNotNullParameter(sources, "sources");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(outcomeBranch, "outcomeBranch");
            Intrinsics.checkNotNullParameter(renderMode, "renderMode");
            return new DataProviderEntry(storeAt, sources, status, outcomeBranch, renderMode, prefetch, resolveDurationMs, cacheHit, coalescingHits, reactiveEmissions, lastError, timestampMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataProviderEntry)) {
                return false;
            }
            DataProviderEntry dataProviderEntry = (DataProviderEntry) other;
            return Intrinsics.areEqual(this.storeAt, dataProviderEntry.storeAt) && Intrinsics.areEqual(this.sources, dataProviderEntry.sources) && Intrinsics.areEqual(this.status, dataProviderEntry.status) && Intrinsics.areEqual(this.outcomeBranch, dataProviderEntry.outcomeBranch) && Intrinsics.areEqual(this.renderMode, dataProviderEntry.renderMode) && this.prefetch == dataProviderEntry.prefetch && Intrinsics.areEqual(this.resolveDurationMs, dataProviderEntry.resolveDurationMs) && Intrinsics.areEqual(this.cacheHit, dataProviderEntry.cacheHit) && this.coalescingHits == dataProviderEntry.coalescingHits && this.reactiveEmissions == dataProviderEntry.reactiveEmissions && Intrinsics.areEqual(this.lastError, dataProviderEntry.lastError) && this.timestampMs == dataProviderEntry.timestampMs;
        }

        public final Boolean getCacheHit() {
            return this.cacheHit;
        }

        public final int getCoalescingHits() {
            return this.coalescingHits;
        }

        public final String getLastError() {
            return this.lastError;
        }

        public final String getOutcomeBranch() {
            return this.outcomeBranch;
        }

        public final boolean getPrefetch() {
            return this.prefetch;
        }

        public final int getReactiveEmissions() {
            return this.reactiveEmissions;
        }

        public final String getRenderMode() {
            return this.renderMode;
        }

        public final Long getResolveDurationMs() {
            return this.resolveDurationMs;
        }

        public final String getSources() {
            return this.sources;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getStoreAt() {
            return this.storeAt;
        }

        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.storeAt.hashCode() * 31) + this.sources.hashCode()) * 31) + this.status.hashCode()) * 31) + this.outcomeBranch.hashCode()) * 31) + this.renderMode.hashCode()) * 31) + Boolean.hashCode(this.prefetch)) * 31;
            Long l10 = this.resolveDurationMs;
            int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
            Boolean bool = this.cacheHit;
            int iHashCode3 = (((((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31) + Integer.hashCode(this.coalescingHits)) * 31) + Integer.hashCode(this.reactiveEmissions)) * 31;
            String str = this.lastError;
            return ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + Long.hashCode(this.timestampMs);
        }

        public String toString() {
            return "DataProviderEntry(storeAt=" + this.storeAt + ", sources=" + this.sources + aOrlEQzSQza.aCXPMtS + this.status + ", outcomeBranch=" + this.outcomeBranch + ", renderMode=" + this.renderMode + ", prefetch=" + this.prefetch + ", resolveDurationMs=" + this.resolveDurationMs + ", cacheHit=" + this.cacheHit + ", coalescingHits=" + this.coalescingHits + ", reactiveEmissions=" + this.reactiveEmissions + ", lastError=" + this.lastError + ", timestampMs=" + this.timestampMs + ")";
        }

        public /* synthetic */ DataProviderEntry(String str, String str2, String str3, String str4, String str5, boolean z10, Long l10, Boolean bool, int i10, int i11, String str6, long j10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i12 & 8) != 0 ? DataTraceBuffer.OUTCOME_OWN_RESOLVE : str4, str5, z10, (i12 & 64) != 0 ? null : l10, (i12 & 128) != 0 ? null : bool, (i12 & 256) != 0 ? 0 : i10, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? 0 : i11, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str6, j10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003JK\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013¨\u0006$"}, d2 = {"Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$PrefetchTrace;", "", "requested", "", DataTraceBuffer.STATUS_SEEDED, "failed", "durationMs", "", "taskOutcomes", "", "Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$PrefetchTaskOutcome;", "timestampMs", "<init>", "(IIIJLjava/util/List;J)V", "getRequested", "()I", "getSeeded", "getFailed", "getDurationMs", "()J", "getTaskOutcomes", "()Ljava/util/List;", "getTimestampMs", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PrefetchTrace {
        public static final int $stable = 8;
        private final long durationMs;
        private final int failed;
        private final int requested;
        private final int seeded;
        private final List<PrefetchTaskOutcome> taskOutcomes;
        private final long timestampMs;

        public PrefetchTrace(int i10, int i11, int i12, long j10, List<PrefetchTaskOutcome> taskOutcomes, long j11) {
            Intrinsics.checkNotNullParameter(taskOutcomes, "taskOutcomes");
            this.requested = i10;
            this.seeded = i11;
            this.failed = i12;
            this.durationMs = j10;
            this.taskOutcomes = taskOutcomes;
            this.timestampMs = j11;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PrefetchTrace copy$default(PrefetchTrace prefetchTrace, int i10, int i11, int i12, long j10, List list, long j11, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                i10 = prefetchTrace.requested;
            }
            if ((i13 & 2) != 0) {
                i11 = prefetchTrace.seeded;
            }
            if ((i13 & 4) != 0) {
                i12 = prefetchTrace.failed;
            }
            if ((i13 & 8) != 0) {
                j10 = prefetchTrace.durationMs;
            }
            if ((i13 & 16) != 0) {
                list = prefetchTrace.taskOutcomes;
            }
            if ((i13 & 32) != 0) {
                j11 = prefetchTrace.timestampMs;
            }
            List list2 = list;
            long j12 = j10;
            int i14 = i12;
            return prefetchTrace.copy(i10, i11, i14, j12, list2, j11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getRequested() {
            return this.requested;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSeeded() {
            return this.seeded;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getFailed() {
            return this.failed;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getDurationMs() {
            return this.durationMs;
        }

        public final List<PrefetchTaskOutcome> component5() {
            return this.taskOutcomes;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public final PrefetchTrace copy(int requested, int seeded, int failed, long durationMs, List<PrefetchTaskOutcome> taskOutcomes, long timestampMs) {
            Intrinsics.checkNotNullParameter(taskOutcomes, "taskOutcomes");
            return new PrefetchTrace(requested, seeded, failed, durationMs, taskOutcomes, timestampMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrefetchTrace)) {
                return false;
            }
            PrefetchTrace prefetchTrace = (PrefetchTrace) other;
            return this.requested == prefetchTrace.requested && this.seeded == prefetchTrace.seeded && this.failed == prefetchTrace.failed && this.durationMs == prefetchTrace.durationMs && Intrinsics.areEqual(this.taskOutcomes, prefetchTrace.taskOutcomes) && this.timestampMs == prefetchTrace.timestampMs;
        }

        public final long getDurationMs() {
            return this.durationMs;
        }

        public final int getFailed() {
            return this.failed;
        }

        public final int getRequested() {
            return this.requested;
        }

        public final int getSeeded() {
            return this.seeded;
        }

        public final List<PrefetchTaskOutcome> getTaskOutcomes() {
            return this.taskOutcomes;
        }

        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.requested) * 31) + Integer.hashCode(this.seeded)) * 31) + Integer.hashCode(this.failed)) * 31) + Long.hashCode(this.durationMs)) * 31) + this.taskOutcomes.hashCode()) * 31) + Long.hashCode(this.timestampMs);
        }

        public String toString() {
            return "PrefetchTrace(requested=" + this.requested + ", seeded=" + this.seeded + ", failed=" + this.failed + ", durationMs=" + this.durationMs + ", taskOutcomes=" + this.taskOutcomes + ", timestampMs=" + this.timestampMs + ")";
        }
    }

    public DataTraceBuffer() {
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(0L);
        this._version = itX6BnZfEszJ2B0a;
        this.version = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
    }

    private final boolean contentChanged(DataProviderEntry prev, DataProviderEntry next) {
        return (Intrinsics.areEqual(prev.getStatus(), next.getStatus()) && Intrinsics.areEqual(prev.getOutcomeBranch(), next.getOutcomeBranch()) && Intrinsics.areEqual(prev.getSources(), next.getSources()) && Intrinsics.areEqual(prev.getRenderMode(), next.getRenderMode()) && prev.getPrefetch() == next.getPrefetch() && Intrinsics.areEqual(prev.getResolveDurationMs(), next.getResolveDurationMs()) && Intrinsics.areEqual(prev.getCacheHit(), next.getCacheHit()) && prev.getCoalescingHits() == next.getCoalescingHits() && prev.getReactiveEmissions() == next.getReactiveEmissions() && Intrinsics.areEqual(prev.getLastError(), next.getLastError())) ? false : true;
    }

    public final void clear() {
        if (this.providers.isEmpty() && this._prefetch == null && this.deactivated.isEmpty()) {
            return;
        }
        this.providers = MapsKt.emptyMap();
        this._prefetch = null;
        this.deactivated = CollectionsKt.emptyList();
        ItX6BnZf itX6BnZf = this._version;
        itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
    }

    public final int getSize() {
        return this.providers.size();
    }

    public final CWlPQz9u getVersion() {
        return this.version;
    }

    public final void incrementCoalescing(String storeAt) {
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        DataProviderEntry dataProviderEntry = this.providers.get(storeAt);
        if (dataProviderEntry == null) {
            return;
        }
        HashMap map = new HashMap(this.providers);
        map.put(storeAt, DataProviderEntry.copy$default(dataProviderEntry, null, null, null, null, null, false, null, null, dataProviderEntry.getCoalescingHits() + 1, 0, null, 0L, 3839, null));
        this.providers = map;
        ItX6BnZf itX6BnZf = this._version;
        itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
    }

    public final void incrementReactiveEmission(String storeAt) {
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        DataProviderEntry dataProviderEntry = this.providers.get(storeAt);
        if (dataProviderEntry == null) {
            return;
        }
        HashMap map = new HashMap(this.providers);
        map.put(storeAt, DataProviderEntry.copy$default(dataProviderEntry, null, null, null, null, null, false, null, null, 0, dataProviderEntry.getReactiveEmissions() + 1, null, dataProviderEntry.getTimestampMs(), 1535, null));
        this.providers = map;
        ItX6BnZf itX6BnZf = this._version;
        itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
    }

    public final List<DeactivatedRow> snapshotDeactivated() {
        return this.deactivated;
    }

    /* JADX INFO: renamed from: snapshotPrefetch, reason: from getter */
    public final PrefetchTrace get_prefetch() {
        return this._prefetch;
    }

    public final List<DataProviderEntry> snapshotProviders() {
        return CollectionsKt.sortedWith(this.providers.values(), new Comparator() { // from class: com.paytm.sprint.sdk.debug.DataTraceBuffer$snapshotProviders$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return ComparisonsKt.compareValues(Long.valueOf(((DataTraceBuffer.DataProviderEntry) t11).getTimestampMs()), Long.valueOf(((DataTraceBuffer.DataProviderEntry) t10).getTimestampMs()));
            }
        });
    }

    public final void trace(DataProviderEntry entry) {
        DataProviderEntry dataProviderEntry;
        HashMap map;
        DataProviderEntry dataProviderEntryCopy$default;
        Object next;
        Intrinsics.checkNotNullParameter(entry, "entry");
        String storeAt = entry.getStoreAt();
        DataProviderEntry dataProviderEntry2 = this.providers.get(storeAt);
        HashMap map2 = new HashMap(this.providers);
        if (dataProviderEntry2 != null) {
            dataProviderEntry = dataProviderEntry2;
            map = map2;
            dataProviderEntryCopy$default = DataProviderEntry.copy$default(entry, null, null, null, null, null, false, null, null, Math.max(entry.getCoalescingHits(), dataProviderEntry2.getCoalescingHits()), Math.max(entry.getReactiveEmissions(), dataProviderEntry2.getReactiveEmissions()), null, 0L, 3327, null);
        } else {
            dataProviderEntry = dataProviderEntry2;
            map = map2;
            dataProviderEntryCopy$default = entry;
        }
        map.put(storeAt, dataProviderEntryCopy$default);
        if (map.size() > 50) {
            Collection collectionValues = map.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator it2 = collectionValues.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    long timestampMs = ((DataProviderEntry) next).getTimestampMs();
                    do {
                        Object next2 = it2.next();
                        long timestampMs2 = ((DataProviderEntry) next2).getTimestampMs();
                        if (timestampMs > timestampMs2) {
                            next = next2;
                            timestampMs = timestampMs2;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next = null;
            }
            DataProviderEntry dataProviderEntry3 = (DataProviderEntry) next;
            String storeAt2 = dataProviderEntry3 != null ? dataProviderEntry3.getStoreAt() : null;
            if (storeAt2 != null && !Intrinsics.areEqual(storeAt2, storeAt)) {
                map.remove(storeAt2);
            }
        }
        this.providers = map;
        DataProviderEntry dataProviderEntry4 = dataProviderEntry;
        if (dataProviderEntry4 == null || contentChanged(dataProviderEntry4, dataProviderEntryCopy$default)) {
            ItX6BnZf itX6BnZf = this._version;
            itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
        }
    }

    public final void traceDeactivated(String storeAtTemplate, Integer rowIndex, String field) {
        Pair pair;
        Intrinsics.checkNotNullParameter(storeAtTemplate, "storeAtTemplate");
        Intrinsics.checkNotNullParameter(field, "field");
        List<DeactivatedRow> listDropLast = this.deactivated;
        Iterator<DeactivatedRow> it2 = listDropLast.iterator();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i11 = -1;
                break;
            }
            DeactivatedRow next = it2.next();
            if (Intrinsics.areEqual(next.getStoreAtTemplate(), storeAtTemplate) && Intrinsics.areEqual(next.getRowIndex(), rowIndex) && Intrinsics.areEqual(next.getField(), field)) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            DeactivatedRow deactivatedRow = listDropLast.get(i11);
            List listListOf = CollectionsKt.listOf(DeactivatedRow.copy$default(deactivatedRow, null, null, null, deactivatedRow.getCount() + 1, 7, null));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listDropLast) {
                int i12 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (i10 != i11) {
                    arrayList.add(obj);
                }
                i10 = i12;
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList), Boolean.FALSE);
        } else {
            if (listDropLast.size() >= 50) {
                listDropLast = CollectionsKt.dropLast(listDropLast, 1);
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) CollectionsKt.listOf(new DeactivatedRow(storeAtTemplate, rowIndex, field, 0, 8, null)), (Iterable) listDropLast), Boolean.TRUE);
        }
        List<DeactivatedRow> list = (List) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        this.deactivated = list;
        if (zBooleanValue) {
            ItX6BnZf itX6BnZf = this._version;
            itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
        }
    }

    public final void tracePrefetch(int requested, int seeded, int failed, long durationMs, List<PrefetchTaskOutcome> taskOutcomes, long timestampMs) {
        Intrinsics.checkNotNullParameter(taskOutcomes, "taskOutcomes");
        this._prefetch = new PrefetchTrace(requested, seeded, failed, durationMs, taskOutcomes, timestampMs);
        ItX6BnZf itX6BnZf = this._version;
        itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J8\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$DeactivatedRow;", "", "storeAtTemplate", "", "rowIndex", "", "field", "count", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;I)V", "getStoreAtTemplate", "()Ljava/lang/String;", "getRowIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getField", "getCount", "()I", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;I)Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$DeactivatedRow;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DeactivatedRow {
        public static final int $stable = 0;
        private final int count;
        private final String field;
        private final Integer rowIndex;
        private final String storeAtTemplate;

        public DeactivatedRow(String storeAtTemplate, Integer num, String field, int i10) {
            Intrinsics.checkNotNullParameter(storeAtTemplate, "storeAtTemplate");
            Intrinsics.checkNotNullParameter(field, "field");
            this.storeAtTemplate = storeAtTemplate;
            this.rowIndex = num;
            this.field = field;
            this.count = i10;
        }

        public static /* synthetic */ DeactivatedRow copy$default(DeactivatedRow deactivatedRow, String str, Integer num, String str2, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = deactivatedRow.storeAtTemplate;
            }
            if ((i11 & 2) != 0) {
                num = deactivatedRow.rowIndex;
            }
            if ((i11 & 4) != 0) {
                str2 = deactivatedRow.field;
            }
            if ((i11 & 8) != 0) {
                i10 = deactivatedRow.count;
            }
            return deactivatedRow.copy(str, num, str2, i10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStoreAtTemplate() {
            return this.storeAtTemplate;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getRowIndex() {
            return this.rowIndex;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getField() {
            return this.field;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        public final DeactivatedRow copy(String storeAtTemplate, Integer rowIndex, String field, int count) {
            Intrinsics.checkNotNullParameter(storeAtTemplate, "storeAtTemplate");
            Intrinsics.checkNotNullParameter(field, "field");
            return new DeactivatedRow(storeAtTemplate, rowIndex, field, count);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeactivatedRow)) {
                return false;
            }
            DeactivatedRow deactivatedRow = (DeactivatedRow) other;
            return Intrinsics.areEqual(this.storeAtTemplate, deactivatedRow.storeAtTemplate) && Intrinsics.areEqual(this.rowIndex, deactivatedRow.rowIndex) && Intrinsics.areEqual(this.field, deactivatedRow.field) && this.count == deactivatedRow.count;
        }

        public final int getCount() {
            return this.count;
        }

        public final String getField() {
            return this.field;
        }

        public final Integer getRowIndex() {
            return this.rowIndex;
        }

        public final String getStoreAtTemplate() {
            return this.storeAtTemplate;
        }

        public int hashCode() {
            int iHashCode = this.storeAtTemplate.hashCode() * 31;
            Integer num = this.rowIndex;
            return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.field.hashCode()) * 31) + Integer.hashCode(this.count);
        }

        public String toString() {
            return "DeactivatedRow(storeAtTemplate=" + this.storeAtTemplate + ", rowIndex=" + this.rowIndex + ", field=" + this.field + ", count=" + this.count + ")";
        }

        public /* synthetic */ DeactivatedRow(String str, Integer num, String str2, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, num, str2, (i11 & 8) != 0 ? 1 : i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/debug/DataTraceBuffer$PrefetchTaskOutcome;", "", "storeAt", "", "result", "errorMessage", "skipReresolve", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getStoreAt", "()Ljava/lang/String;", "getResult", "getErrorMessage", "getSkipReresolve", "()Z", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PrefetchTaskOutcome {
        public static final int $stable = 0;
        private final String errorMessage;
        private final String result;
        private final boolean skipReresolve;
        private final String storeAt;

        public PrefetchTaskOutcome(String storeAt, String result, String str, boolean z10) {
            Intrinsics.checkNotNullParameter(storeAt, "storeAt");
            Intrinsics.checkNotNullParameter(result, "result");
            this.storeAt = storeAt;
            this.result = result;
            this.errorMessage = str;
            this.skipReresolve = z10;
        }

        public static /* synthetic */ PrefetchTaskOutcome copy$default(PrefetchTaskOutcome prefetchTaskOutcome, String str, String str2, String str3, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = prefetchTaskOutcome.storeAt;
            }
            if ((i10 & 2) != 0) {
                str2 = prefetchTaskOutcome.result;
            }
            if ((i10 & 4) != 0) {
                str3 = prefetchTaskOutcome.errorMessage;
            }
            if ((i10 & 8) != 0) {
                z10 = prefetchTaskOutcome.skipReresolve;
            }
            return prefetchTaskOutcome.copy(str, str2, str3, z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStoreAt() {
            return this.storeAt;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getSkipReresolve() {
            return this.skipReresolve;
        }

        public final PrefetchTaskOutcome copy(String storeAt, String result, String errorMessage, boolean skipReresolve) {
            Intrinsics.checkNotNullParameter(storeAt, "storeAt");
            Intrinsics.checkNotNullParameter(result, "result");
            return new PrefetchTaskOutcome(storeAt, result, errorMessage, skipReresolve);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrefetchTaskOutcome)) {
                return false;
            }
            PrefetchTaskOutcome prefetchTaskOutcome = (PrefetchTaskOutcome) other;
            return Intrinsics.areEqual(this.storeAt, prefetchTaskOutcome.storeAt) && Intrinsics.areEqual(this.result, prefetchTaskOutcome.result) && Intrinsics.areEqual(this.errorMessage, prefetchTaskOutcome.errorMessage) && this.skipReresolve == prefetchTaskOutcome.skipReresolve;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final String getResult() {
            return this.result;
        }

        public final boolean getSkipReresolve() {
            return this.skipReresolve;
        }

        public final String getStoreAt() {
            return this.storeAt;
        }

        public int hashCode() {
            int iHashCode = ((this.storeAt.hashCode() * 31) + this.result.hashCode()) * 31;
            String str = this.errorMessage;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.skipReresolve);
        }

        public String toString() {
            return "PrefetchTaskOutcome(storeAt=" + this.storeAt + ", result=" + this.result + ", errorMessage=" + this.errorMessage + ", skipReresolve=" + this.skipReresolve + ")";
        }

        public /* synthetic */ PrefetchTaskOutcome(String str, String str2, String str3, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? false : z10);
        }
    }
}
