package p288jc;

import android.content.Context;
import com.paytmbank.erroranalytics.PaytmBankErrorAnalytics;
import com.paytmbank.erroranalytics.utils.PBHawkEyeUploadManager;
import kotlin.Triple;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.utils.CPitRVD;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements PBHawkEyeUploadManager {
    public static MY3jR aXYSYCVY;
    public static final C1472MY3jR eszJ2B0a = new C1472MY3jR(null);

    /* JADX INFO: renamed from: jc.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1472MY3jR {
        public /* synthetic */ C1472MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY() {
            PaytmBankErrorAnalytics companion = PaytmBankErrorAnalytics.INSTANCE.getInstance();
            String strELbhX59K = p480pl.MY3jR.eLbhX59K();
            Intrinsics.checkNotNullExpressionValue(strELbhX59K, "getBuildType(...)");
            companion.updateConfigFromPaytm(strELbhX59K, "paytm", "androidapp");
        }

        public final void eszJ2B0a() {
            if (MY3jR.aXYSYCVY == null) {
                MY3jR.aXYSYCVY = new MY3jR();
            }
            MY3jR mY3jR = MY3jR.aXYSYCVY;
            if (mY3jR != null) {
                PaytmBankErrorAnalytics.INSTANCE.setupBankErrorSDK(CJRJarvisApplication.INSTANCE.aXYSYCVY(), mY3jR);
            }
        }

        public C1472MY3jR() {
        }
    }

    @Override // com.paytmbank.erroranalytics.utils.PBHawkEyeUploadManager
    public Context getAppContext() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // com.paytmbank.erroranalytics.utils.PBHawkEyeUploadManager
    public Triple getUserAndAppData() {
        CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
        return new Triple(Boolean.valueOf(Lx1jI.ywA25jds(companion.aXYSYCVY())), Boolean.valueOf(companion.aXYSYCVY().getIsBackgroundLaunch()), Boolean.valueOf(companion.aXYSYCVY().getHasAfterHomeSettleExecuted()));
    }

    @Override // com.paytmbank.erroranalytics.utils.PBHawkEyeUploadManager
    public String getVersionCode() {
        return "722046";
    }

    @Override // com.paytmbank.erroranalytics.utils.PBHawkEyeUploadManager
    public String getVersionName() {
        return "10.86.13";
    }

    @Override // com.paytmbank.erroranalytics.utils.PBHawkEyeUploadManager
    public boolean isBuildTypeLaunchTime() {
        return p480pl.MY3jR.oZ7qYn();
    }

    @Override // com.paytmbank.erroranalytics.utils.PBHawkEyeUploadManager
    public boolean isDebugOrQaBuild() {
        return p480pl.MY3jR.uTIfLNK0();
    }

    @Override // com.paytmbank.erroranalytics.utils.PBHawkEyeUploadManager
    public boolean isFilterEnabledFromDebugSetting() {
        return CPitRVD.eszJ2B0a.eszJ2B0a(CJRJarvisApplication.INSTANCE.aXYSYCVY()).qLLw0g("hawkeye_filter_enabled_for_launch", false, false);
    }
}
