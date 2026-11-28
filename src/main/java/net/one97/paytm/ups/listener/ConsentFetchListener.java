package net.one97.paytm.ups.listener;

import kotlin.Metadata;
import net.one97.paytm.ups.network.model.consent.ConsentStatus;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lnet/one97/paytm/ups/listener/ConsentFetchListener;", "", "onConsentFetchSuccess", "", "consentStatus", "Lnet/one97/paytm/ups/network/model/consent/ConsentStatus;", "onConsentFetchFailure", "statusCode", "", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ConsentFetchListener {
    void onConsentFetchFailure(int statusCode);

    void onConsentFetchSuccess(ConsentStatus consentStatus);
}
