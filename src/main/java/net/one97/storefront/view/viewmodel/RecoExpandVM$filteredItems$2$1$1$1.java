package net.one97.storefront.view.viewmodel;

import androidx.lifecycle.AfGFIA;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.RecoExpandHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.view.viewmodel.RecoExpandVM$filteredItems$2$1$1$1", f = "RecoExpandVM.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
public final class RecoExpandVM$filteredItems$2$1$1$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ View $it;
    final /* synthetic */ RecoExpandHelper $recoExpandHelper;
    final /* synthetic */ AfGFIA $this_apply;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecoExpandVM$filteredItems$2$1$1$1(AfGFIA afGFIA, RecoExpandHelper recoExpandHelper, View view, Continuation<? super RecoExpandVM$filteredItems$2$1$1$1> continuation) {
        super(2, continuation);
        this.$this_apply = afGFIA;
        this.$recoExpandHelper = recoExpandHelper;
        this.$it = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecoExpandVM$filteredItems$2$1$1$1(this.$this_apply, this.$recoExpandHelper, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AfGFIA afGFIA;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            AfGFIA afGFIA2 = this.$this_apply;
            RecoExpandHelper recoExpandHelper = this.$recoExpandHelper;
            View view = this.$it;
            this.L$0 = afGFIA2;
            this.label = 1;
            Object filteredItemsForReco$storefront_release = recoExpandHelper.getFilteredItemsForReco$storefront_release(view, this);
            if (filteredItemsForReco$storefront_release == coroutine_suspended) {
                return coroutine_suspended;
            }
            afGFIA = afGFIA2;
            obj = filteredItemsForReco$storefront_release;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            afGFIA = (AfGFIA) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        afGFIA.setValue(obj);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((RecoExpandVM$filteredItems$2$1$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
