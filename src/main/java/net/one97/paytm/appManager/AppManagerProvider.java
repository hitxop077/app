package net.one97.paytm.appManager;

import Rb.SFMiYa;
import Vb.AAnYcst;
import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.appManager.utility.AppManagerHelper;
import net.one97.paytm.appManager.utility.AppManagerListener;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.PI2oT3rO;
import p480pl.MY3jR;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class AppManagerProvider implements AppManagerListener {
    private static final String TAG = "AppManagerProvider";
    private static int countAppManager = -1;
    private static int countFirebase = -1;
    public static final /* synthetic */ int eszJ2B0a = 0;
    private static AppManagerProvider mInstance;
    private String build_type_log = "build_type_log";

    public static void init() {
        if (mInstance == null) {
            mInstance = new AppManagerProvider();
            countAppManager = 0;
            countFirebase = 0;
        }
        AppManagerHelper.init(mInstance);
    }

    @Override // net.one97.paytm.appManager.utility.AppManagerListener
    public String getAuthValue() {
        return "Basic bWFya2V0LWFwcDo5YTA3MTc2Mi1hNDk5LTRiZDktOTE0YS00MzYxZTdjM2Y0YmM=";
    }

    @Override // net.one97.paytm.appManager.utility.AppManagerListener
    public String getBuildType() {
        return MY3jR.eLbhX59K();
    }

    @Override // net.one97.paytm.appManager.utility.AppManagerListener
    public String getFetchDataURL() {
        if (MY3jR.mTWLV()) {
            return new GTMLoader().kHUok5hr("appmngrUrlV3", "https://digitalapiproxy-staging.paytm.com/appmanager/paytm/v3/getkeys?");
        }
        return Lx1jI.m8rcW6() ? new GTMLoader().kHUok5hr("appmngrUrlV3http3", "https://appmanager.paytm.com/paytm/v3/getkeys?") : new GTMLoader().kHUok5hr("appmngrUrlV3", "https://appmanager.paytm.com/paytm/v3/getkeys?");
    }

    @Override // net.one97.paytm.appManager.utility.AppManagerListener
    public int getFirebaseRemoteConfigMaxFetchAllowedCount() {
        return CPitRVD.eszJ2B0a(CJRJarvisApplication.getAppContext()).rJCQt16("firebaseMaxFetchCountPerSession", 4, false);
    }

    @Override // net.one97.paytm.appManager.utility.AppManagerListener
    public long getFirebaseRemoteConfigMinimumFetchInterval() {
        return CPitRVD.eszJ2B0a(CJRJarvisApplication.getAppContext()).rtsRj("firebaseMinimumFetchIntervalInSeconds", 3600L, false);
    }

    @Override // net.one97.paytm.appManager.utility.AppManagerListener
    public String getLocalBinaryRawFileName() {
        return MY3jR.mTWLV() ? "staging/app_manager.bin" : "release/app_manager.bin";
    }

    @Override // net.one97.paytm.appManager.utility.AppManagerListener
    public String getLocalJSONRawFileName(Context context) {
        return null;
    }

    @Override // net.one97.paytm.appManager.utility.AppManagerListener
    public long getLocalRawFileVersion() {
        return MY3jR.mTWLV() ? 3281L : 6550L;
    }

    @Override // net.one97.paytm.appManager.utility.AppManagerListener
    public boolean isDebug() {
        return MY3jR.q1ORKN();
    }

    @Override // net.one97.paytm.appManager.utility.AppManagerListener
    public boolean isStaging() {
        return MY3jR.mTWLV();
    }

    @Override // net.one97.paytm.appManager.utility.AppManagerListener
    public void logFirebaseRealtimeRemoteConfigFetchCallEvent(String str, boolean z10, int i10) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.JARVIS.name());
        n1vNRFSd.tV9jQB5("fb-realtime");
        n1vNRFSd.pIeOLUO0(z10 ? "success" : "failure");
        n1vNRFSd.cNOKsX(str);
        n1vNRFSd.r5PETn(i10);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.getAppContext());
    }

    @Override // net.one97.paytm.appManager.utility.AppManagerListener
    public void logFirebaseRemoteConfigActivateEvent(boolean z10, String str) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.JARVIS.name());
        n1vNRFSd.tV9jQB5("firebase-config-activate");
        n1vNRFSd.pIeOLUO0(z10 ? "success" : "failure");
        n1vNRFSd.pfHToxF(str);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.getAppContext());
    }

    @Override // net.one97.paytm.appManager.utility.AppManagerListener
    public void logFirebaseRemoteConfigFetchCallEvent(boolean z10, String str, long j10, boolean z11) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.JARVIS.name());
        n1vNRFSd.tV9jQB5("fb-realtime");
        n1vNRFSd.pIeOLUO0(z10 ? "success" : "failure");
        n1vNRFSd.cNOKsX(z11 ? "forceRefresh" : "launch");
        n1vNRFSd.pfHToxF(str);
        n1vNRFSd.tF6en9aP(j10);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.getAppContext());
    }

    @Override // net.one97.paytm.appManager.utility.AppManagerListener
    public void sendKeyIODataToLogger(AAnYcst.EnumC0211AAnYcst enumC0211AAnYcst, String str, String str2, long j10, String str3) {
        enumC0211AAnYcst.name();
        if (enumC0211AAnYcst == AAnYcst.EnumC0211AAnYcst.APP_MANAGER) {
            int i10 = countAppManager;
            if (i10 > 0 && (i10 == 1 || i10 % 100 == 0)) {
                SFMiYa.eszJ2B0a.ivfTYNl(enumC0211AAnYcst.name(), str, str2, j10, str3);
            }
            countAppManager++;
            return;
        }
        int i11 = countFirebase;
        if (i11 > 0 && (i11 == 1 || i11 % 100 == 0)) {
            SFMiYa.eszJ2B0a.dUI84(enumC0211AAnYcst.name(), str, str2, j10, str3);
        }
        countFirebase++;
    }

    @Override // net.one97.paytm.appManager.utility.AppManagerListener
    public void sendPageIndexChangeHawkEye(Long l10, long j10, Long l11, int i10) {
        SFMiYa.eszJ2B0a.rjljd6i(l10, j10, l11, i10);
    }

    @Override // net.one97.paytm.appManager.utility.AppManagerListener
    public void sendThresholdDataToHawkEye(long j10, long j11, long j12, String str) {
        SFMiYa.eszJ2B0a.qLLw0g(j10, j11, j12, str);
    }
}
