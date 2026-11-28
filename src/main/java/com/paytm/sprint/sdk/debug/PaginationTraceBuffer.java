package com.paytm.sprint.sdk.debug;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0003R\"\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00040\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001d\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/paytm/sprint/sdk/debug/PaginationTraceBuffer;", "", "<init>", "()V", "Lcom/paytm/sprint/sdk/debug/PaginationTraceBuffer$PaginationEntry;", "entry", "", "record", "(Lcom/paytm/sprint/sdk/debug/PaginationTraceBuffer$PaginationEntry;)V", "", "snapshot", "()Ljava/util/List;", "clear", "", "", "entries", "Ljava/util/Map;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "", "_version", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lkotlinx/coroutines/flow/CWlPQz9u;", "version", "Lkotlinx/coroutines/flow/CWlPQz9u;", "getVersion", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "", "getSize", "()I", "size", "PaginationEntry", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaginationTraceBuffer {
    public static final int $stable = 8;
    private final ItX6BnZf _version;
    private volatile Map<String, PaginationEntry> entries = MapsKt.emptyMap();
    private final CWlPQz9u version;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u000eHÆ\u0003Je\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010'\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0005HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lcom/paytm/sprint/sdk/debug/PaginationTraceBuffer$PaginationEntry;", "", WXOAuthModule.OPEN_URL_PARAM_KEY_LIST_ID, "", "currentPage", "", "endReachedFires", "itemsAppended", "lastBatchSize", "mergeMode", "isTerminal", "", "errorMessage", "timestampMs", "", "<init>", "(Ljava/lang/String;IIIILjava/lang/String;ZLjava/lang/String;J)V", "getListId", "()Ljava/lang/String;", "getCurrentPage", "()I", "getEndReachedFires", "getItemsAppended", "getLastBatchSize", "getMergeMode", "()Z", "getErrorMessage", "getTimestampMs", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PaginationEntry {
        public static final int $stable = 0;
        private final int currentPage;
        private final int endReachedFires;
        private final String errorMessage;
        private final boolean isTerminal;
        private final int itemsAppended;
        private final int lastBatchSize;
        private final String listId;
        private final String mergeMode;
        private final long timestampMs;

        public PaginationEntry(String listId, int i10, int i11, int i12, int i13, String mergeMode, boolean z10, String str, long j10) {
            Intrinsics.checkNotNullParameter(listId, "listId");
            Intrinsics.checkNotNullParameter(mergeMode, "mergeMode");
            this.listId = listId;
            this.currentPage = i10;
            this.endReachedFires = i11;
            this.itemsAppended = i12;
            this.lastBatchSize = i13;
            this.mergeMode = mergeMode;
            this.isTerminal = z10;
            this.errorMessage = str;
            this.timestampMs = j10;
        }

        public static /* synthetic */ PaginationEntry copy$default(PaginationEntry paginationEntry, String str, int i10, int i11, int i12, int i13, String str2, boolean z10, String str3, long j10, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = paginationEntry.listId;
            }
            if ((i14 & 2) != 0) {
                i10 = paginationEntry.currentPage;
            }
            if ((i14 & 4) != 0) {
                i11 = paginationEntry.endReachedFires;
            }
            if ((i14 & 8) != 0) {
                i12 = paginationEntry.itemsAppended;
            }
            if ((i14 & 16) != 0) {
                i13 = paginationEntry.lastBatchSize;
            }
            if ((i14 & 32) != 0) {
                str2 = paginationEntry.mergeMode;
            }
            if ((i14 & 64) != 0) {
                z10 = paginationEntry.isTerminal;
            }
            if ((i14 & 128) != 0) {
                str3 = paginationEntry.errorMessage;
            }
            if ((i14 & 256) != 0) {
                j10 = paginationEntry.timestampMs;
            }
            long j11 = j10;
            boolean z11 = z10;
            String str4 = str3;
            int i15 = i13;
            String str5 = str2;
            return paginationEntry.copy(str, i10, i11, i12, i15, str5, z11, str4, j11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getListId() {
            return this.listId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCurrentPage() {
            return this.currentPage;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getEndReachedFires() {
            return this.endReachedFires;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getItemsAppended() {
            return this.itemsAppended;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getLastBatchSize() {
            return this.lastBatchSize;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getMergeMode() {
            return this.mergeMode;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getIsTerminal() {
            return this.isTerminal;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public final PaginationEntry copy(String listId, int currentPage, int endReachedFires, int itemsAppended, int lastBatchSize, String mergeMode, boolean isTerminal, String errorMessage, long timestampMs) {
            Intrinsics.checkNotNullParameter(listId, "listId");
            Intrinsics.checkNotNullParameter(mergeMode, "mergeMode");
            return new PaginationEntry(listId, currentPage, endReachedFires, itemsAppended, lastBatchSize, mergeMode, isTerminal, errorMessage, timestampMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaginationEntry)) {
                return false;
            }
            PaginationEntry paginationEntry = (PaginationEntry) other;
            return Intrinsics.areEqual(this.listId, paginationEntry.listId) && this.currentPage == paginationEntry.currentPage && this.endReachedFires == paginationEntry.endReachedFires && this.itemsAppended == paginationEntry.itemsAppended && this.lastBatchSize == paginationEntry.lastBatchSize && Intrinsics.areEqual(this.mergeMode, paginationEntry.mergeMode) && this.isTerminal == paginationEntry.isTerminal && Intrinsics.areEqual(this.errorMessage, paginationEntry.errorMessage) && this.timestampMs == paginationEntry.timestampMs;
        }

        public final int getCurrentPage() {
            return this.currentPage;
        }

        public final int getEndReachedFires() {
            return this.endReachedFires;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final int getItemsAppended() {
            return this.itemsAppended;
        }

        public final int getLastBatchSize() {
            return this.lastBatchSize;
        }

        public final String getListId() {
            return this.listId;
        }

        public final String getMergeMode() {
            return this.mergeMode;
        }

        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((this.listId.hashCode() * 31) + Integer.hashCode(this.currentPage)) * 31) + Integer.hashCode(this.endReachedFires)) * 31) + Integer.hashCode(this.itemsAppended)) * 31) + Integer.hashCode(this.lastBatchSize)) * 31) + this.mergeMode.hashCode()) * 31) + Boolean.hashCode(this.isTerminal)) * 31;
            String str = this.errorMessage;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.timestampMs);
        }

        public final boolean isTerminal() {
            return this.isTerminal;
        }

        public String toString() {
            return "PaginationEntry(listId=" + this.listId + ", currentPage=" + this.currentPage + ", endReachedFires=" + this.endReachedFires + ", itemsAppended=" + this.itemsAppended + ", lastBatchSize=" + this.lastBatchSize + ", mergeMode=" + this.mergeMode + ", isTerminal=" + this.isTerminal + ", errorMessage=" + this.errorMessage + ", timestampMs=" + this.timestampMs + ")";
        }
    }

    public PaginationTraceBuffer() {
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(0L);
        this._version = itX6BnZfEszJ2B0a;
        this.version = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
    }

    public final void clear() {
        if (this.entries.isEmpty()) {
            return;
        }
        this.entries = MapsKt.emptyMap();
        ItX6BnZf itX6BnZf = this._version;
        itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
    }

    public final int getSize() {
        return this.entries.size();
    }

    public final CWlPQz9u getVersion() {
        return this.version;
    }

    public final void record(PaginationEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        HashMap map = new HashMap(this.entries);
        map.put(entry.getListId(), entry);
        this.entries = map;
        ItX6BnZf itX6BnZf = this._version;
        itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
    }

    public final List<PaginationEntry> snapshot() {
        return CollectionsKt.sortedWith(this.entries.values(), new Comparator() { // from class: com.paytm.sprint.sdk.debug.PaginationTraceBuffer$snapshot$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return ComparisonsKt.compareValues(Long.valueOf(((PaginationTraceBuffer.PaginationEntry) t11).getTimestampMs()), Long.valueOf(((PaginationTraceBuffer.PaginationEntry) t10).getTimestampMs()));
            }
        });
    }
}
