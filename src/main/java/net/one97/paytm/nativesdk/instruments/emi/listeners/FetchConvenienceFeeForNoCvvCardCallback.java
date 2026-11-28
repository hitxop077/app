package net.one97.paytm.nativesdk.instruments.emi.listeners;

import kotlin.Metadata;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/listeners/FetchConvenienceFeeForNoCvvCardCallback;", "", "fetchConvenienceFee", "", "finalTxnAmount", "", BaseViewModel.PaymentType.CARD, "unifiedOfferBody", "Lnet/one97/paytm/nativesdk/common/model/applyOffer/UnifiedOfferBody;", "planId", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FetchConvenienceFeeForNoCvvCardCallback {
    void fetchConvenienceFee(double finalTxnAmount, Object card, UnifiedOfferBody unifiedOfferBody, String planId);
}
