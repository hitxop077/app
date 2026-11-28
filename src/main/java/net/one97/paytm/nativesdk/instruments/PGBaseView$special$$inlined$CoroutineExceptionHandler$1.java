package net.one97.paytm.nativesdk.instruments;

import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.QChIE25g;
import net.one97.paytm.nativesdk.PaytmSDK;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"net/one97/paytm/nativesdk/instruments/PGBaseView$special$$inlined$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/QChIE25g;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PGBaseView$special$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements QChIE25g {
    final /* synthetic */ PGBaseView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PGBaseView$special$$inlined$CoroutineExceptionHandler$1(QChIE25g.MY3jR mY3jR, PGBaseView pGBaseView) {
        super(mY3jR);
        this.this$0 = pGBaseView;
    }

    @Override // kotlinx.coroutines.QChIE25g
    public void handleException(CoroutineContext context, Throwable exception) {
        if (PaytmSDK.getCallbackListener() != null) {
            PaytmSDK.getCallbackListener().logException(this.this$0.getClass().getSimpleName(), "Coroutine exception caught", exception);
        }
    }
}
