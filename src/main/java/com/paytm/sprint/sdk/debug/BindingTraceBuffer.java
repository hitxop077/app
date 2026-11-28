package com.paytm.sprint.sdk.debug;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 22\u00020\u0001:\u00043452B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\rJ\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0017¢\u0006\u0004\b\u001c\u0010\u001aJ\u0013\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0017¢\u0006\u0004\b\u001e\u0010\u001aJ\r\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010%R\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0011\u00101\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b0\u0010#¨\u00066"}, d2 = {"Lcom/paytm/sprint/sdk/debug/BindingTraceBuffer;", "", "", "capacity", "<init>", "(I)V", "", "placeholder", "lookupKind", "", "timestampMs", "", "addUnresolved", "(Ljava/lang/String;Ljava/lang/String;J)V", "condition", "resolved", "", "result", "addCondition", "(Ljava/lang/String;Ljava/lang/String;ZJ)V", "path", "message", "addJqlError", "", "Lcom/paytm/sprint/sdk/debug/BindingTraceBuffer$JqlErrorEntry;", "snapshotJqlErrors", "()Ljava/util/List;", "Lcom/paytm/sprint/sdk/debug/BindingTraceBuffer$UnresolvedEntry;", "snapshotUnresolved", "Lcom/paytm/sprint/sdk/debug/BindingTraceBuffer$ConditionEntry;", "snapshotConditions", "clear", "()V", "I", "getCapacity", "()I", "unresolvedList", "Ljava/util/List;", "conditionList", "jqlErrorList", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_version", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lkotlinx/coroutines/flow/CWlPQz9u;", "version", "Lkotlinx/coroutines/flow/CWlPQz9u;", "getVersion", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "getSize", "size", "Companion", "JqlErrorEntry", "UnresolvedEntry", "ConditionEntry", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BindingTraceBuffer {
    public static final String KIND_CAROUSEL = "carousel";
    public static final String KIND_COLLAPSING = "collapsing";
    public static final String KIND_DATA_PATH = "data_path";
    public static final String KIND_ITEM_CTX = "item_ctx";
    public static final String KIND_JQL = "jql";
    public static final String KIND_PARENT_ITEM = "parent_item";
    public static final String KIND_STATE_KEY = "state_key";
    private final ItX6BnZf _version;
    private final int capacity;
    private volatile List<ConditionEntry> conditionList;
    private volatile List<JqlErrorEntry> jqlErrorList;
    private volatile List<UnresolvedEntry> unresolvedList;
    private final CWlPQz9u version;
    public static final int $stable = 8;

    public BindingTraceBuffer() {
        this(0, 1, null);
    }

    public final void addCondition(String condition, String resolved, boolean result, long timestampMs) {
        boolean z10;
        Pair pair;
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(resolved, "resolved");
        List<ConditionEntry> listDropLast = this.conditionList;
        int i10 = this.capacity;
        Iterator<ConditionEntry> it2 = listDropLast.iterator();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (!it2.hasNext()) {
                z10 = result;
                i12 = -1;
                break;
            }
            ConditionEntry next = it2.next();
            if (Intrinsics.areEqual(next.getCondition(), condition) && Intrinsics.areEqual(next.getResolved(), resolved)) {
                z10 = result;
                if (next.getResult() == z10) {
                    break;
                }
            }
            i12++;
        }
        if (i12 >= 0) {
            ConditionEntry conditionEntry = listDropLast.get(i12);
            List listListOf = CollectionsKt.listOf(ConditionEntry.copy$default(conditionEntry, null, null, false, conditionEntry.getCount() + 1, timestampMs, 7, null));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listDropLast) {
                int i13 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (i11 != i12) {
                    arrayList.add(obj);
                }
                i11 = i13;
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList), Boolean.FALSE);
        } else {
            if (listDropLast.size() >= i10) {
                listDropLast = CollectionsKt.dropLast(listDropLast, 1);
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) CollectionsKt.listOf(new ConditionEntry(condition, resolved, z10, 1, timestampMs)), (Iterable) listDropLast), Boolean.TRUE);
        }
        List<ConditionEntry> list = (List) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        this.conditionList = list;
        if (zBooleanValue) {
            ItX6BnZf itX6BnZf = this._version;
            itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
        }
    }

    public final void addJqlError(String path, String message, long timestampMs) {
        Pair pair;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(message, "message");
        List<JqlErrorEntry> listDropLast = this.jqlErrorList;
        int i10 = this.capacity;
        Iterator<JqlErrorEntry> it2 = listDropLast.iterator();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i12 = -1;
                break;
            }
            JqlErrorEntry next = it2.next();
            if (Intrinsics.areEqual(next.getPath(), path) && Intrinsics.areEqual(next.getMessage(), message)) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 >= 0) {
            JqlErrorEntry jqlErrorEntry = listDropLast.get(i12);
            List listListOf = CollectionsKt.listOf(JqlErrorEntry.copy$default(jqlErrorEntry, null, null, jqlErrorEntry.getCount() + 1, timestampMs, 3, null));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listDropLast) {
                int i13 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (i11 != i12) {
                    arrayList.add(obj);
                }
                i11 = i13;
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList), Boolean.FALSE);
        } else {
            if (listDropLast.size() >= i10) {
                listDropLast = CollectionsKt.dropLast(listDropLast, 1);
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) CollectionsKt.listOf(new JqlErrorEntry(path, message, 1, timestampMs)), (Iterable) listDropLast), Boolean.TRUE);
        }
        List<JqlErrorEntry> list = (List) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        this.jqlErrorList = list;
        if (zBooleanValue) {
            ItX6BnZf itX6BnZf = this._version;
            itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
        }
    }

    public final void addUnresolved(String placeholder, String lookupKind, long timestampMs) {
        Pair pair;
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(lookupKind, "lookupKind");
        List<UnresolvedEntry> listDropLast = this.unresolvedList;
        int i10 = this.capacity;
        Iterator<UnresolvedEntry> it2 = listDropLast.iterator();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i12 = -1;
                break;
            }
            UnresolvedEntry next = it2.next();
            if (Intrinsics.areEqual(next.getPlaceholder(), placeholder) && Intrinsics.areEqual(next.getLookupKind(), lookupKind)) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 >= 0) {
            UnresolvedEntry unresolvedEntry = listDropLast.get(i12);
            List listListOf = CollectionsKt.listOf(UnresolvedEntry.copy$default(unresolvedEntry, null, null, unresolvedEntry.getCount() + 1, timestampMs, 3, null));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listDropLast) {
                int i13 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (i11 != i12) {
                    arrayList.add(obj);
                }
                i11 = i13;
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList), Boolean.FALSE);
        } else {
            if (listDropLast.size() >= i10) {
                listDropLast = CollectionsKt.dropLast(listDropLast, 1);
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) CollectionsKt.listOf(new UnresolvedEntry(placeholder, lookupKind, 1, timestampMs)), (Iterable) listDropLast), Boolean.TRUE);
        }
        List<UnresolvedEntry> list = (List) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        this.unresolvedList = list;
        if (zBooleanValue) {
            ItX6BnZf itX6BnZf = this._version;
            itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
        }
    }

    public final void clear() {
        this.unresolvedList = CollectionsKt.emptyList();
        this.conditionList = CollectionsKt.emptyList();
        this.jqlErrorList = CollectionsKt.emptyList();
        ItX6BnZf itX6BnZf = this._version;
        itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
    }

    public final int getCapacity() {
        return this.capacity;
    }

    public final int getSize() {
        return this.unresolvedList.size() + this.conditionList.size() + this.jqlErrorList.size();
    }

    public final CWlPQz9u getVersion() {
        return this.version;
    }

    public final List<ConditionEntry> snapshotConditions() {
        return this.conditionList;
    }

    public final List<JqlErrorEntry> snapshotJqlErrors() {
        return this.jqlErrorList;
    }

    public final List<UnresolvedEntry> snapshotUnresolved() {
        return this.unresolvedList;
    }

    public BindingTraceBuffer(int i10) {
        this.capacity = i10;
        this.unresolvedList = CollectionsKt.emptyList();
        this.conditionList = CollectionsKt.emptyList();
        this.jqlErrorList = CollectionsKt.emptyList();
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(0L);
        this._version = itX6BnZfEszJ2B0a;
        this.version = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/paytm/sprint/sdk/debug/BindingTraceBuffer$JqlErrorEntry;", "", "path", "", "message", "count", "", "timestampMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJ)V", "getPath", "()Ljava/lang/String;", "getMessage", "getCount", "()I", "getTimestampMs", "()J", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class JqlErrorEntry {
        public static final int $stable = 0;
        private final int count;
        private final String message;
        private final String path;
        private final long timestampMs;

        public JqlErrorEntry(String path, String message, int i10, long j10) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(message, "message");
            this.path = path;
            this.message = message;
            this.count = i10;
            this.timestampMs = j10;
        }

        public static /* synthetic */ JqlErrorEntry copy$default(JqlErrorEntry jqlErrorEntry, String str, String str2, int i10, long j10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = jqlErrorEntry.path;
            }
            if ((i11 & 2) != 0) {
                str2 = jqlErrorEntry.message;
            }
            if ((i11 & 4) != 0) {
                i10 = jqlErrorEntry.count;
            }
            if ((i11 & 8) != 0) {
                j10 = jqlErrorEntry.timestampMs;
            }
            int i12 = i10;
            return jqlErrorEntry.copy(str, str2, i12, j10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public final JqlErrorEntry copy(String path, String message, int count, long timestampMs) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(message, "message");
            return new JqlErrorEntry(path, message, count, timestampMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JqlErrorEntry)) {
                return false;
            }
            JqlErrorEntry jqlErrorEntry = (JqlErrorEntry) other;
            return Intrinsics.areEqual(this.path, jqlErrorEntry.path) && Intrinsics.areEqual(this.message, jqlErrorEntry.message) && this.count == jqlErrorEntry.count && this.timestampMs == jqlErrorEntry.timestampMs;
        }

        public final int getCount() {
            return this.count;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getPath() {
            return this.path;
        }

        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public int hashCode() {
            return (((((this.path.hashCode() * 31) + this.message.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + Long.hashCode(this.timestampMs);
        }

        public String toString() {
            return "JqlErrorEntry(path=" + this.path + ", message=" + this.message + ", count=" + this.count + ", timestampMs=" + this.timestampMs + ")";
        }

        public /* synthetic */ JqlErrorEntry(String str, String str2, int i10, long j10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i11 & 4) != 0 ? 1 : i10, j10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/paytm/sprint/sdk/debug/BindingTraceBuffer$UnresolvedEntry;", "", "placeholder", "", "lookupKind", "count", "", "timestampMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJ)V", "getPlaceholder", "()Ljava/lang/String;", "getLookupKind", "getCount", "()I", "getTimestampMs", "()J", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UnresolvedEntry {
        public static final int $stable = 0;
        private final int count;
        private final String lookupKind;
        private final String placeholder;
        private final long timestampMs;

        public UnresolvedEntry(String placeholder, String lookupKind, int i10, long j10) {
            Intrinsics.checkNotNullParameter(placeholder, "placeholder");
            Intrinsics.checkNotNullParameter(lookupKind, "lookupKind");
            this.placeholder = placeholder;
            this.lookupKind = lookupKind;
            this.count = i10;
            this.timestampMs = j10;
        }

        public static /* synthetic */ UnresolvedEntry copy$default(UnresolvedEntry unresolvedEntry, String str, String str2, int i10, long j10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = unresolvedEntry.placeholder;
            }
            if ((i11 & 2) != 0) {
                str2 = unresolvedEntry.lookupKind;
            }
            if ((i11 & 4) != 0) {
                i10 = unresolvedEntry.count;
            }
            if ((i11 & 8) != 0) {
                j10 = unresolvedEntry.timestampMs;
            }
            int i12 = i10;
            return unresolvedEntry.copy(str, str2, i12, j10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPlaceholder() {
            return this.placeholder;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLookupKind() {
            return this.lookupKind;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public final UnresolvedEntry copy(String placeholder, String lookupKind, int count, long timestampMs) {
            Intrinsics.checkNotNullParameter(placeholder, "placeholder");
            Intrinsics.checkNotNullParameter(lookupKind, "lookupKind");
            return new UnresolvedEntry(placeholder, lookupKind, count, timestampMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UnresolvedEntry)) {
                return false;
            }
            UnresolvedEntry unresolvedEntry = (UnresolvedEntry) other;
            return Intrinsics.areEqual(this.placeholder, unresolvedEntry.placeholder) && Intrinsics.areEqual(this.lookupKind, unresolvedEntry.lookupKind) && this.count == unresolvedEntry.count && this.timestampMs == unresolvedEntry.timestampMs;
        }

        public final int getCount() {
            return this.count;
        }

        public final String getLookupKind() {
            return this.lookupKind;
        }

        public final String getPlaceholder() {
            return this.placeholder;
        }

        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public int hashCode() {
            return (((((this.placeholder.hashCode() * 31) + this.lookupKind.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + Long.hashCode(this.timestampMs);
        }

        public String toString() {
            return "UnresolvedEntry(placeholder=" + this.placeholder + ", lookupKind=" + this.lookupKind + ", count=" + this.count + ", timestampMs=" + this.timestampMs + ")";
        }

        public /* synthetic */ UnresolvedEntry(String str, String str2, int i10, long j10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i11 & 4) != 0 ? 1 : i10, j10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/paytm/sprint/sdk/debug/BindingTraceBuffer$ConditionEntry;", "", "condition", "", "resolved", "result", "", "count", "", "timestampMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZIJ)V", "getCondition", "()Ljava/lang/String;", "getResolved", "getResult", "()Z", "getCount", "()I", "getTimestampMs", "()J", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ConditionEntry {
        public static final int $stable = 0;
        private final String condition;
        private final int count;
        private final String resolved;
        private final boolean result;
        private final long timestampMs;

        public ConditionEntry(String condition, String resolved, boolean z10, int i10, long j10) {
            Intrinsics.checkNotNullParameter(condition, "condition");
            Intrinsics.checkNotNullParameter(resolved, "resolved");
            this.condition = condition;
            this.resolved = resolved;
            this.result = z10;
            this.count = i10;
            this.timestampMs = j10;
        }

        public static /* synthetic */ ConditionEntry copy$default(ConditionEntry conditionEntry, String str, String str2, boolean z10, int i10, long j10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = conditionEntry.condition;
            }
            if ((i11 & 2) != 0) {
                str2 = conditionEntry.resolved;
            }
            if ((i11 & 4) != 0) {
                z10 = conditionEntry.result;
            }
            if ((i11 & 8) != 0) {
                i10 = conditionEntry.count;
            }
            if ((i11 & 16) != 0) {
                j10 = conditionEntry.timestampMs;
            }
            long j11 = j10;
            return conditionEntry.copy(str, str2, z10, i10, j11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCondition() {
            return this.condition;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getResolved() {
            return this.resolved;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public final ConditionEntry copy(String condition, String resolved, boolean result, int count, long timestampMs) {
            Intrinsics.checkNotNullParameter(condition, "condition");
            Intrinsics.checkNotNullParameter(resolved, "resolved");
            return new ConditionEntry(condition, resolved, result, count, timestampMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConditionEntry)) {
                return false;
            }
            ConditionEntry conditionEntry = (ConditionEntry) other;
            return Intrinsics.areEqual(this.condition, conditionEntry.condition) && Intrinsics.areEqual(this.resolved, conditionEntry.resolved) && this.result == conditionEntry.result && this.count == conditionEntry.count && this.timestampMs == conditionEntry.timestampMs;
        }

        public final String getCondition() {
            return this.condition;
        }

        public final int getCount() {
            return this.count;
        }

        public final String getResolved() {
            return this.resolved;
        }

        public final boolean getResult() {
            return this.result;
        }

        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public int hashCode() {
            return (((((((this.condition.hashCode() * 31) + this.resolved.hashCode()) * 31) + Boolean.hashCode(this.result)) * 31) + Integer.hashCode(this.count)) * 31) + Long.hashCode(this.timestampMs);
        }

        public String toString() {
            return "ConditionEntry(condition=" + this.condition + ", resolved=" + this.resolved + ", result=" + this.result + ", count=" + this.count + ", timestampMs=" + this.timestampMs + ")";
        }

        public /* synthetic */ ConditionEntry(String str, String str2, boolean z10, int i10, long j10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, z10, (i11 & 8) != 0 ? 1 : i10, j10);
        }
    }

    public /* synthetic */ BindingTraceBuffer(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 100 : i10);
    }
}
