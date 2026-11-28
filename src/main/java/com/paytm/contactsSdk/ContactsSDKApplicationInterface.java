package com.paytm.contactsSdk;

import android.widget.Toast;
import com.paytm.contactsSdk.ContactsSDKApplicationInterface;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.models.HawkEyeModel;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.ups.listener.UpdateConsentListener;
import net.one97.paytm.ups.provider.UpsJarvisInterface;
import p497q7.XbU7b;
import tggxc6x.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u0004J\u0011\u0010\r\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H&¢\u0006\u0004\b\u000f\u0010\u0007J\u000f\u0010\u0010\u001a\u00020\u0005H&¢\u0006\u0004\b\u0010\u0010\u0007J\u000f\u0010\u0011\u001a\u00020\bH&¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\bH&¢\u0006\u0004\b\u0013\u0010\nJ\u000f\u0010\u0014\u001a\u00020\bH&¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\bH&¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0016H&¢\u0006\u0004\b\u001e\u0010\u0018J\u000f\u0010\u001f\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0016H&¢\u0006\u0004\b!\u0010\u0018J\u000f\u0010\"\u001a\u00020\u0016H&¢\u0006\u0004\b\"\u0010\u0018J\u000f\u0010#\u001a\u00020\u001bH\u0016¢\u0006\u0004\b#\u0010 J\u000f\u0010$\u001a\u00020\u0005H&¢\u0006\u0004\b$\u0010\u0007J\u000f\u0010%\u001a\u00020\u0005H&¢\u0006\u0004\b%\u0010\u0007J\u000f\u0010&\u001a\u00020\u001bH&¢\u0006\u0004\b&\u0010 J\u0017\u0010)\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH&¢\u0006\u0004\b+\u0010\nJ\u000f\u0010,\u001a\u00020\u0005H&¢\u0006\u0004\b,\u0010\u0007J\u000f\u0010-\u001a\u00020\u0016H&¢\u0006\u0004\b-\u0010\u0018J\u000f\u0010.\u001a\u00020\u0005H&¢\u0006\u0004\b.\u0010\u0007¨\u0006/À\u0006\u0003"}, d2 = {"Lcom/paytm/contactsSdk/ContactsSDKApplicationInterface;", "Lnet/one97/paytm/ups/provider/UpsJarvisInterface;", "", "getContactsSdkBaseURL", "()Ljava/lang/String;", "", "getIsStage", "()Z", "", "getWorkManagerRetryInterval", "()I", "getLocale", "getNetworkType", "getIp", "getLanLng", "isContactsSDKRemoteSyncEnabled", "isContactsSDKLocalSyncEnabled", "workManagerRetryCount", "consentPrivacyPolicyUrl", "downloadBatchSize", "uploadBatchSize", "profilesBatchSize", "", "deltaSyncDelayTimeInMillis", "()J", "Lcom/paytm/contactsSdk/models/HawkEyeModel;", "hawkeyeModel", "", "logHawkEyeEvent", "(Lcom/paytm/contactsSdk/models/HawkEyeModel;)V", "healthApiInterval", "onLogin", "()V", "contactsApiInterval", "contactsSyncInterval", "updateConsent", "isConsentStatusAvailableInSmsSdk", "getConsentStatusFromSmsSdk", "removeConsentStatusFromSmsSdk", "Lq7/XbU7b;", "tokenListener", "handleSessionTokenExpired", "(Lq7/XbU7b;)V", "syncSuspend", "enableAddAndDeleteApisSupport", "deltaSyncInterval", "enableRemoteSyncOptimisation", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface ContactsSDKApplicationInterface extends UpsJarvisInterface {

    /* JADX INFO: renamed from: com.paytm.contactsSdk.ContactsSDKApplicationInterface$updateConsent$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class AnonymousClass1 implements UpdateConsentListener {
        public AnonymousClass1() {
        }

        public static final void onConsentUpdated$lambda$0(boolean z10, ContactsSDKApplicationInterface contactsSDKApplicationInterface) {
            if (z10) {
                Toast.makeText(contactsSDKApplicationInterface.getApplicationContext(), "Consent updating failed, try manually granting consent.", 1).show();
            } else {
                Toast.makeText(contactsSDKApplicationInterface.getApplicationContext(), "Consent updated", 1).show();
            }
        }

        @Override // net.one97.paytm.ups.listener.UpdateConsentListener
        public final void onConsentUpdated(final boolean z10, String consent, boolean z11) {
            Intrinsics.checkNotNullParameter(consent, "consent");
            Executor executorDUI84 = MY3jR.dUI84();
            final ContactsSDKApplicationInterface contactsSDKApplicationInterface = ContactsSDKApplicationInterface.this;
            executorDUI84.execute(new Runnable() { // from class: Q4.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    ContactsSDKApplicationInterface.AnonymousClass1.onConsentUpdated$lambda$0(z10, contactsSDKApplicationInterface);
                }
            });
        }
    }

    String consentPrivacyPolicyUrl();

    long contactsApiInterval();

    long contactsSyncInterval();

    long deltaSyncDelayTimeInMillis();

    long deltaSyncInterval();

    int downloadBatchSize();

    boolean enableAddAndDeleteApisSupport();

    boolean enableRemoteSyncOptimisation();

    boolean getConsentStatusFromSmsSdk();

    String getContactsSdkBaseURL();

    String getIp();

    boolean getIsStage();

    String getLanLng();

    String getLocale();

    String getNetworkType();

    int getWorkManagerRetryInterval();

    void handleSessionTokenExpired(XbU7b tokenListener);

    long healthApiInterval();

    boolean isConsentStatusAvailableInSmsSdk();

    boolean isContactsSDKLocalSyncEnabled();

    boolean isContactsSDKRemoteSyncEnabled();

    void logHawkEyeEvent(HawkEyeModel hawkeyeModel);

    default void onLogin() {
        updateConsent();
    }

    int profilesBatchSize();

    void removeConsentStatusFromSmsSdk();

    int syncSuspend();

    default void updateConsent() {
        ContactsProvider.INSTANCE.updateConsent(true, new AnonymousClass1(), CJRCommonNetworkCall.VerticalId.COMS);
    }

    int uploadBatchSize();

    int workManagerRetryCount();
}
