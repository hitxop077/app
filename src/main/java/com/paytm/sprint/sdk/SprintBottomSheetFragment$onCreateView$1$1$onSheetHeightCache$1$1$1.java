package com.paytm.sprint.sdk;

import android.content.Context;
import com.paytm.sprint.sdk.sdui.actions.SheetHeightCacheInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.SprintBottomSheetFragment$onCreateView$1$1$onSheetHeightCache$1$1$1", f = "SprintBottomSheetFragment.kt", i = {}, l = {399}, m = "invokeSuspend", n = {}, s = {})
public final class SprintBottomSheetFragment$onCreateView$1$1$onSheetHeightCache$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ SheetHeightCacheInfo $info;
    int label;
    final /* synthetic */ SprintBottomSheetFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SprintBottomSheetFragment$onCreateView$1$1$onSheetHeightCache$1$1$1(SprintBottomSheetFragment sprintBottomSheetFragment, String str, SheetHeightCacheInfo sheetHeightCacheInfo, Continuation<? super SprintBottomSheetFragment$onCreateView$1$1$onSheetHeightCache$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = sprintBottomSheetFragment;
        this.$cacheKey = str;
        this.$info = sheetHeightCacheInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SprintBottomSheetFragment$onCreateView$1$1$onSheetHeightCache$1$1$1(this.this$0, this.$cacheKey, this.$info, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            SprintModalHeightCache sprintModalHeightCache = SprintModalHeightCache.INSTANCE;
            Context contextRequireContext = this.this$0.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            String str = this.$cacheKey;
            int heightPx = this.$info.getHeightPx();
            boolean zIsNetworkRender = this.$info.isNetworkRender();
            this.label = 1;
            if (sprintModalHeightCache.saveHeight(contextRequireContext, str, heightPx, zIsNetworkRender, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((SprintBottomSheetFragment$onCreateView$1$1$onSheetHeightCache$1$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
