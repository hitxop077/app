package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.debug.ActionLogEntry;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class SprintScreenKt$SprintScreen$actionDispatcher$4$1 extends FunctionReferenceImpl implements Function1<ActionLogEntry, Unit> {
    public SprintScreenKt$SprintScreen$actionDispatcher$4$1(Object obj) {
        super(1, obj, SprintScreenViewModel.class, "recordActionDispatch", "recordActionDispatch(Lcom/paytm/sprint/sdk/debug/ActionLogEntry;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ActionLogEntry actionLogEntry) {
        invoke2(actionLogEntry);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ActionLogEntry p10) {
        Intrinsics.checkNotNullParameter(p10, "p0");
        ((SprintScreenViewModel) this.receiver).recordActionDispatch(p10);
    }
}
