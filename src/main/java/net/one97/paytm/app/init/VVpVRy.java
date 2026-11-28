package net.one97.paytm.app.init;

import android.content.Context;
import com.paytm.notification.models.PaytmNotificationConfig;
import com.paytm.notification.models.callback.ChannelProviderCallback;
import com.paytm.notification.models.callback.ErrorReportCallback;
import com.paytm.notification.models.callback.TokenUpdateCallback;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.HTDmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class VVpVRy {
    public final String aXYSYCVY;
    public net.one97.paytm.notification.W7Cnq5 eLbhX59K;
    public final CJRJarvisApplication eszJ2B0a;
    public final MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements ErrorReportCallback {
        public AAnYcst() {
        }

        @Override // com.paytm.notification.models.callback.ErrorReportCallback
        public void onError(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            if (VVpVRy.this.eszJ2B0a.getCurrentLaunchStateIsBackground()) {
                return;
            }
            Ac.HicDZW.zDWsfFRp(throwable);
        }

        @Override // com.paytm.notification.models.callback.ErrorReportCallback
        public void onErrorLog(String logMsg) {
            Intrinsics.checkNotNullParameter(logMsg, "logMsg");
            if (VVpVRy.this.eszJ2B0a.getCurrentLaunchStateIsBackground()) {
                return;
            }
            Ac.HicDZW.eLbhX59K(logMsg);
        }

        @Override // com.paytm.notification.models.callback.ErrorReportCallback
        public void onSetUserIdentifier(String userId) {
            Intrinsics.checkNotNullParameter(userId, "userId");
            Ac.HicDZW.osx7Pl0E(userId);
        }
    }

    public VVpVRy(CJRJarvisApplication app2) {
        Intrinsics.checkNotNullParameter(app2, "app");
        this.eszJ2B0a = app2;
        this.aXYSYCVY = "CJRJarvisApplication";
        this.zDWsfFRp = new MY3jR();
    }

    public final net.one97.paytm.notification.W7Cnq5 aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final void eLbhX59K() {
        try {
            if (GTMLoader.pGHyP().lfkSI()) {
                String strMO2eijT = GTMLoader.pGHyP().mO2eijT("pushConfig");
                PaytmNotificationConfig.Builder msgIcon = new PaytmNotificationConfig.Builder().setAppVersion("10.86.13").setClientName("androidapp").setSecret("632b6388699b11e8adc0fa7ae01bbebc").setConfigEndPoints("https://push-config.paytm.com").setSDKMode("loginSdk").setMsgIcon(Integer.valueOf(R.drawable.ic_paytm_white));
                Intrinsics.checkNotNull(strMO2eijT);
                PaytmNotificationConfig paytmNotificationConfigBuild = msgIcon.setRemoteConfig(strMO2eijT).setBankPushSecret(this.eszJ2B0a.getAnalyticsInitializer().aXYSYCVY()).setAppId("paytmnotifications-4f440").setAppKey("1:877176097642:android:39faf9b2fdb5d986").setSenderId("877176097642").setApiKey("AIzaSyB1e6IH5qXcm-78Hev_VS-wqs6h63Q-U2Y").setFlashPrimaryColorFromResource(android.R.color.white).setFlashSecondaryColorFromResource(R.color.color_504efa).showFlashFromPush(false).setStickyTimerPush(String.valueOf(GTMLoader.pGHyP().znIff())).build();
                this.eLbhX59K = new net.one97.paytm.notification.W7Cnq5();
                com.paytm.notification.GU39Hcg.MY3jR mY3jR = com.paytm.notification.GU39Hcg.aXYSYCVY;
                Context applicationContext = this.eszJ2B0a.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                mY3jR.jAM6dcNA(applicationContext, paytmNotificationConfigBuild, this.eLbhX59K, false, new AAnYcst(), new HTDmd(this.eszJ2B0a), true, new RFQ3AA8());
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void zDWsfFRp() {
        try {
            if (p497q7.Lx1jI.kwniG()) {
                com.paytm.notification.GU39Hcg.MY3jR mY3jR = com.paytm.notification.GU39Hcg.aXYSYCVY;
                String strMdZSo = p497q7.Lx1jI.mdZSo(CJRJarvisApplication.INSTANCE.aXYSYCVY());
                Intrinsics.checkNotNullExpressionValue(strMdZSo, "getUserId(...)");
                mY3jR.yiLiUsMh(strMdZSo);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements ChannelProviderCallback {
        @Override // com.paytm.notification.models.callback.ChannelProviderCallback
        public void onChannelCreated(String str) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements TokenUpdateCallback {
        @Override // com.paytm.notification.models.callback.TokenUpdateCallback
        public void onTokenUpdate(String str) {
        }
    }
}
