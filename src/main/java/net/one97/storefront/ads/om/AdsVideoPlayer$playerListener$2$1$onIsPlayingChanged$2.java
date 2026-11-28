package net.one97.storefront.ads.om;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.ads.AdsManager;
import net.one97.storefront.ads.modal.AdsEntity;
import net.one97.storefront.ads.modal.AdsTaskModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.ads.om.AdsVideoPlayer$playerListener$2$1$onIsPlayingChanged$2", f = "AdsVideoPlayer.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
public final class AdsVideoPlayer$playerListener$2$1$onIsPlayingChanged$2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AdsVideoPlayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdsVideoPlayer$playerListener$2$1$onIsPlayingChanged$2(AdsVideoPlayer adsVideoPlayer, Continuation<? super AdsVideoPlayer$playerListener$2$1$onIsPlayingChanged$2> continuation) {
        super(2, continuation);
        this.this$0 = adsVideoPlayer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdsVideoPlayer$playerListener$2$1$onIsPlayingChanged$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            AdsVideoPlayer.INSTANCE.getTAG();
            AdsEntity adsEntity = this.this$0.adsEntity;
            if (adsEntity != null) {
                adsEntity.setVideoPlaying(false);
            }
            AdsManager adsManager = AdsManager.INSTANCE;
            AdsTaskModel adsTaskModel = this.this$0.adsTaskModel;
            this.label = 1;
            if (adsManager.onMediaEventPause$storefront_release(adsTaskModel, this) == coroutine_suspended) {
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
        return ((AdsVideoPlayer$playerListener$2$1$onIsPlayingChanged$2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
