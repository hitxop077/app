package com.paytm.sprint.sdk.debug;

import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R$\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0011\u0010#\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0012¨\u0006$"}, d2 = {"Lcom/paytm/sprint/sdk/debug/AnalyticsTraceBuffer;", "", "", "capacity", "<init>", "(I)V", "Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry;", "entry", "", "add", "(Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry;)V", "", "snapshot", "()Ljava/util/List;", "clear", "()V", "I", "getCapacity", "()I", "entries", "Ljava/util/List;", "", "", "lastEmitKeyByComponent", "Ljava/util/Map;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "", "_version", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lkotlinx/coroutines/flow/CWlPQz9u;", "version", "Lkotlinx/coroutines/flow/CWlPQz9u;", "getVersion", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "getSize", "size", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnalyticsTraceBuffer {
    public static final int $stable = 8;
    private final ItX6BnZf _version;
    private final int capacity;
    private volatile List<AnalyticsTraceEntry> entries;
    private volatile Map<String, String> lastEmitKeyByComponent;
    private final CWlPQz9u version;

    public AnalyticsTraceBuffer() {
        this(0, 1, null);
    }

    public final void add(AnalyticsTraceEntry entry) {
        Pair pair;
        Intrinsics.checkNotNullParameter(entry, "entry");
        int i10 = 0;
        if (entry.getOutcome() != AnalyticsTraceEntry.Outcome.GATED) {
            String str = entry.getComponentPath() + "|" + entry.getEventType();
            String str2 = this.lastEmitKeyByComponent.get(str);
            if (entry.getEmitKey() != null && str2 != null && !Intrinsics.areEqual(entry.getEmitKey(), str2)) {
                i10 = 1;
            }
            this.lastEmitKeyByComponent = MapsKt.plus(this.lastEmitKeyByComponent, TuplesKt.to(str, entry.getEmitKey()));
            this.entries = CollectionsKt.plus((Collection) CollectionsKt.listOf(i10 != 0 ? entry.copy((3518 & 1) != 0 ? entry.timestampMs : 0L, (3518 & 2) != 0 ? entry.componentPath : null, (3518 & 4) != 0 ? entry.eventType : null, (3518 & 8) != 0 ? entry.eventName : null, (3518 & 16) != 0 ? entry.outcome : null, (3518 & 32) != 0 ? entry.gateReason : null, (3518 & 64) != 0 ? entry.count : 0, (3518 & 128) != 0 ? entry.emitKey : null, (3518 & 256) != 0 ? entry.condition : null, (3518 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? entry.conditionResult : null, (3518 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? entry.rearmed : true, (3518 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? entry.payloadSummary : null) : entry), (Iterable) (this.entries.size() >= this.capacity ? CollectionsKt.dropLast(this.entries, 1) : this.entries));
            ItX6BnZf itX6BnZf = this._version;
            itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
            return;
        }
        List<AnalyticsTraceEntry> listDropLast = this.entries;
        int i11 = this.capacity;
        Iterator<AnalyticsTraceEntry> it2 = listDropLast.iterator();
        int i12 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i12 = -1;
                break;
            }
            AnalyticsTraceEntry next = it2.next();
            if (next.getOutcome() == AnalyticsTraceEntry.Outcome.GATED && Intrinsics.areEqual(next.getComponentPath(), entry.getComponentPath()) && Intrinsics.areEqual(next.getEventType(), entry.getEventType()) && Intrinsics.areEqual(next.getEmitKey(), entry.getEmitKey()) && next.getGateReason() == entry.getGateReason()) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 >= 0) {
            AnalyticsTraceEntry analyticsTraceEntry = listDropLast.get(i12);
            Boolean conditionResult = entry.getConditionResult();
            if (conditionResult == null) {
                conditionResult = analyticsTraceEntry.getConditionResult();
            }
            List listListOf = CollectionsKt.listOf(analyticsTraceEntry.copy((3518 & 1) != 0 ? analyticsTraceEntry.timestampMs : entry.getTimestampMs(), (3518 & 2) != 0 ? analyticsTraceEntry.componentPath : null, (3518 & 4) != 0 ? analyticsTraceEntry.eventType : null, (3518 & 8) != 0 ? analyticsTraceEntry.eventName : null, (3518 & 16) != 0 ? analyticsTraceEntry.outcome : null, (3518 & 32) != 0 ? analyticsTraceEntry.gateReason : null, (3518 & 64) != 0 ? analyticsTraceEntry.count : analyticsTraceEntry.getCount() + 1, (3518 & 128) != 0 ? analyticsTraceEntry.emitKey : null, (3518 & 256) != 0 ? analyticsTraceEntry.condition : null, (3518 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? analyticsTraceEntry.conditionResult : conditionResult, (3518 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? analyticsTraceEntry.rearmed : false, (3518 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? analyticsTraceEntry.payloadSummary : null));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listDropLast) {
                int i13 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (i10 != i12) {
                    arrayList.add(obj);
                }
                i10 = i13;
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList), Boolean.FALSE);
        } else {
            if (listDropLast.size() >= i11) {
                listDropLast = CollectionsKt.dropLast(listDropLast, 1);
            }
            pair = TuplesKt.to(CollectionsKt.plus((Collection) CollectionsKt.listOf(entry), (Iterable) listDropLast), Boolean.TRUE);
        }
        List<AnalyticsTraceEntry> list = (List) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        this.entries = list;
        if (zBooleanValue) {
            ItX6BnZf itX6BnZf2 = this._version;
            itX6BnZf2.setValue(Long.valueOf(((Number) itX6BnZf2.getValue()).longValue() + 1));
        }
    }

    public final void clear() {
        this.entries = CollectionsKt.emptyList();
        this.lastEmitKeyByComponent = MapsKt.emptyMap();
        ItX6BnZf itX6BnZf = this._version;
        itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
    }

    public final int getCapacity() {
        return this.capacity;
    }

    public final int getSize() {
        return this.entries.size();
    }

    public final CWlPQz9u getVersion() {
        return this.version;
    }

    public final List<AnalyticsTraceEntry> snapshot() {
        return this.entries;
    }

    public AnalyticsTraceBuffer(int i10) {
        this.capacity = i10;
        this.entries = CollectionsKt.emptyList();
        this.lastEmitKeyByComponent = MapsKt.emptyMap();
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(0L);
        this._version = itX6BnZfEszJ2B0a;
        this.version = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
    }

    public /* synthetic */ AnalyticsTraceBuffer(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 100 : i10);
    }
}
