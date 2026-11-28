package net.one97.paytm.phoenix.provider;

import android.content.Context;
import android.webkit.WebResourceResponse;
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
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Landroid/webkit/WebResourceResponse;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Landroid/webkit/WebResourceResponse;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.paytm.phoenix.provider.PhoenixGetLangInterceptRequestProviderImpl$getLanguagesForServiceID$2$1", f = "PhoenixGetLangInterceptRequestProviderImpl.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
public final class PhoenixGetLangInterceptRequestProviderImpl$getLanguagesForServiceID$2$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super WebResourceResponse>, Object> {
    final /* synthetic */ Context $it;
    final /* synthetic */ String $serviceId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoenixGetLangInterceptRequestProviderImpl$getLanguagesForServiceID$2$1(String str, Context context, Continuation<? super PhoenixGetLangInterceptRequestProviderImpl$getLanguagesForServiceID$2$1> continuation) {
        super(2, continuation);
        this.$serviceId = str;
        this.$it = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhoenixGetLangInterceptRequestProviderImpl$getLanguagesForServiceID$2$1(this.$serviceId, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
        net.one97.paytm.phoenix.util.QLaNltKD qLaNltKD = new net.one97.paytm.phoenix.util.QLaNltKD();
        String str = this.$serviceId;
        Context context = this.$it;
        this.label = 1;
        Object objDUI84 = qLaNltKD.dUI84(str, context, this);
        return objDUI84 == coroutine_suspended ? coroutine_suspended : objDUI84;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super WebResourceResponse> continuation) {
        return ((PhoenixGetLangInterceptRequestProviderImpl$getLanguagesForServiceID$2$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
