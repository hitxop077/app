package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderSearchBar$3$1", f = "DynamicLayout.kt", i = {}, l = {5983, 5991}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderSearchBar$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $isFocused$delegate;
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $rollerIndex$delegate;
    final /* synthetic */ LayoutComponent.SearchBarPlaceholder $rollerPh;
    final /* synthetic */ String $text;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$RenderSearchBar$3$1(String str, LayoutComponent.SearchBarPlaceholder searchBarPlaceholder, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, Continuation<? super DynamicLayoutKt$RenderSearchBar$3$1> continuation) {
        super(2, continuation);
        this.$text = str;
        this.$rollerPh = searchBarPlaceholder;
        this.$isFocused$delegate = fjjWA4N;
        this.$rollerIndex$delegate = fjjWA4N2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderSearchBar$3$1(this.$text, this.$rollerPh, this.$isFocused$delegate, this.$rollerIndex$delegate, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
    
        if (kotlinx.coroutines.VX4rr.aXYSYCVY(r1, r6) == r0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a8, code lost:
    
        if (kotlinx.coroutines.VX4rr.aXYSYCVY(r4, r6) == r0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00aa, code lost:
    
        return r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:26:0x005c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00a8 -> B:42:0x00ab). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderSearchBar$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$RenderSearchBar$3$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
