package net.one97.storefront.client.internal;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.client.SFLifeCycleDataModel;
import net.one97.storefront.utils.LevelUpUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.view.viewmodel.HomeResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.client.internal.SFContainerImpl$updateViewStateAndReload$1", f = "SFContainerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SFContainerImpl$updateViewStateAndReload$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ String $itemTag;
    final /* synthetic */ SFLifeCycleDataModel $lifecycleModel;
    int label;
    final /* synthetic */ SFContainerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFContainerImpl$updateViewStateAndReload$1(int i10, SFContainerImpl sFContainerImpl, String str, SFLifeCycleDataModel sFLifeCycleDataModel, Continuation<? super SFContainerImpl$updateViewStateAndReload$1> continuation) {
        super(2, continuation);
        this.$index = i10;
        this.this$0 = sFContainerImpl;
        this.$itemTag = str;
        this.$lifecycleModel = sFLifeCycleDataModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SFContainerImpl$updateViewStateAndReload$1(this.$index, this.this$0, this.$itemTag, this.$lifecycleModel, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LevelUpUtils levelUpUtils = LevelUpUtils.INSTANCE;
        int i10 = this.$index;
        HomeResponse previousHomeResponse = this.this$0.getPreviousHomeResponse();
        levelUpUtils.print("view.it?.lifecycleOwner?.lifecycleScope?  == inside notify for Index " + i10 + " " + (previousHomeResponse != null ? previousHomeResponse.getPageId() : null));
        LogUtils.d("SFFluxManager", "refreshConfigWidget called " + this.$index + " with meta " + this.$itemTag);
        this.$lifecycleModel.getRvadapter().notifyModelChanged(this.$index);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((SFContainerImpl$updateViewStateAndReload$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
