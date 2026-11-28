package com.paytm.sprint.sdk.debug;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/paytm/sprint/sdk/debug/RenderSnapshotBuilder;", "", "<init>", "()V", "build", "Lcom/paytm/sprint/sdk/debug/RenderSnapshot;", "buffer", "Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer;", "nowMs", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RenderSnapshotBuilder {
    public static final int $stable = 0;
    public static final RenderSnapshotBuilder INSTANCE = new RenderSnapshotBuilder();

    private RenderSnapshotBuilder() {
    }

    public final RenderSnapshot build(RenderTraceBuffer buffer, long nowMs) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        return new RenderSnapshot(RenderTraceBuffer.snapshotComponents$default(buffer, nowMs, 0, 2, null), buffer.snapshotSections(), buffer.snapshotSlotRekeys(), buffer.get_sheetGeometry());
    }
}
