package net.one97.storefront.ads.utils;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.ads.modal.AdsTaskModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.ads.utils.AdsViewability$startVideo$1$1", f = "AdsViewability.kt", i = {}, l = {384}, m = "invokeSuspend", n = {}, s = {})
public final class AdsViewability$startVideo$1$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ AdsTaskModel $it;
    final /* synthetic */ AdsTaskModel $task;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdsViewability$startVideo$1$1(AdsTaskModel adsTaskModel, AdsTaskModel adsTaskModel2, Continuation<? super AdsViewability$startVideo$1$1> continuation) {
        super(2, continuation);
        this.$task = adsTaskModel;
        this.$it = adsTaskModel2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdsViewability$startVideo$1$1(this.$task, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            if (AdsViewability.adViewableImpressionSet.contains(this.$task.getAdsEntity().getAdId())) {
                AdsViewability.INSTANCE.logD("Already fired viewable impression for " + this.$task.getAdsEntity().getAdId());
                return Unit.INSTANCE;
            }
            AdsViewability adsViewability = AdsViewability.INSTANCE;
            adsViewability.logD("Rechecking viewability for task " + this.$task.getAdsEntity().getAdId());
            this.$task.getAdsEntity().setVideoStartedAt(System.currentTimeMillis());
            AdsTaskModel adsTaskModel = this.$it;
            this.label = 1;
            if (adsViewability.recheckViewabilityForTask(adsTaskModel, this) == coroutine_suspended) {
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
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((AdsViewability$startVideo$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
