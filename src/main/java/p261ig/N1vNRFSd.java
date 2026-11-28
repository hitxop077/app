package p261ig;

import D7.AAnYcst;
import D7.RFQ3AA8;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.android.volley.VolleyError;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.oauth.utils.HicDZW;
import net.one97.paytm.oauth.utils.OAuthUtils;
import org.json.JSONObject;
import p475pg.Gyx10a;
import p685wg.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface N1vNRFSd {
    static /* synthetic */ void aXYSYCVY(N1vNRFSd n1vNRFSd, Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5, ArrayList arrayList2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendGAMultipleLabelEvent");
        }
        n1vNRFSd.sendGAMultipleLabelEvent(context, str, str2, arrayList, str3, str4, str5, (i10 & 128) != 0 ? null : arrayList2);
    }

    static /* synthetic */ void eLbhX59K(N1vNRFSd n1vNRFSd, String str, Bundle bundle, Activity activity, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeDeeplink");
        }
        if ((i10 & 4) != 0) {
            activity = null;
        }
        n1vNRFSd.invokeDeeplink(str, bundle, activity);
    }

    static /* synthetic */ void eszJ2B0a(N1vNRFSd n1vNRFSd, Context context, boolean z10, String str, boolean z11, Bundle bundle, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openHomePage");
        }
        if ((i10 & 16) != 0) {
            bundle = new Bundle();
        }
        n1vNRFSd.openHomePage(context, z10, str, z11, bundle);
    }

    void checkSignUpReminder(AppCompatActivity appCompatActivity);

    void checkSimCardChanged(FragmentManager fragmentManager, Activity activity);

    void clearData(Context context);

    Fragment createNativeLandingWarmupFragment(String str);

    long getAppSessionTime();

    Context getApplicationContext();

    boolean getBooleanFromGTM(String str, boolean z10);

    int getIntFromGTM(String str, int i10);

    Context getLocalisedContext(Context context);

    String getLocalizedString(String str);

    boolean getNativeIntegrityCheckStatus();

    LNd998w getNativeLoginThreatDetectionSnapshot();

    int getPaytmSplashDrawable();

    String getSSOToken();

    String getStringFromGTM(String str);

    String getUserId();

    String getWalletScopeToken();

    void h5SignoutAndLogin(Activity activity, Bundle bundle);

    void handleSessionTimeOut(AppCompatActivity appCompatActivity, NetworkCustomError networkCustomError, String str, Bundle bundle, boolean z10, boolean z11);

    void invokeCustomFlow(Context context, Bundle bundle);

    void invokeDeeplink(String str, Bundle bundle, Activity activity);

    boolean isPreviewCompleted();

    void launchAJRAuthActivity(Context context, Bundle bundle);

    void loadUrl(String str, Bundle bundle, String str2, boolean z10, Context context);

    void logHawEyeEvent(Gyx10a gyx10a);

    void markPreviewCompleted();

    void onLogout(Activity activity, boolean z10, VolleyError volleyError);

    void openHomePage(Context context, boolean z10, String str, boolean z11, Bundle bundle);

    void openProfileActivity(Context context);

    HicDZW provideOathModuleConfig();

    void publishEventFluxEvent(EventType eventType, boolean z10);

    void publishEventFluxJson(String str);

    void pushOAuthHealthLog(String str, long j10, long j11, boolean z10, String str2, String str3);

    void pushTracesToHawkeye(AAnYcst aAnYcst, String str);

    void resetSimChangedPromptAttributes(Activity activity);

    void saveEncryptedSSOToken(String str);

    void saveIntegrityHeadersAndResetIntegrityCheck(String str);

    void saveSSOToken(String str);

    void saveWalletScopeToken(String str, String str2, long j10);

    void sendDataOnSubscribedJSBridgeEvent(String str, JSONObject jSONObject);

    void sendGAMultipleLabelEvent(Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5, ArrayList arrayList2);

    void sendOpenScreenWithDeviceInfo(String str, String str2, Context context);

    default boolean shouldBlockNativeLoginProceedForThreat() {
        return getNativeLoginThreatDetectionSnapshot().eszJ2B0a();
    }

    void signOutAndLogin(Activity activity, boolean z10, OAuthUtils.GU39Hcg gU39Hcg);

    RFQ3AA8 startFirebaseTrace(String str);

    void stopFirebaseTrace(RFQ3AA8 rfq3aa8);

    void subscribeAllJSBridgeEvent(ArrayList arrayList);

    void unsubscribeAllJSBridgeEvent(ArrayList arrayList);

    void updateConsentInUPS(HashMap map, HicDZW.MY3jR mY3jR, boolean z10);
}
