package net.one97.paytm.ups.listener;

import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J9\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/ups/listener/ConsentListener;", "", "onConsentUpdateFailure", "", "syncedWithServer", "", "networkResponse", "Lcom/paytm/network/model/NetworkResponse;", "networkCustomError", "Lcom/paytm/network/model/NetworkCustomError;", "statusCode", "", "(ZLcom/paytm/network/model/NetworkResponse;Lcom/paytm/network/model/NetworkCustomError;Ljava/lang/Integer;)V", "syncNotRequired", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ConsentListener {
    void onConsentUpdateFailure(boolean syncedWithServer, NetworkResponse networkResponse, NetworkCustomError networkCustomError, Integer statusCode);

    void syncNotRequired();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void onConsentUpdateFailure$default(ConsentListener consentListener, boolean z10, NetworkResponse networkResponse, NetworkCustomError networkCustomError, Integer num, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onConsentUpdateFailure");
            }
            if ((i10 & 2) != 0) {
                networkResponse = null;
            }
            if ((i10 & 4) != 0) {
                networkCustomError = null;
            }
            if ((i10 & 8) != 0) {
                num = null;
            }
            consentListener.onConsentUpdateFailure(z10, networkResponse, networkCustomError, num);
        }

        public static void syncNotRequired(ConsentListener consentListener) {
        }

        public static void onConsentUpdateFailure(ConsentListener consentListener, boolean z10, NetworkResponse networkResponse, NetworkCustomError networkCustomError, Integer num) {
        }
    }
}
