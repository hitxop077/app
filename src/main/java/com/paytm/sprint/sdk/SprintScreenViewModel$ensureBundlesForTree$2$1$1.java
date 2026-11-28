package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.template.LoadState;
import com.paytm.sprint.sdk.template.TemplateBundleRegistry;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lcom/paytm/sprint/sdk/template/LoadState;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lcom/paytm/sprint/sdk/template/LoadState;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$ensureBundlesForTree$2$1$1", f = "SprintScreenViewModel.kt", i = {}, l = {1830}, m = "invokeSuspend", n = {}, s = {})
public final class SprintScreenViewModel$ensureBundlesForTree$2$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super LoadState>, Object> {
    final /* synthetic */ String $name;
    int label;
    final /* synthetic */ SprintScreenViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SprintScreenViewModel$ensureBundlesForTree$2$1$1(String str, SprintScreenViewModel sprintScreenViewModel, Continuation<? super SprintScreenViewModel$ensureBundlesForTree$2$1$1> continuation) {
        super(2, continuation);
        this.$name = str;
        this.this$0 = sprintScreenViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SprintScreenViewModel$ensureBundlesForTree$2$1$1(this.$name, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        TemplateBundleRegistry templateBundleRegistry = TemplateBundleRegistry.INSTANCE;
        String str = this.$name;
        Integer num = (Integer) this.this$0.currentBundleVersions.get(this.$name);
        this.label = 1;
        Object objEnsureLoaded = templateBundleRegistry.ensureLoaded(str, num, this);
        return objEnsureLoaded == coroutine_suspended ? coroutine_suspended : objEnsureLoaded;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super LoadState> continuation) {
        return ((SprintScreenViewModel$ensureBundlesForTree$2$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
