package com.paytm.sprint.sdk;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/RFQ3AA8;", "preferences", "", "<anonymous>", "(Landroidx/datastore/preferences/core/RFQ3AA8;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.SprintModalHeightCache$saveHeight$2$1", f = "SprintModalHeightCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SprintModalHeightCache$saveHeight$2$1 extends SuspendLambda implements Function2<androidx.datastore.preferences.core.RFQ3AA8, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $heightPx;
    final /* synthetic */ androidx.datastore.preferences.core.XbU7b.MY3jR $key;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SprintModalHeightCache$saveHeight$2$1(androidx.datastore.preferences.core.XbU7b.MY3jR mY3jR, int i10, Continuation<? super SprintModalHeightCache$saveHeight$2$1> continuation) {
        super(2, continuation);
        this.$key = mY3jR;
        this.$heightPx = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SprintModalHeightCache$saveHeight$2$1 sprintModalHeightCache$saveHeight$2$1 = new SprintModalHeightCache$saveHeight$2$1(this.$key, this.$heightPx, continuation);
        sprintModalHeightCache$saveHeight$2$1.L$0 = obj;
        return sprintModalHeightCache$saveHeight$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(androidx.datastore.preferences.core.RFQ3AA8 rfq3aa8, Continuation<? super Unit> continuation) {
        return ((SprintModalHeightCache$saveHeight$2$1) create(rfq3aa8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ((androidx.datastore.preferences.core.RFQ3AA8) this.L$0).zPJpxWz(this.$key, Boxing.boxInt(this.$heightPx));
        return Unit.INSTANCE;
    }
}
