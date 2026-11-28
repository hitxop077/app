package net.one97.paytm.ups.listener;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H&¨\u0006\t"}, d2 = {"Lnet/one97/paytm/ups/listener/UpdateConsentListener;", "", "onConsentUpdated", "", "hasErrors", "", "consent", "", "updatedConsentValue", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface UpdateConsentListener {
    void onConsentUpdated(boolean hasErrors, String consent, boolean updatedConsentValue);
}
