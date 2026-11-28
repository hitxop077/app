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

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001f\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0012¨\u0006 "}, d2 = {"Lcom/paytm/sprint/sdk/debug/ActionLogBuffer;", "", "", "capacity", "<init>", "(I)V", "Lcom/paytm/sprint/sdk/debug/ActionLogEntry;", "entry", "", "add", "(Lcom/paytm/sprint/sdk/debug/ActionLogEntry;)V", "", "snapshot", "()Ljava/util/List;", "clear", "()V", "I", "getCapacity", "()I", "entries", "Ljava/util/List;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "", "_version", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lkotlinx/coroutines/flow/CWlPQz9u;", "version", "Lkotlinx/coroutines/flow/CWlPQz9u;", "getVersion", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "getSize", "size", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionLogBuffer {
    public static final int $stable = 8;
    private final ItX6BnZf _version;
    private final int capacity;
    private volatile List<ActionLogEntry> entries;
    private final CWlPQz9u version;

    public ActionLogBuffer() {
        this(0, 1, null);
    }

    public final void add(ActionLogEntry entry) {
        Pair pair;
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (!entry.isDrop()) {
            this.entries = CollectionsKt.plus((Collection) CollectionsKt.listOf(entry), (Iterable) (this.entries.size() >= this.capacity ? CollectionsKt.dropLast(this.entries, 1) : this.entries));
            ItX6BnZf itX6BnZf = this._version;
            itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
            return;
        }
        List<ActionLogEntry> listDropLast = this.entries;
        int i10 = this.capacity;
        Iterator<ActionLogEntry> it2 = listDropLast.iterator();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i12 = -1;
                break;
            }
            ActionLogEntry next = it2.next();
            if (next.isDrop() && Intrinsics.areEqual(next.getActionType(), entry.getActionType()) && Intrinsics.areEqual(next.getDropReason(), entry.getDropReason())) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 >= 0) {
            ActionLogEntry actionLogEntry = listDropLast.get(i12);
            long timestampMs = entry.getTimestampMs();
            String rawJsonSnippet = entry.getRawJsonSnippet();
            if (rawJsonSnippet == null) {
                rawJsonSnippet = actionLogEntry.getRawJsonSnippet();
            }
            List listListOf = CollectionsKt.listOf(ActionLogEntry.copy$default(actionLogEntry, timestampMs, 0L, null, null, null, null, null, null, null, null, null, null, false, null, rawJsonSnippet, actionLogEntry.getCount() + 1, 16382, null));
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
            pair = TuplesKt.to(CollectionsKt.plus((Collection) CollectionsKt.listOf(entry), (Iterable) listDropLast), Boolean.TRUE);
        }
        List<ActionLogEntry> list = (List) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        this.entries = list;
        if (zBooleanValue) {
            ItX6BnZf itX6BnZf2 = this._version;
            itX6BnZf2.setValue(Long.valueOf(((Number) itX6BnZf2.getValue()).longValue() + 1));
        }
    }

    public final void clear() {
        this.entries = CollectionsKt.emptyList();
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

    public final List<ActionLogEntry> snapshot() {
        return this.entries;
    }

    public ActionLogBuffer(int i10) {
        this.capacity = i10;
        this.entries = CollectionsKt.emptyList();
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(0L);
        this._version = itX6BnZfEszJ2B0a;
        this.version = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
    }

    public /* synthetic */ ActionLogBuffer(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 100 : i10);
    }
}
