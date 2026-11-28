package net.one97.storefront.sfpopuplanding.ui;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.databinding.FragmentSfPopupLandingBinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.sfpopuplanding.ui.SFPopupLandingFragment$onClick$1$run$1", f = "SFPopupLandingFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SFPopupLandingFragment$onClick$1$run$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SFPopupLandingFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFPopupLandingFragment$onClick$1$run$1(SFPopupLandingFragment sFPopupLandingFragment, Continuation<? super SFPopupLandingFragment$onClick$1$run$1> continuation) {
        super(2, continuation);
        this.this$0 = sFPopupLandingFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SFPopupLandingFragment$onClick$1$run$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.this$0.isAdded()) {
            FragmentSfPopupLandingBinding fragmentSfPopupLandingBinding = this.this$0.binding;
            if (fragmentSfPopupLandingBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentSfPopupLandingBinding = null;
            }
            fragmentSfPopupLandingBinding.parentCardview.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((SFPopupLandingFragment$onClick$1$run$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
