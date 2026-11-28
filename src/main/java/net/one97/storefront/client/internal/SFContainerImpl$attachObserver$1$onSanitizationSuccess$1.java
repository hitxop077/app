package net.one97.storefront.client.internal;

import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.client.internal.SFContainerImpl$attachObserver$1$onSanitizationSuccess$1", f = "SFContainerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SFContainerImpl$attachObserver$1$onSanitizationSuccess$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ SanitizedResponseModel $data;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFContainerImpl$attachObserver$1$onSanitizationSuccess$1(SanitizedResponseModel sanitizedResponseModel, Continuation<? super SFContainerImpl$attachObserver$1$onSanitizationSuccess$1> continuation) {
        super(2, continuation);
        this.$data = sanitizedResponseModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SFContainerImpl$attachObserver$1$onSanitizationSuccess$1(this.$data, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            Objects.toString(Thread.currentThread());
            SFArtifact.getInstance().getCommunicationListener().handleSFViewsViaVertical(SFArtifact.getInstance().getContext(), this.$data.getNonUIWidgets());
        } catch (Exception e10) {
            LogUtils.e(SFContainerImpl.INSTANCE.getTAG(), "Error handling nonUIWidgets", e10);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((SFContainerImpl$attachObserver$1$onSanitizationSuccess$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
