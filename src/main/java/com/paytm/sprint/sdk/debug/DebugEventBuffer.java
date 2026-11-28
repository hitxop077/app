package com.paytm.sprint.sdk.debug;

import Ac.RFQ3AA8;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0011\u0010$\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b#\u0010\u0018¨\u0006%"}, d2 = {"Lcom/paytm/sprint/sdk/debug/DebugEventBuffer;", "", "", "capacity", "<init>", "(I)V", "", Item.KEY_TAG, "message", "", "timestampMs", "level", "", "add", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "n", "", "Lcom/paytm/sprint/sdk/debug/DebugEvent;", "tail", "(I)Ljava/util/List;", "clear", "()V", "I", "getCapacity", "()I", "events", "Ljava/util/List;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_version", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lkotlinx/coroutines/flow/CWlPQz9u;", "version", "Lkotlinx/coroutines/flow/CWlPQz9u;", "getVersion", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "getSize", "size", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DebugEventBuffer {
    public static final int $stable = 8;
    private final ItX6BnZf _version;
    private final int capacity;
    private volatile List<DebugEvent> events;
    private final CWlPQz9u version;

    public DebugEventBuffer() {
        this(0, 1, null);
    }

    public static /* synthetic */ void add$default(DebugEventBuffer debugEventBuffer, String str, String str2, long j10, String str3, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = RFQ3AA8.GTM_KEY_BUS_SEAT_SELECTION_SCREEN_INFO;
        }
        debugEventBuffer.add(str, str2, j10, str3);
    }

    public static /* synthetic */ List tail$default(DebugEventBuffer debugEventBuffer, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 20;
        }
        return debugEventBuffer.tail(i10);
    }

    public final void add(String tag, String message, long timestampMs, String level) {
        List<DebugEvent> listPlus;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(level, "level");
        List<DebugEvent> listDrop = this.events;
        DebugEvent debugEvent = (DebugEvent) CollectionsKt.lastOrNull((List) listDrop);
        if (debugEvent != null && Intrinsics.areEqual(debugEvent.getTag(), tag) && Intrinsics.areEqual(debugEvent.getLevel(), level) && Intrinsics.areEqual(debugEvent.getMessage(), message)) {
            listPlus = CollectionsKt.plus((Collection<? extends DebugEvent>) CollectionsKt.dropLast(listDrop, 1), DebugEvent.copy$default(debugEvent, timestampMs, null, null, null, debugEvent.getCount() + 1, 14, null));
        } else {
            if (listDrop.size() >= this.capacity) {
                listDrop = CollectionsKt.drop(listDrop, (listDrop.size() - this.capacity) + 1);
            }
            ItX6BnZf itX6BnZf = this._version;
            itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
            listPlus = CollectionsKt.plus((Collection<? extends DebugEvent>) listDrop, new DebugEvent(timestampMs, tag, message, level, 0, 16, null));
        }
        this.events = listPlus;
    }

    public final void clear() {
        this.events = CollectionsKt.emptyList();
        ItX6BnZf itX6BnZf = this._version;
        itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
    }

    public final int getCapacity() {
        return this.capacity;
    }

    public final int getSize() {
        return this.events.size();
    }

    public final CWlPQz9u getVersion() {
        return this.version;
    }

    public final List<DebugEvent> tail(int n10) {
        List<DebugEvent> list = this.events;
        return CollectionsKt.takeLast(list, RangesKt.coerceAtMost(n10, list.size()));
    }

    public DebugEventBuffer(int i10) {
        this.capacity = i10;
        this.events = CollectionsKt.emptyList();
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(0L);
        this._version = itX6BnZfEszJ2B0a;
        this.version = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
    }

    public /* synthetic */ DebugEventBuffer(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 50 : i10);
    }
}
