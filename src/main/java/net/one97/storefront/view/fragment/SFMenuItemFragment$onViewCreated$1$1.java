package net.one97.storefront.view.fragment;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.view.fragment.SFMenuItemFragment$onViewCreated$1$1", f = "SFMenuItemFragment.kt", i = {}, l = {130, 130}, m = "invokeSuspend", n = {}, s = {})
public final class SFMenuItemFragment$onViewCreated$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ConstraintLayout $sheet;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SFMenuItemFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFMenuItemFragment$onViewCreated$1$1(SFMenuItemFragment sFMenuItemFragment, ConstraintLayout constraintLayout, Continuation<? super SFMenuItemFragment$onViewCreated$1$1> continuation) {
        super(2, continuation);
        this.this$0 = sFMenuItemFragment;
        this.$sheet = constraintLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SFMenuItemFragment$onViewCreated$1$1 sFMenuItemFragment$onViewCreated$1$1 = new SFMenuItemFragment$onViewCreated$1$1(this.this$0, this.$sheet, continuation);
        sFMenuItemFragment$onViewCreated$1$1.L$0 = obj;
        return sFMenuItemFragment$onViewCreated$1$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        if (((kotlin.jvm.functions.Function1) r6).invoke(r5) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4f
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L44
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r5.L$0
            kotlinx.coroutines.QLaNltKD r6 = (kotlinx.coroutines.QLaNltKD) r6
            net.one97.storefront.view.fragment.SFMenuItemFragment r1 = r5.this$0
            java.util.List r1 = net.one97.storefront.view.fragment.SFMenuItemFragment.access$getViews$p(r1)
            if (r1 == 0) goto L4f
            net.one97.storefront.view.fragment.SFMenuItemFragment r1 = r5.this$0
            java.util.List r4 = net.one97.storefront.view.fragment.SFMenuItemFragment.access$getViews$p(r1)
            if (r4 != 0) goto L3b
            java.lang.String r4 = "views"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r4 = 0
        L3b:
            r5.label = r3
            java.lang.Object r6 = r1.triggerPrefetchedResponseRendering(r6, r4, r5)
            if (r6 != r0) goto L44
            goto L4e
        L44:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r5.label = r2
            java.lang.Object r6 = r6.invoke(r5)
            if (r6 != r0) goto L4f
        L4e:
            return r0
        L4f:
            androidx.constraintlayout.widget.ConstraintLayout r6 = r5.$sheet
            net.one97.storefront.view.fragment.SFMenuItemFragment$onViewCreated$1$1$invokeSuspend$$inlined$doOnPreDraw$1 r0 = new net.one97.storefront.view.fragment.SFMenuItemFragment$onViewCreated$1$1$invokeSuspend$$inlined$doOnPreDraw$1
            r0.<init>()
            androidx.core.view.QChIE25g.eszJ2B0a(r6, r0)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.view.fragment.SFMenuItemFragment$onViewCreated$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((SFMenuItemFragment$onViewCreated$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
