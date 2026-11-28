package net.one97.paytm.contactsdk;

import android.app.Application;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.contactsSdk.ContactsSDKApplicationInterface;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.contactsSdk.models.HawkEyeModel;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import ku.XbU7b;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.pluginupi.common.utils.ECK8f;
import net.one97.paytm.smssdk.common.MY3jR;
import net.one97.paytm.utils.PI2oT3rO;
import p497q7.LNd998w;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\tJ\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\tJ\u000f\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\tJ\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\tJ\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\tJ\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\tJ\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\tJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\tJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\tJ\u000f\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\fJ\u000f\u0010\u001e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u000fJ\u000f\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010\u000fJ\u0019\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\nH\u0016¢\u0006\u0004\b%\u0010\fJ\u000f\u0010&\u001a\u00020\rH\u0016¢\u0006\u0004\b&\u0010\u000fJ\u000f\u0010'\u001a\u00020\rH\u0016¢\u0006\u0004\b'\u0010\u000fJ\u000f\u0010(\u001a\u00020\"H\u0016¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010)\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010\fJ\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020*H\u0016¢\u0006\u0004\b-\u0010,J\u000f\u0010.\u001a\u00020*H\u0016¢\u0006\u0004\b.\u0010,J\u000f\u0010/\u001a\u00020*H\u0016¢\u0006\u0004\b/\u0010,J\u000f\u00100\u001a\u00020*H\u0016¢\u0006\u0004\b0\u0010,J\u0017\u00103\u001a\u00020\"2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0007H\u0016¢\u0006\u0004\b5\u0010\tJ\u000f\u00106\u001a\u00020\u0007H\u0016¢\u0006\u0004\b6\u0010\t¨\u00067"}, d2 = {"Lnet/one97/paytm/contactsdk/ContactSDKInterfaceImpl;", "Lcom/paytm/contactsSdk/ContactsSDKApplicationInterface;", "<init>", "()V", "Landroid/app/Application;", "getApplicationContext", "()Landroid/app/Application;", "", "getContactsSdkBaseURL", "()Ljava/lang/String;", "", "downloadBatchSize", "()I", "", "enableAddAndDeleteApisSupport", "()Z", "enableRemoteSyncOptimisation", "uploadBatchSize", "consentPrivacyPolicyUrl", "workManagerRetryCount", "getDeviceId", "getIsStage", "getAppVersion", "getLocale", "getNetworkType", "getIp", "getLanLng", "getSSOToken", "getUserId", "getWorkManagerRetryInterval", "isContactsSDKLocalSyncEnabled", "isContactsSDKRemoteSyncEnabled", "Lcom/paytm/contactsSdk/models/HawkEyeModel;", "hawkeyeModel", "", "logHawkEyeEvent", "(Lcom/paytm/contactsSdk/models/HawkEyeModel;)V", "profilesBatchSize", "isConsentStatusAvailableInSmsSdk", "getConsentStatusFromSmsSdk", "removeConsentStatusFromSmsSdk", "syncSuspend", "", "healthApiInterval", "()J", "contactsApiInterval", "deltaSyncDelayTimeInMillis", "deltaSyncInterval", "contactsSyncInterval", "Lq7/XbU7b;", "tokenListener", "handleSessionTokenExpired", "(Lq7/XbU7b;)V", "getUpsSdkUrlV1", "getUpsSdkUrlV2", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContactSDKInterfaceImpl implements ContactsSDKApplicationInterface {
    public static final ContactSDKInterfaceImpl INSTANCE = new ContactSDKInterfaceImpl();

    private ContactSDKInterfaceImpl() {
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public String consentPrivacyPolicyUrl() {
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("privacyPolicyUrl");
        Intrinsics.checkNotNullExpressionValue(strMO2eijT, "getString(...)");
        return strMO2eijT;
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public long contactsApiInterval() {
        return GTMLoader.pGHyP().r5PETn("ComsContactsAPIInterval", 720L);
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public long contactsSyncInterval() {
        return GTMLoader.pGHyP().r5PETn("ComsContactsSyncInterval", 360L);
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public long deltaSyncDelayTimeInMillis() {
        return GTMLoader.pGHyP().r5PETn("ComsContactsDeltaDelay", 10000L);
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public long deltaSyncInterval() {
        return GTMLoader.pGHyP().r5PETn("ComsContactsDeltaSyncInterval", 0L);
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public int downloadBatchSize() {
        return GTMLoader.pGHyP().pIeOLUO0("ComsDownloadBatchSize", 30);
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public boolean enableAddAndDeleteApisSupport() {
        Object objM429constructorimpl;
        boolean zNyeBEo = OAuthUtils.nyeBEo(getApplicationContext(), GTMLoader.pGHyP().kHUok5hr("enableAddAndDeleteApisSupportVersion", "99.1.0"));
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(ECK8f.eszJ2B0a.zDWsfFRp(getApplicationContext(), "ComsMigration")));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
            return zNyeBEo;
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = bool;
        }
        if (((Boolean) objM429constructorimpl).booleanValue()) {
            return true;
        }
        return zNyeBEo;
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public boolean enableRemoteSyncOptimisation() {
        return GTMLoader.pGHyP().mK94T("enableComsRemoteSyncOptimisation", false);
    }

    @Override // net.one97.paytm.ups.provider.UpsJarvisInterface
    public String getAppVersion() {
        String strANB31q = Lx1jI.aNB31q(getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(strANB31q, "getAppVersionName(...)");
        return strANB31q;
    }

    @Override // net.one97.paytm.ups.provider.UpsJarvisInterface
    public Application getApplicationContext() {
        CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = CJRJarvisApplication.INSTANCE.aXYSYCVY();
        Intrinsics.checkNotNull(cJRJarvisApplicationAXYSYCVY, "null cannot be cast to non-null type android.app.Application");
        return cJRJarvisApplicationAXYSYCVY;
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public boolean getConsentStatusFromSmsSdk() {
        return MY3jR.eszJ2B0a.eszJ2B0a(getApplicationContext()).qLLw0g(ContactsConstant.CONTACTS_CONSENT_KEY, false, false);
    }

    @Override // net.one97.paytm.ups.provider.UpsJarvisInterface
    public String getDeviceId() {
        String strDhljW = Lx1jI.dhljW(getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(strDhljW, "getDeviceID(...)");
        return strDhljW;
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public String getIp() {
        return Lx1jI.r5PETn(getApplicationContext());
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public boolean getIsStage() {
        return p480pl.MY3jR.mTWLV();
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public String getLanLng() {
        return Lx1jI.h50zL1N(getApplicationContext()) + XbU7b.ANY_NON_NULL_MARKER + Lx1jI.sxIF4R1(getApplicationContext());
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public String getLocale() {
        String strXAepMXB = Lx1jI.xAepMXB();
        Intrinsics.checkNotNullExpressionValue(strXAepMXB, "getLocale(...)");
        return strXAepMXB;
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public String getNetworkType() {
        String strNCkWf = Lx1jI.nCkWf(getApplicationContext());
        return strNCkWf == null ? "" : strNCkWf;
    }

    @Override // net.one97.paytm.ups.provider.UpsJarvisInterface
    public String getSSOToken() {
        String strD3penA = LNd998w.d3penA(getApplicationContext());
        return strD3penA != null ? strD3penA : "";
    }

    @Override // net.one97.paytm.ups.provider.UpsJarvisInterface
    public String getUpsSdkUrlV1() {
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(SFMiYa.KEY_UPS_URL, "https://ups.paytm.com/ups/v1/user-preferences");
        Intrinsics.checkNotNullExpressionValue(strKHUok5hr, "getString(...)");
        return strKHUok5hr;
    }

    @Override // net.one97.paytm.ups.provider.UpsJarvisInterface
    public String getUpsSdkUrlV2() {
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(SFMiYa.SMS_UPS_URL_V2_KEY, SFMiYa.SMS_UPS_URL_V2);
        Intrinsics.checkNotNullExpressionValue(strKHUok5hr, "getString(...)");
        return strKHUok5hr;
    }

    @Override // net.one97.paytm.ups.provider.UpsJarvisInterface
    public String getUserId() {
        String strMdZSo = Lx1jI.mdZSo(CJRJarvisApplication.INSTANCE.aXYSYCVY());
        return strMdZSo != null ? strMdZSo : "";
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public int getWorkManagerRetryInterval() {
        return GTMLoader.pGHyP().pIeOLUO0("ComsRetryInterval", 30);
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public void handleSessionTokenExpired(p497q7.XbU7b tokenListener) {
        Intrinsics.checkNotNullParameter(tokenListener, "tokenListener");
        OauthModule.rJCQt16(tokenListener, "COMS");
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public long healthApiInterval() {
        return GTMLoader.pGHyP().r5PETn("ComsHealthAPIInterval", 10080L);
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public boolean isConsentStatusAvailableInSmsSdk() {
        return MY3jR.eszJ2B0a.eszJ2B0a(getApplicationContext()).dUI84(ContactsConstant.CONTACTS_CONSENT_KEY, false);
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public boolean isContactsSDKLocalSyncEnabled() {
        return GTMLoader.pGHyP().pIeOLUO0("ComsLocalSyncEnabled", 1) == 1;
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public boolean isContactsSDKRemoteSyncEnabled() {
        return GTMLoader.pGHyP().pIeOLUO0("ComsRemoteSyncEnaled", 1) == 1;
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public void logHawkEyeEvent(HawkEyeModel hawkeyeModel) {
        if (hawkeyeModel != null) {
            PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
            n1vNRFSd.vBYu1("COMS");
            Integer responseCode = hawkeyeModel.getResponseCode();
            n1vNRFSd.iqeJCB(responseCode != null ? responseCode.intValue() : 0);
            n1vNRFSd.qTUhfZ(hawkeyeModel.getScreenName());
            n1vNRFSd.tV9jQB5(hawkeyeModel.getFlowName());
            n1vNRFSd.pIeOLUO0(hawkeyeModel.getCustomMessage());
            n1vNRFSd.pfHToxF(hawkeyeModel.getErrorMsg());
            n1vNRFSd.hykDcAq(hawkeyeModel.getUri());
            n1vNRFSd.tF6en9aP(hawkeyeModel.getResponseTime());
            hawkeyeModel.getFlowName();
            hawkeyeModel.getCustomMessage();
            hawkeyeModel.getErrorMsg();
            hawkeyeModel.getUri();
            hawkeyeModel.getScreenName();
            hawkeyeModel.getResponseCode();
            hawkeyeModel.getResponseTime();
            PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, INSTANCE.getApplicationContext());
        }
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public int profilesBatchSize() {
        return GTMLoader.pGHyP().pIeOLUO0("comsProfilesBatchSize", Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN);
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public void removeConsentStatusFromSmsSdk() {
        MY3jR.eszJ2B0a.eszJ2B0a(getApplicationContext()).oZ7qYn(ContactsConstant.CONTACTS_CONSENT_KEY, false);
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public int syncSuspend() {
        return GTMLoader.pGHyP().pIeOLUO0("ComsRemoteRefreshInterval", 30);
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public int uploadBatchSize() {
        return GTMLoader.pGHyP().pIeOLUO0("ComsUploadBatchSize", 30);
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public int workManagerRetryCount() {
        return 3;
    }

    @Override // com.paytm.contactsSdk.ContactsSDKApplicationInterface
    public String getContactsSdkBaseURL() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(ECK8f.eszJ2B0a.zDWsfFRp(getApplicationContext(), "ComsMigration")));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
        Boolean bool = Boolean.FALSE;
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = bool;
        }
        if (((Boolean) objM429constructorimpl).booleanValue()) {
            if (p480pl.MY3jR.mTWLV()) {
                String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("ComsBaseURL_V1", "http://coms-staging.paytm.com/");
                Intrinsics.checkNotNull(strKHUok5hr);
                return strKHUok5hr;
            }
            String strKHUok5hr2 = GTMLoader.pGHyP().kHUok5hr("ComsBaseURL_V1", "https://upi.paytm.com/upi/coms/ext");
            Intrinsics.checkNotNull(strKHUok5hr2);
            return strKHUok5hr2;
        }
        boolean zMTWLV = p480pl.MY3jR.mTWLV();
        String str = lLImZ.rkFtrKydQ;
        if (zMTWLV) {
            String strKHUok5hr3 = GTMLoader.pGHyP().kHUok5hr(str, "https://cms-staging-external.paytm.com");
            Intrinsics.checkNotNull(strKHUok5hr3);
            return strKHUok5hr3;
        }
        String strKHUok5hr4 = GTMLoader.pGHyP().kHUok5hr(str, "https://coms.paytm.com");
        Intrinsics.checkNotNull(strKHUok5hr4);
        return strKHUok5hr4;
    }
}
