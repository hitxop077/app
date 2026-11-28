package net.one97.paytm.dynamic.module.h5sdk;

import Ac.HicDZW;
import com.paytm.network.dns.DNSPrefetch;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.paytm.dynamic.module.h5sdk.H5InternalDeeplinkHandler$handleDeeplink$3$onAppDataFetched$1$1$1", f = "H5InternalDeeplinkHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class H5InternalDeeplinkHandler$handleDeeplink$3$onAppDataFetched$1$1$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $it;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H5InternalDeeplinkHandler$handleDeeplink$3$onAppDataFetched$1$1$1(String str, Continuation<? super H5InternalDeeplinkHandler$handleDeeplink$3$onAppDataFetched$1$1$1> continuation) {
        super(2, continuation);
        this.$it = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new H5InternalDeeplinkHandler$handleDeeplink$3$onAppDataFetched$1$1$1(this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            String strQLLw0g = PaytmPhoenixCommonUtil.eszJ2B0a.qLLw0g(this.$it);
            ArrayList arrayList = new ArrayList();
            arrayList.add(strQLLw0g);
            DNSPrefetch.INSTANCE.preFetchDNSDomains(arrayList.toString());
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            e10.getMessage();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((H5InternalDeeplinkHandler$handleDeeplink$3$onAppDataFetched$1$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
