package net.one97.paytm.nativesdk.unified_onus;

import kotlin.Metadata;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH'J\"\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\rH'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/unified_onus/IUnifiedDataProvider;", "", "offerApply", "", "offerApplyRequestParams", "Lnet/one97/paytm/nativesdk/unified_onus/OnUsOfferApplyRequestParams;", SFMiYa.EXTRAS, "Lnet/one97/paytm/nativesdk/unified_onus/ExtraParamCarrier;", "callback", "Lnet/one97/paytm/nativesdk/unified_onus/IOfferApplyResponseListener;", "offerDiscovery", "onUsDiscoveryRequestParams", "Lnet/one97/paytm/nativesdk/unified_onus/OnUsDiscoveryRequestParams;", "Lnet/one97/paytm/nativesdk/unified_onus/IOfferDiscoveryResponseListener;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IUnifiedDataProvider {
    void offerApply(OnUsOfferApplyRequestParams offerApplyRequestParams, ExtraParamCarrier extras, IOfferApplyResponseListener callback);

    void offerDiscovery(OnUsDiscoveryRequestParams onUsDiscoveryRequestParams, ExtraParamCarrier extras, IOfferDiscoveryResponseListener callback);
}
