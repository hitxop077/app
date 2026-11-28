package net.one97.paytm.ups.listener;

import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import kotlin.Metadata;
import net.one97.paytm.ups.network.model.consent.ConsentUpdateResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, d2 = {"Lnet/one97/paytm/ups/listener/UpdateSingleConsentListener;", "Lnet/one97/paytm/ups/listener/ConsentListener;", "onConsentUpdateSuccess", "", "syncedWithServer", "", "consentUpdateResponse", "Lnet/one97/paytm/ups/network/model/consent/ConsentUpdateResponse;", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface UpdateSingleConsentListener extends ConsentListener {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onConsentUpdateFailure(UpdateSingleConsentListener updateSingleConsentListener, boolean z10, NetworkResponse networkResponse, NetworkCustomError networkCustomError, Integer num) {
            ConsentListener.DefaultImpls.onConsentUpdateFailure(updateSingleConsentListener, z10, networkResponse, networkCustomError, num);
        }

        public static /* synthetic */ void onConsentUpdateSuccess$default(UpdateSingleConsentListener updateSingleConsentListener, boolean z10, ConsentUpdateResponse consentUpdateResponse, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onConsentUpdateSuccess");
            }
            if ((i10 & 2) != 0) {
                consentUpdateResponse = null;
            }
            updateSingleConsentListener.onConsentUpdateSuccess(z10, consentUpdateResponse);
        }

        public static void syncNotRequired(UpdateSingleConsentListener updateSingleConsentListener) {
            ConsentListener.DefaultImpls.syncNotRequired(updateSingleConsentListener);
        }
    }

    void onConsentUpdateSuccess(boolean syncedWithServer, ConsentUpdateResponse consentUpdateResponse);
}
