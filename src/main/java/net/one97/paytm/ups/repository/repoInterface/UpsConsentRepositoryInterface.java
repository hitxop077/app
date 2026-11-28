package net.one97.paytm.ups.repository.repoInterface;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import net.one97.paytm.ups.listener.ConsentFetchListener;
import net.one97.paytm.ups.listener.GetConsentListener;
import net.one97.paytm.ups.listener.UpdateConsentListener;
import net.one97.paytm.ups.listener.UpdateMultiConsentListener;
import net.one97.paytm.ups.listener.UpdateSingleConsentListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\tH&J \u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u000eH&J*\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0010H&J>\u0010\n\u001a\u00020\u00032\"\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\u0012j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r`\u00132\b\b\u0002\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0014H&J$\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0018\u00010\u00162\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0006H&¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/ups/repository/repoInterface/UpsConsentRepositoryInterface;", "", "getConsent", "", "consentKeys", "", "", "listener", "Lnet/one97/paytm/ups/listener/GetConsentListener;", "Lnet/one97/paytm/ups/listener/ConsentFetchListener;", "updateConsent", "consentKey", "isConsentOn", "", "Lnet/one97/paytm/ups/listener/UpdateConsentListener;", "immediateSync", "Lnet/one97/paytm/ups/listener/UpdateSingleConsentListener;", "consentKeyMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Lnet/one97/paytm/ups/listener/UpdateMultiConsentListener;", "checkConsentsAvailable", "", "checkConsentValue", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface UpsConsentRepositoryInterface {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void updateConsent$default(UpsConsentRepositoryInterface upsConsentRepositoryInterface, String str, boolean z10, boolean z11, UpdateSingleConsentListener updateSingleConsentListener, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateConsent");
            }
            if ((i10 & 4) != 0) {
                z11 = false;
            }
            upsConsentRepositoryInterface.updateConsent(str, z10, z11, updateSingleConsentListener);
        }

        public static /* synthetic */ void updateConsent$default(UpsConsentRepositoryInterface upsConsentRepositoryInterface, HashMap map, boolean z10, UpdateMultiConsentListener updateMultiConsentListener, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateConsent");
            }
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            upsConsentRepositoryInterface.updateConsent((HashMap<String, Boolean>) map, z10, updateMultiConsentListener);
        }
    }

    boolean checkConsentValue(String consentKey);

    Map<String, Boolean> checkConsentsAvailable(List<String> consentKeys);

    void getConsent(List<String> consentKeys, ConsentFetchListener listener);

    void getConsent(List<String> consentKeys, GetConsentListener listener);

    void updateConsent(String consentKey, boolean isConsentOn, UpdateConsentListener listener);

    void updateConsent(String consentKey, boolean isConsentOn, boolean immediateSync, UpdateSingleConsentListener listener);

    void updateConsent(HashMap<String, Boolean> consentKeyMap, boolean immediateSync, UpdateMultiConsentListener listener);
}
