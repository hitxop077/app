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
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.client.internal.SFReminderHandler$handleLocalRemindersForSecondaryConfig$1$1", f = "SFReminderHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SFReminderHandler$handleLocalRemindersForSecondaryConfig$1$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ SFRVHybridAdapter<?> $rv;
    final /* synthetic */ int $viewPos;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFReminderHandler$handleLocalRemindersForSecondaryConfig$1$1(int i10, SFRVHybridAdapter<?> sFRVHybridAdapter, Continuation<? super SFReminderHandler$handleLocalRemindersForSecondaryConfig$1$1> continuation) {
        super(2, continuation);
        this.$viewPos = i10;
        this.$rv = sFRVHybridAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SFReminderHandler$handleLocalRemindersForSecondaryConfig$1$1(this.$viewPos, this.$rv, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LogUtils.d("SFCacheManager", "updating widget on index " + this.$viewPos);
        this.$rv.notifyModelChanged(this.$viewPos);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((SFReminderHandler$handleLocalRemindersForSecondaryConfig$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
