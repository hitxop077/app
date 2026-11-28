package p105dc;

import android.app.Activity;
import android.content.Context;
import com.android.volley.VolleyError;
import com.paytmbank.commontools.appmanager.BankAppManager;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.oauth.OauthDataProvider;
import com.paytmbank.oauth.OauthModule;
import com.paytmbank.oauth.OauthModuleConfigs;
import com.paytmbank.oauth.models.HawkEyeModel;
import g2e9ul.N1vNRFSd;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.OAuthEventFluxSubscriberImpl;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.utils.PI2oT3rO;
import p289jd.GU39Hcg;
import p497q7.LNd998w;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements OauthDataProvider {
    public static MY3jR aXYSYCVY;
    public static final C1315MY3jR eszJ2B0a = new C1315MY3jR(null);
    public static final String eLbhX59K = "Rs1y+RFGCKP";

    /* JADX INFO: renamed from: dc.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1315MY3jR {
        public /* synthetic */ C1315MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a() {
            if (MY3jR.aXYSYCVY == null) {
                MY3jR.aXYSYCVY = new MY3jR();
            }
            MY3jR mY3jR = MY3jR.aXYSYCVY;
            if (mY3jR != null) {
                OauthModule.INSTANCE.init(mY3jR);
            }
            new OAuthEventFluxSubscriberImpl().subscribe();
        }

        public C1315MY3jR() {
        }
    }

    @Override // com.paytmbank.oauth.OauthDataProvider
    public Context getApplicationContext() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // com.paytmbank.oauth.OauthDataProvider
    public Boolean getBooleanFromGTM(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Boolean.valueOf(BankAppManager.INSTANCE.aXYSYCVY().getBoolean(key, false));
    }

    @Override // com.paytmbank.oauth.OauthDataProvider
    public int getIntFromGTM(String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.INSTANCE.aXYSYCVY().getInteger(key, i10);
    }

    @Override // com.paytmbank.oauth.OauthDataProvider
    public void getLocationData(Activity activity, N1vNRFSd onLocationUpdate) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onLocationUpdate, "onLocationUpdate");
    }

    @Override // com.paytmbank.oauth.OauthDataProvider
    public String getSessionToken() {
        String strD3penA = LNd998w.d3penA(CJRJarvisApplication.INSTANCE.aXYSYCVY());
        Intrinsics.checkNotNull(strD3penA);
        return strD3penA;
    }

    @Override // com.paytmbank.oauth.OauthDataProvider
    public String getStringFromGTM(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.INSTANCE.aXYSYCVY().getString(key, "");
    }

    @Override // com.paytmbank.oauth.OauthDataProvider
    public boolean isRootedDevice() {
        return LNd998w.cn2fu(CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    @Override // com.paytmbank.oauth.OauthDataProvider
    public void logHawkEyeEvent(HawkEyeModel hawkEyeModel) {
        Intrinsics.checkNotNullParameter(hawkEyeModel, "hawkEyeModel");
        PBHawkeyeErrorHandler.PBHawkEyePayload pBHawkEyePayload = new PBHawkeyeErrorHandler.PBHawkEyePayload();
        pBHawkEyePayload.setVerticalName(PBCommonNetworkCall.VerticalId.PB_OAUTH.toString());
        pBHawkEyePayload.setScreenName(hawkEyeModel.getScreenName());
        pBHawkEyePayload.setFlownName(hawkEyeModel.getFlowName());
        pBHawkEyePayload.setCustomMessage(hawkEyeModel.getCustomMessage());
        pBHawkEyePayload.setCustomMessage1(hawkEyeModel.getCustomMessage1());
        pBHawkEyePayload.setErrorMsg(hawkEyeModel.getErrorMsg());
        pBHawkEyePayload.setUri(hawkEyeModel.getUri());
        hawkEyeModel.getFlowName();
        hawkEyeModel.getCustomMessage();
        hawkEyeModel.getErrorMsg();
        hawkEyeModel.getUri();
        hawkEyeModel.getScreenName();
        PBHawkeyeErrorHandler pBHawkeyeErrorHandler = PBHawkeyeErrorHandler.INSTANCE;
        String stringValue = PI2oT3rO.RFQ3AA8.LocalError.stringValue;
        Intrinsics.checkNotNullExpressionValue(stringValue, "stringValue");
        pBHawkeyeErrorHandler.sendEventToPaytmBankErrorAnalytics(pBHawkEyePayload, stringValue, getApplicationContext(), true);
    }

    @Override // com.paytmbank.oauth.OauthDataProvider
    public void onLogout(Activity context, boolean z10, VolleyError volleyError) {
        Intrinsics.checkNotNullParameter(context, "context");
        p227hc.LNd998w.rJCQt16(context, z10, volleyError, false);
    }

    @Override // com.paytmbank.oauth.OauthDataProvider
    public void openBankHomePage(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.paytmbank.oauth.OauthDataProvider
    public void openPageByDeeplink(Activity activity, String deeplink) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
    }

    @Override // com.paytmbank.oauth.OauthDataProvider
    public OauthModuleConfigs provideOathModuleConfig() {
        OauthModuleConfigs oauthModuleConfigsBuild = new OauthModuleConfigs.OauthModuleConfigsBuilder().setAuthorizationValue(Lx1jI.m7KrVcu()).setSkipValidateMobile(p480pl.MY3jR.mTWLV()).setIsStaging(p480pl.MY3jR.mTWLV()).setSmsAppHash(eLbhX59K).disableDeviceBinding(!p480pl.MY3jR.uYRSwDm()).disableManualOtpEntering().build();
        Intrinsics.checkNotNullExpressionValue(oauthModuleConfigsBuild, "build(...)");
        return oauthModuleConfigsBuild;
    }

    @Override // com.paytmbank.oauth.OauthDataProvider
    public void publishEventFluxEvent(EventType eventType, boolean z10) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        eventType.name();
        p135ec.N1vNRFSd.njNibPNp.eszJ2B0a(eventType, new GU39Hcg(z10));
    }

    @Override // com.paytmbank.oauth.OauthDataProvider
    public void withApplicationContext(Function1 withContext) {
        Intrinsics.checkNotNullParameter(withContext, "withContext");
    }

    @Override // com.paytmbank.oauth.OauthDataProvider
    public void stopLocationData() {
    }
}
