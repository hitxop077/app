package com.paytm.sprint.sdk.debug;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/paytm/sprint/sdk/debug/AnalyticsSnapshotBuilder;", "", "<init>", "()V", "build", "Lcom/paytm/sprint/sdk/debug/AnalyticsSnapshot;", "buffer", "Lcom/paytm/sprint/sdk/debug/AnalyticsTraceBuffer;", "maxRows", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnalyticsSnapshotBuilder {
    public static final int $stable = 0;
    public static final AnalyticsSnapshotBuilder INSTANCE = new AnalyticsSnapshotBuilder();

    private AnalyticsSnapshotBuilder() {
    }

    public static /* synthetic */ AnalyticsSnapshot build$default(AnalyticsSnapshotBuilder analyticsSnapshotBuilder, AnalyticsTraceBuffer analyticsTraceBuffer, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 50;
        }
        return analyticsSnapshotBuilder.build(analyticsTraceBuffer, i10);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Instruction removed from duplicated block: B:23:0x007c, please report this as an issue */
    public final AnalyticsSnapshot build(AnalyticsTraceBuffer buffer, int maxRows) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        List<AnalyticsTraceEntry> listSnapshot = buffer.snapshot();
        List<AnalyticsTraceEntry> list = listSnapshot;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((AnalyticsTraceEntry) obj).getOutcome() == AnalyticsTraceEntry.Outcome.EMITTED) {
                arrayList.add(obj);
            }
        }
        List listTake = CollectionsKt.take(arrayList, maxRows);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((AnalyticsTraceEntry) obj2).getOutcome() == AnalyticsTraceEntry.Outcome.GATED) {
                arrayList2.add(obj2);
            }
        }
        List listTake2 = CollectionsKt.take(arrayList2, maxRows);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AnalyticsTraceEntry analyticsTraceEntry : listSnapshot) {
            String emitKey = analyticsTraceEntry.getEmitKey();
            if (emitKey == null) {
                emitKey = analyticsTraceEntry.getComponentPath() + "|" + analyticsTraceEntry.getEventType();
            } else {
                if (StringsKt.isBlank(emitKey)) {
                    emitKey = null;
                }
                if (emitKey == null) {
                    emitKey = analyticsTraceEntry.getComponentPath() + "|" + analyticsTraceEntry.getEventType();
                }
            }
            Pair pair = (Pair) linkedHashMap.get(emitKey);
            if (pair == null) {
                pair = TuplesKt.to(0, 0);
            }
            int iIntValue = ((Number) pair.component1()).intValue();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            linkedHashMap.put(emitKey, analyticsTraceEntry.getOutcome() == AnalyticsTraceEntry.Outcome.EMITTED ? TuplesKt.to(Integer.valueOf(iIntValue + 1), Integer.valueOf(iIntValue2)) : TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2 + analyticsTraceEntry.getCount())));
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            Pair pair2 = (Pair) entry.getValue();
            arrayList3.add(new AnalyticsSnapshot.EmitKeyCounter(str, ((Number) pair2.getFirst()).intValue(), ((Number) pair2.getSecond()).intValue()));
        }
        return new AnalyticsSnapshot(listTake, listTake2, arrayList3);
    }
}
