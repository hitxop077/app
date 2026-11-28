package net.one97.paytm.ups.listener;

import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import kotlin.Metadata;
import net.one97.paytm.ups.network.model.consent.MultiPutConsentResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, d2 = {"Lnet/one97/paytm/ups/listener/UpdateMultiConsentListener;", "Lnet/one97/paytm/ups/listener/ConsentListener;", "onConsentUpdateSuccess", "", "syncedWithServer", "", "consentUpdateResponse", "Lnet/one97/paytm/ups/network/model/consent/MultiPutConsentResponse;", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface UpdateMultiConsentListener extends ConsentListener {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onConsentUpdateFailure(UpdateMultiConsentListener updateMultiConsentListener, boolean z10, NetworkResponse networkResponse, NetworkCustomError networkCustomError, Integer num) {
            ConsentListener.DefaultImpls.onConsentUpdateFailure(updateMultiConsentListener, z10, networkResponse, networkCustomError, num);
        }

        public static /* synthetic */ void onConsentUpdateSuccess$default(UpdateMultiConsentListener updateMultiConsentListener, boolean z10, MultiPutConsentResponse multiPutConsentResponse, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onConsentUpdateSuccess");
            }
            if ((i10 & 2) != 0) {
                multiPutConsentResponse = null;
            }
            updateMultiConsentListener.onConsentUpdateSuccess(z10, multiPutConsentResponse);
        }

        public static void syncNotRequired(UpdateMultiConsentListener updateMultiConsentListener) {
            ConsentListener.DefaultImpls.syncNotRequired(updateMultiConsentListener);
        }
    }

    void onConsentUpdateSuccess(boolean syncedWithServer, MultiPutConsentResponse consentUpdateResponse);
}
