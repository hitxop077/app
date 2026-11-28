package net.one97.storefront.ads;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "net.one97.storefront.ads.AdsManager", f = "AdsManager.kt", i = {0}, l = {SDKConstants.REQUEST_CODE_UPI_SET_PIN}, m = "onMediaEventPause$storefront_release", n = {"it"}, s = {"L$0"})
public final class AdsManager$onMediaEventPause$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdsManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdsManager$onMediaEventPause$1(AdsManager adsManager, Continuation<? super AdsManager$onMediaEventPause$1> continuation) {
        super(continuation);
        this.this$0 = adsManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.onMediaEventPause$storefront_release(null, this);
    }
}
