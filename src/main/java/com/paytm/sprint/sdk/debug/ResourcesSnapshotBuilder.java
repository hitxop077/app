package com.paytm.sprint.sdk.debug;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/debug/ResourcesSnapshotBuilder;", "", "<init>", "()V", "build", "Lcom/paytm/sprint/sdk/debug/ResourcesSnapshot;", "buffer", "Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResourcesSnapshotBuilder {
    public static final int $stable = 0;
    public static final ResourcesSnapshotBuilder INSTANCE = new ResourcesSnapshotBuilder();

    private ResourcesSnapshotBuilder() {
    }

    public final ResourcesSnapshot build(ResourceTraceBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        return new ResourcesSnapshot(buffer.snapshotColors(), buffer.snapshotFonts(), buffer.snapshotImages(), buffer.snapshotLottie(), buffer.get_chrome());
    }
}
