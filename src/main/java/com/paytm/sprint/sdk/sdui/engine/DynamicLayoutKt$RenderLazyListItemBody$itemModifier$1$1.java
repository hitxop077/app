package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/RNKsLmd;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/RNKsLmd;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyListItemBody$itemModifier$1$1", f = "DynamicLayout.kt", i = {}, l = {3059}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderLazyListItemBody$itemModifier$1$1 extends SuspendLambda implements Function2<androidx.compose.ui.input.pointer.RNKsLmd, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onItemLongPress;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$RenderLazyListItemBody$itemModifier$1$1(Function0<Unit> function0, Continuation<? super DynamicLayoutKt$RenderLazyListItemBody$itemModifier$1$1> continuation) {
        super(2, continuation);
        this.$onItemLongPress = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(Function0 function0, fu36n3.W7Cnq5 w7Cnq5) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DynamicLayoutKt$RenderLazyListItemBody$itemModifier$1$1 dynamicLayoutKt$RenderLazyListItemBody$itemModifier$1$1 = new DynamicLayoutKt$RenderLazyListItemBody$itemModifier$1$1(this.$onItemLongPress, continuation);
        dynamicLayoutKt$RenderLazyListItemBody$itemModifier$1$1.L$0 = obj;
        return dynamicLayoutKt$RenderLazyListItemBody$itemModifier$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$RenderLazyListItemBody$itemModifier$1$1) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = (androidx.compose.ui.input.pointer.RNKsLmd) this.L$0;
            final Function0<Unit> function0 = this.$onItemLongPress;
            Function1 function1 = new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.QxefRTf2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return DynamicLayoutKt$RenderLazyListItemBody$itemModifier$1$1.invokeSuspend$lambda$0(function0, (fu36n3.W7Cnq5) obj2);
                }
            };
            this.label = 1;
            if (androidx.compose.foundation.gestures.YcaGN.zPJpxWz(rNKsLmd, null, function1, null, null, this, 13, null) == coroutine_suspended) {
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
}
