package com.paytm.sprint.sdk.debug;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/paytm/sprint/sdk/debug/BindingsSnapshotBuilder;", "", "<init>", "()V", "build", "Lcom/paytm/sprint/sdk/debug/BindingsSnapshot;", "buffer", "Lcom/paytm/sprint/sdk/debug/BindingTraceBuffer;", "maxRows", "", "INSIDE_BRACES_DATA_COMPARISON", "Lkotlin/text/Regex;", "isInsideBracesDataPathComparison", "", "condition", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BindingsSnapshotBuilder {
    public static final BindingsSnapshotBuilder INSTANCE = new BindingsSnapshotBuilder();
    private static final Regex INSIDE_BRACES_DATA_COMPARISON = new Regex("\\{\\{\\s*\\$[^}]*?(==|!=|>=|<=|>|<)[^}]*\\}\\}");
    public static final int $stable = 8;

    private BindingsSnapshotBuilder() {
    }

    public static /* synthetic */ BindingsSnapshot build$default(BindingsSnapshotBuilder bindingsSnapshotBuilder, BindingTraceBuffer bindingTraceBuffer, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 50;
        }
        return bindingsSnapshotBuilder.build(bindingTraceBuffer, i10);
    }

    public final BindingsSnapshot build(BindingTraceBuffer buffer, int maxRows) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        return new BindingsSnapshot(CollectionsKt.take(buffer.snapshotUnresolved(), maxRows), CollectionsKt.take(buffer.snapshotConditions(), maxRows), CollectionsKt.take(buffer.snapshotJqlErrors(), maxRows));
    }

    public final boolean isInsideBracesDataPathComparison(String condition) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        return INSIDE_BRACES_DATA_COMPARISON.containsMatchIn(condition);
    }
}
