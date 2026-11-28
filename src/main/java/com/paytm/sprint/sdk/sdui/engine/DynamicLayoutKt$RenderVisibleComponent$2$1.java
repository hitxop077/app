package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.analytics.AnalyticsEngine;
import com.paytm.sprint.sdk.sdui.actions.ActionEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderVisibleComponent$2$1", f = "DynamicLayout.kt", i = {}, l = {1043}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderVisibleComponent$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ AnalyticsEngine $analyticsEngine;
    final /* synthetic */ String $appearEmitKey;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent $component;
    final /* synthetic */ String $componentPath;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$RenderVisibleComponent$2$1(LayoutComponent layoutComponent, String str, AnalyticsEngine analyticsEngine, BindsValue bindsValue, String str2, Continuation<? super DynamicLayoutKt$RenderVisibleComponent$2$1> continuation) {
        super(2, continuation);
        this.$component = layoutComponent;
        this.$componentPath = str;
        this.$analyticsEngine = analyticsEngine;
        this.$bindValue = bindsValue;
        this.$appearEmitKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderVisibleComponent$2$1(this.$component, this.$componentPath, this.$analyticsEngine, this.$bindValue, this.$appearEmitKey, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            ActionEvent actionEvent = ActionEvent.ON_APPEAR;
            LayoutComponent layoutComponent = this.$component;
            String str = this.$componentPath;
            AnalyticsEngine analyticsEngine = this.$analyticsEngine;
            BindsValue bindsValue = this.$bindValue;
            String str2 = this.$appearEmitKey;
            this.label = 1;
            if (DynamicLayoutKt.emitAnalyticsState$default(actionEvent, layoutComponent, str, analyticsEngine, bindsValue, null, null, str2, this, 96, null) == coroutine_suspended) {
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
        return ((DynamicLayoutKt$RenderVisibleComponent$2$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
