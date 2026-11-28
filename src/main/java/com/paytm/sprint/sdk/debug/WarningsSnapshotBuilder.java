package com.paytm.sprint.sdk.debug;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/paytm/sprint/sdk/debug/WarningsSnapshotBuilder;", "", "<init>", "()V", "TAG_SCHEMA", "", "TAG_INTERCEPTOR", "WARN_LEVELS", "", "build", "Lcom/paytm/sprint/sdk/debug/WarningsSnapshot;", "buffer", "Lcom/paytm/sprint/sdk/debug/DebugEventBuffer;", "capabilityLevel", "", "group", "", "Lcom/paytm/sprint/sdk/debug/WarningGroup;", "events", "Lcom/paytm/sprint/sdk/debug/DebugEvent;", "byMessage", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WarningsSnapshotBuilder {
    public static final String TAG_INTERCEPTOR = "InterceptorTrace";
    public static final String TAG_SCHEMA = "SchemaDrift";
    public static final WarningsSnapshotBuilder INSTANCE = new WarningsSnapshotBuilder();
    private static final Set<String> WARN_LEVELS = SetsKt.setOf((Object[]) new String[]{"WARN", "ERROR"});
    public static final int $stable = 8;

    private WarningsSnapshotBuilder() {
    }

    private final List<WarningGroup> group(List<DebugEvent> events, boolean byMessage) {
        boolean z10;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : events) {
            DebugEvent debugEvent = (DebugEvent) obj;
            String tag = byMessage ? debugEvent.getTag() + WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR + debugEvent.getMessage() : debugEvent.getTag();
            Object arrayList = linkedHashMap.get(tag);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(tag, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        Collection<List> collectionValues = linkedHashMap.values();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionValues, 10));
        for (List list : collectionValues) {
            Iterator it2 = list.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it2.next();
            if (it2.hasNext()) {
                long timestampMs = ((DebugEvent) next).getTimestampMs();
                do {
                    Object next2 = it2.next();
                    long timestampMs2 = ((DebugEvent) next2).getTimestampMs();
                    if (timestampMs < timestampMs2) {
                        next = next2;
                        timestampMs = timestampMs2;
                    }
                } while (it2.hasNext());
            }
            DebugEvent debugEvent2 = (DebugEvent) next;
            String tag2 = debugEvent2.getTag();
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z10 = false;
                        break;
                    }
                    if (Intrinsics.areEqual(((DebugEvent) it3.next()).getLevel(), "ERROR")) {
                        z10 = true;
                        break;
                    }
                }
            } else {
                z10 = false;
                break;
            }
            Iterator it4 = list.iterator();
            int count = 0;
            while (it4.hasNext()) {
                count += ((DebugEvent) it4.next()).getCount();
            }
            arrayList2.add(new WarningGroup(tag2, z10, count, debugEvent2.getMessage(), debugEvent2.getTimestampMs()));
        }
        return CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.paytm.sprint.sdk.debug.WarningsSnapshotBuilder$group$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return ComparisonsKt.compareValues(Long.valueOf(((WarningGroup) t11).getLatestTimestampMs()), Long.valueOf(((WarningGroup) t10).getLatestTimestampMs()));
            }
        });
    }

    public final WarningsSnapshot build(DebugEventBuffer buffer, int capabilityLevel) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        List<DebugEvent> listTail = buffer.tail(buffer.getSize());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listTail) {
            if (Intrinsics.areEqual(((DebugEvent) obj).getTag(), TAG_INTERCEPTOR)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listTail) {
            DebugEvent debugEvent = (DebugEvent) obj2;
            if (WARN_LEVELS.contains(debugEvent.getLevel()) && !Intrinsics.areEqual(debugEvent.getTag(), TAG_INTERCEPTOR)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList2) {
            if (Intrinsics.areEqual(((DebugEvent) obj3).getTag(), TAG_SCHEMA)) {
                arrayList3.add(obj3);
            } else {
                arrayList4.add(obj3);
            }
        }
        Pair pair = new Pair(arrayList3, arrayList4);
        return new WarningsSnapshot(capabilityLevel, group((List) pair.component1(), true), group(arrayList, false), group((List) pair.component2(), false));
    }
}
