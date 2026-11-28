package com.paytm.network.networkstate;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.network.networkstate.NetworkStateUIManager$showSlowNetBanner$2$1", f = "NetworkStateUIManager.kt", i = {}, l = {272}, m = "invokeSuspend", n = {}, s = {})
public final class NetworkStateUIManager$showSlowNetBanner$2$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ NetworkStateUIManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkStateUIManager$showSlowNetBanner$2$1(NetworkStateUIManager networkStateUIManager, Continuation<? super NetworkStateUIManager$showSlowNetBanner$2$1> continuation) {
        super(2, continuation);
        this.this$0 = networkStateUIManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NetworkStateUIManager$showSlowNetBanner$2$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (VX4rr.aXYSYCVY(4000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.hideAllBanners();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((NetworkStateUIManager$showSlowNetBanner$2$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
