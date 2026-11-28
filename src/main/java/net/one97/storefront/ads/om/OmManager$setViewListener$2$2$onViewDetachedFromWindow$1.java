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

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.ads.om.OmManager$setViewListener$2$2$onViewDetachedFromWindow$1", f = "OmManager.kt", i = {}, l = {434}, m = "invokeSuspend", n = {}, s = {})
public final class OmManager$setViewListener$2$2$onViewDetachedFromWindow$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $adsId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OmManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OmManager$setViewListener$2$2$onViewDetachedFromWindow$1(OmManager omManager, String str, Continuation<? super OmManager$setViewListener$2$2$onViewDetachedFromWindow$1> continuation) {
        super(2, continuation);
        this.this$0 = omManager;
        this.$adsId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OmManager$setViewListener$2$2$onViewDetachedFromWindow$1 omManager$setViewListener$2$2$onViewDetachedFromWindow$1 = new OmManager$setViewListener$2$2$onViewDetachedFromWindow$1(this.this$0, this.$adsId, continuation);
        omManager$setViewListener$2$2$onViewDetachedFromWindow$1.L$0 = obj;
        return omManager$setViewListener$2$2$onViewDetachedFromWindow$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
            OmManager omManager = this.this$0;
            String str = this.$adsId;
            this.label = 1;
            if (omManager.finishSessionForBanner(str, qLaNltKD, this) == coroutine_suspended) {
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
        return ((OmManager$setViewListener$2$2$onViewDetachedFromWindow$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
