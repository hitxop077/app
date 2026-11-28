package com.paytm.sprint.sdk.sdui.engine;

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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderSwitch$1$1", f = "DynamicLayout.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderSwitch$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $checked$delegate;
    final /* synthetic */ String $groupValue;
    final /* synthetic */ String $stateKey;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$RenderSwitch$1$1(String str, String str2, BindsValue bindsValue, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super DynamicLayoutKt$RenderSwitch$1$1> continuation) {
        super(2, continuation);
        this.$stateKey = str;
        this.$groupValue = str2;
        this.$bindValue = bindsValue;
        this.$checked$delegate = fjjWA4N;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderSwitch$1$1(this.$stateKey, this.$groupValue, this.$bindValue, this.$checked$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$stateKey;
        if (str == null) {
            return Unit.INSTANCE;
        }
        if (this.$groupValue != null) {
            zBooleanValue = Intrinsics.areEqual(DynamicLayoutKt.RenderSwitch$coerceString(this.$bindValue.getValue(str)), this.$groupValue);
        } else {
            Boolean boolRenderSwitch$coerceBool = DynamicLayoutKt.RenderSwitch$coerceBool(this.$bindValue.getValue(str));
            if (boolRenderSwitch$coerceBool == null) {
                return Unit.INSTANCE;
            }
            zBooleanValue = boolRenderSwitch$coerceBool.booleanValue();
        }
        if (zBooleanValue != DynamicLayoutKt.RenderSwitch$lambda$615(this.$checked$delegate)) {
            DynamicLayoutKt.RenderSwitch$lambda$616(this.$checked$delegate, zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$RenderSwitch$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
