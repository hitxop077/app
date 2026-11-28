package com.paytmbank.erroranalytics;

import android.content.Context;
import androidx.work.YcaGN;
import com.paytmbank.erroranalytics.PaytmBankErrorAnalytics;
import com.paytmbank.erroranalytics.data.datasource.dao.sqlite.PBHawkEyeAppDataBase;
import com.paytmbank.erroranalytics.models.PBHawkEyeConfigErrorSdk;
import com.paytmbank.erroranalytics.utils.PBHawkEyeUploadManager;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p254i8.D4KLUvX;
import p254i8.IMpOqqn;
import p254i8.O5Z56VT6;
import p254i8.U080F;
import p254i8.VI3TfJlk;
import p254i8.VVpVRy;
import p254i8.XR9Xco;
import p254i8.ZKBAd;
import p497q7.LNd998w;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u0003J\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u0003¨\u0006 "}, d2 = {"Lcom/paytmbank/erroranalytics/PaytmBankErrorAnalytics;", "", "<init>", "()V", "", "initComponents", "destroyComponents", "Li8/D4KLUvX;", "eventHandler", "()Li8/D4KLUvX;", "Li8/VVpVRy;", "localEventHandler", "()Li8/VVpVRy;", "Lcom/paytmbank/erroranalytics/models/PBHawkEyeConfigErrorSdk;", "configErrorSdk", "updateConfig", "(Lcom/paytmbank/erroranalytics/models/PBHawkEyeConfigErrorSdk;)V", "", "buildFlavour", "appFlavour", "clientName", "updateConfigFromPaytm", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/paytmbank/erroranalytics/utils/PBHawkEyeUploadManager;", "getHawkEyeUploadManager", "()Lcom/paytmbank/erroranalytics/utils/PBHawkEyeUploadManager;", "disable", "", "isDisable", "()Z", SFMiYa.OAUTH_LOGOUT, "Companion", "PaytmBankErrorAnalytics_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmBankErrorAnalytics {
    private static Context context;
    private static PBHawkEyeUploadManager hawkEyeUploadManager;
    private static boolean stopEventProcess;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String LOGGING_TAG = "PB_ERROR_SDK_TAG";
    private static final Lazy<PaytmBankErrorAnalytics> paytmBankErrorAnalytics$delegate = LazyKt.lazy(new Function0() { // from class: i8.NUIvmoc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PaytmBankErrorAnalytics.paytmBankErrorAnalytics_delegate$lambda$2();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0007J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u001e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0015R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/paytmbank/erroranalytics/PaytmBankErrorAnalytics$Companion;", "", "<init>", "()V", "LOGGING_TAG", "", "paytmBankErrorAnalytics", "Lcom/paytmbank/erroranalytics/PaytmBankErrorAnalytics;", "getPaytmBankErrorAnalytics", "()Lcom/paytmbank/erroranalytics/PaytmBankErrorAnalytics;", "paytmBankErrorAnalytics$delegate", "Lkotlin/Lazy;", "stopEventProcess", "", "getStopEventProcess", "()Z", "setStopEventProcess", "(Z)V", "context", "Landroid/content/Context;", "hawkEyeUploadManager", "Lcom/paytmbank/erroranalytics/utils/PBHawkEyeUploadManager;", "getInstance", "setupBankErrorSDK", "", "init", "configErrorSdk", "Lcom/paytmbank/erroranalytics/models/PBHawkEyeConfigErrorSdk;", "hawkeyeUploadManager", "PaytmBankErrorAnalytics_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final PaytmBankErrorAnalytics getPaytmBankErrorAnalytics() {
            return (PaytmBankErrorAnalytics) PaytmBankErrorAnalytics.paytmBankErrorAnalytics$delegate.getValue();
        }

        public final PaytmBankErrorAnalytics getInstance() {
            return getPaytmBankErrorAnalytics();
        }

        public final boolean getStopEventProcess() {
            return PaytmBankErrorAnalytics.stopEventProcess;
        }

        public final void init(Context context, PBHawkEyeConfigErrorSdk configErrorSdk, PBHawkEyeUploadManager hawkeyeUploadManager) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(configErrorSdk, "configErrorSdk");
            Intrinsics.checkNotNullParameter(hawkeyeUploadManager, "hawkeyeUploadManager");
            synchronized (this) {
                Companion companion = PaytmBankErrorAnalytics.INSTANCE;
                companion.setupBankErrorSDK(context, hawkeyeUploadManager);
                companion.getPaytmBankErrorAnalytics().updateConfig(configErrorSdk);
                Unit unit = Unit.INSTANCE;
            }
        }

        public final void setStopEventProcess(boolean z10) {
            PaytmBankErrorAnalytics.stopEventProcess = z10;
        }

        public final void setupBankErrorSDK(Context context, PBHawkEyeUploadManager hawkEyeUploadManager) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(hawkEyeUploadManager, "hawkEyeUploadManager");
            try {
                PaytmBankErrorAnalytics.context = context;
                PaytmBankErrorAnalytics.hawkEyeUploadManager = hawkEyeUploadManager;
            } catch (O5Z56VT6 e10) {
                getPaytmBankErrorAnalytics().destroyComponents();
                throw e10;
            }
        }

        private Companion() {
        }
    }

    private PaytmBankErrorAnalytics() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void destroyComponents() {
        try {
            ZKBAd zKBAd = ZKBAd.aXYSYCVY;
            if (zKBAd == null) {
                throw new O5Z56VT6("You need to call initScheduler() at least once to create the singleton");
            }
            YcaGN.uYRSwDm(zKBAd.eszJ2B0a).ivfTYNl();
        } catch (O5Z56VT6 e10) {
            if (e10.getMessage() != null) {
                e10.getMessage();
            }
            e10.getMessage();
        } catch (Exception e11) {
            if (e11.getMessage() != null) {
                e11.getMessage();
            }
        }
    }

    private final void initComponents() {
        Context context2 = context;
        synchronized (XR9Xco.class) {
            try {
                if (XR9Xco.eLbhX59K == null) {
                    XR9Xco xR9Xco = new XR9Xco(context2);
                    XR9Xco.eLbhX59K = xR9Xco;
                    xR9Xco.eszJ2B0a = context2;
                    xR9Xco.aXYSYCVY = PBHawkEyeAppDataBase.rJCQt16(context2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        p254i8.MY3jR.eLbhX59K();
        VI3TfJlk.eszJ2B0a();
        IMpOqqn.aXYSYCVY(context);
        ZKBAd.eszJ2B0a(context);
        PBNetworkModule.setErrorListner(new com.paytmbank.erroranalytics.network.MY3jR());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PaytmBankErrorAnalytics paytmBankErrorAnalytics_delegate$lambda$2() {
        PaytmBankErrorAnalytics paytmBankErrorAnalytics;
        synchronized (INSTANCE) {
            paytmBankErrorAnalytics = new PaytmBankErrorAnalytics();
            paytmBankErrorAnalytics.initComponents();
        }
        return paytmBankErrorAnalytics;
    }

    public final void disable() {
        stopEventProcess = true;
        INSTANCE.getPaytmBankErrorAnalytics().destroyComponents();
    }

    public final D4KLUvX eventHandler() {
        p254i8.MY3jR mY3jR = p254i8.MY3jR.aXYSYCVY;
        if (mY3jR == null) {
            throw new O5Z56VT6("You need to call init() at least once to create the singleton");
        }
        Intrinsics.checkNotNullExpressionValue(mY3jR, "getInstance(...)");
        return mY3jR;
    }

    public final PBHawkEyeUploadManager getHawkEyeUploadManager() {
        return hawkEyeUploadManager;
    }

    public final boolean isDisable() {
        return stopEventProcess;
    }

    public final VVpVRy localEventHandler() {
        VI3TfJlk vI3TfJlk = VI3TfJlk.aXYSYCVY;
        if (vI3TfJlk == null) {
            throw new O5Z56VT6("You need to call init() at least once to create the singleton");
        }
        Intrinsics.checkNotNullExpressionValue(vI3TfJlk, "getInstance(...)");
        return vI3TfJlk;
    }

    public final void logout() {
        ((VI3TfJlk) localEventHandler()).getClass();
        VI3TfJlk.eszJ2B0a.execute(new U080F());
    }

    public final synchronized void updateConfig(PBHawkEyeConfigErrorSdk configErrorSdk) {
        ((VI3TfJlk) localEventHandler()).getClass();
        VI3TfJlk.eszJ2B0a.execute(new p254i8.SFMiYa(configErrorSdk));
    }

    public final synchronized void updateConfigFromPaytm(String buildFlavour, String appFlavour, String clientName) {
        try {
            Intrinsics.checkNotNullParameter(buildFlavour, "buildFlavour");
            Intrinsics.checkNotNullParameter(appFlavour, "appFlavour");
            Intrinsics.checkNotNullParameter(clientName, "clientName");
            PBHawkEyeConfigErrorSdk.Builder builderLoadFromAppManager = new PBHawkEyeConfigErrorSdk.Builder().loadFromAppManager();
            PBHawkEyeUploadManager pBHawkEyeUploadManager = hawkEyeUploadManager;
            PBHawkEyeConfigErrorSdk.Builder customerId = builderLoadFromAppManager.setCustomerId(LNd998w.gOqrBax(pBHawkEyeUploadManager != null ? pBHawkEyeUploadManager.getAppContext() : null));
            PBHawkEyeUploadManager pBHawkEyeUploadManager2 = hawkEyeUploadManager;
            updateConfig(customerId.setDeviceId(LNd998w.yxejkub(pBHawkEyeUploadManager2 != null ? pBHawkEyeUploadManager2.getAppContext() : null)).setBuildFlavour(buildFlavour).setAppFlavour(appFlavour).setClientName(clientName).setLocationEnable(true).setChannel("paytm").build());
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
