package com.paytm.sprint.sdk.debug;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/paytm/sprint/sdk/debug/ActionsSnapshotBuilder;", "", "<init>", "()V", "build", "Lcom/paytm/sprint/sdk/debug/ActionsSnapshot;", "buffer", "Lcom/paytm/sprint/sdk/debug/ActionLogBuffer;", "maxRows", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionsSnapshotBuilder {
    public static final int $stable = 0;
    public static final ActionsSnapshotBuilder INSTANCE = new ActionsSnapshotBuilder();

    private ActionsSnapshotBuilder() {
    }

    public static /* synthetic */ ActionsSnapshot build$default(ActionsSnapshotBuilder actionsSnapshotBuilder, ActionLogBuffer actionLogBuffer, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 50;
        }
        return actionsSnapshotBuilder.build(actionLogBuffer, i10);
    }

    public final ActionsSnapshot build(ActionLogBuffer buffer, int maxRows) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        List<ActionLogEntry> listSnapshot = buffer.snapshot();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSnapshot) {
            if (!((ActionLogEntry) obj).isDrop()) {
                arrayList.add(obj);
            }
        }
        List listTake = CollectionsKt.take(arrayList, maxRows);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listSnapshot) {
            if (((ActionLogEntry) obj2).isDrop()) {
                arrayList2.add(obj2);
            }
        }
        return new ActionsSnapshot(listTake, CollectionsKt.take(arrayList2, maxRows));
    }
}
