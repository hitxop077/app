package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderSearchBar$2$1", f = "DynamicLayout.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderSearchBar$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent.SearchBar $component;
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $fieldValue$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$RenderSearchBar$2$1(LayoutComponent.SearchBar searchBar, BindsValue bindsValue, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super DynamicLayoutKt$RenderSearchBar$2$1> continuation) {
        super(2, continuation);
        this.$component = searchBar;
        this.$bindValue = bindsValue;
        this.$fieldValue$delegate = fjjWA4N;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderSearchBar$2$1(this.$component, this.$bindValue, this.$fieldValue$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String stateKey = this.$component.getStateKey();
        if (stateKey == null) {
            return Unit.INSTANCE;
        }
        Object value = this.$bindValue.getValue(stateKey);
        if (value == null || (string = value.toString()) == null) {
            return Unit.INSTANCE;
        }
        if (!Intrinsics.areEqual(string, DynamicLayoutKt.RenderSearchBar$lambda$535(this.$fieldValue$delegate).oZ7qYn())) {
            this.$fieldValue$delegate.setValue(new androidx.compose.ui.text.input.CWlPQz9u(string, androidx.compose.ui.text.ECK8f.eszJ2B0a(string.length()), (androidx.compose.ui.text.Kuh1mAB7) null, 4, (DefaultConstructorMarker) null));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$RenderSearchBar$2$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
