package net.one97.paytm.phoenix.provider;

import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u000fJ$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH&J,\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tH&J\u001a\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixRevokeConsentProvider;", "", "checkConsentStatus", "", "clientId", "", "activity", "Landroid/content/Context;", "consentData", "Lnet/one97/paytm/phoenix/provider/PhoenixRevokeConsentProvider$RevokeConsentProviderListener;", "updateConsentStatus", "isConsentFlow", "", "clearCacheForMiniApp", "aId", "RevokeConsentProviderListener", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixRevokeConsentProvider {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixRevokeConsentProvider$RevokeConsentProviderListener;", "", "getConsentData", "", "isConsentStatus", "", "isApiSuccess", "errorCode", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface RevokeConsentProviderListener {

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class DefaultImpls {
            public static /* synthetic */ void getConsentData$default(RevokeConsentProviderListener revokeConsentProviderListener, boolean z10, boolean z11, String str, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getConsentData");
                }
                if ((i10 & 1) != 0) {
                    z10 = false;
                }
                if ((i10 & 4) != 0) {
                    str = null;
                }
                revokeConsentProviderListener.getConsentData(z10, z11, str);
            }
        }

        void getConsentData(boolean isConsentStatus, boolean isApiSuccess, String errorCode);
    }

    void checkConsentStatus(String clientId, Context activity, RevokeConsentProviderListener consentData);

    void clearCacheForMiniApp(String aId, Context activity);

    void updateConsentStatus(String clientId, Context activity, boolean isConsentFlow, RevokeConsentProviderListener consentData);
}
