package com.paytmbank.oauth;

import android.app.Activity;
import android.content.Context;
import com.android.volley.VolleyError;
import com.paytmbank.oauth.models.HawkEyeModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import g2e9ul.N1vNRFSd;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.eventflux.EventType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001d\u001a\u00020\u00152\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00150\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010#\u001a\u00020\u00152\n\u0010!\u001a\u00060\u001fj\u0002` 2\u0006\u0010\"\u001a\u00020\tH&¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\tH&¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u0010H&¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u0005H&¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u00102\u0006\u0010.\u001a\u00020-H&¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0015H&¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u00152\u0006\u00104\u001a\u000203H&¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0005H&¢\u0006\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/paytmbank/oauth/OauthDataProvider;", "", "Lcom/paytmbank/oauth/OauthModuleConfigs;", "provideOathModuleConfig", "()Lcom/paytmbank/oauth/OauthModuleConfigs;", "", "key", "getStringFromGTM", "(Ljava/lang/String;)Ljava/lang/String;", "", "defaultValue", "getBooleanFromGTM", "(Ljava/lang/String;Z)Ljava/lang/Boolean;", "", "getIntFromGTM", "(Ljava/lang/String;I)I", "Landroid/app/Activity;", "context", "isSessionTimeOut", "Lcom/android/volley/VolleyError;", AddMoneyConstants.THIRD_PARTY_ERROR, "", "onLogout", "(Landroid/app/Activity;ZLcom/android/volley/VolleyError;)V", "Landroid/content/Context;", "getApplicationContext", "()Landroid/content/Context;", "Lkotlin/Function1;", "withContext", "withApplicationContext", "(Lkotlin/jvm/functions/Function1;)V", "Lnet/one97/paytm/eventflux/EventType;", "Lcom/paytmbank/oauth/core/OauthEventType;", "eventType", "eventValue", "publishEventFluxEvent", "(Lnet/one97/paytm/eventflux/EventType;Z)V", "isRootedDevice", "()Z", "activity", "openBankHomePage", "(Landroid/app/Activity;)V", "deeplink", "openPageByDeeplink", "(Landroid/app/Activity;Ljava/lang/String;)V", "Lg2e9ul/N1vNRFSd;", "onLocationUpdate", "getLocationData", "(Landroid/app/Activity;Lg2e9ul/N1vNRFSd;)V", "stopLocationData", "()V", "Lcom/paytmbank/oauth/models/HawkEyeModel;", "hawkEyeModel", "logHawkEyeEvent", "(Lcom/paytmbank/oauth/models/HawkEyeModel;)V", "getSessionToken", "()Ljava/lang/String;", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface OauthDataProvider {
    Context getApplicationContext();

    Boolean getBooleanFromGTM(String key, boolean defaultValue);

    int getIntFromGTM(String key, int defaultValue);

    void getLocationData(Activity activity, N1vNRFSd onLocationUpdate);

    String getSessionToken();

    String getStringFromGTM(String key);

    boolean isRootedDevice();

    void logHawkEyeEvent(HawkEyeModel hawkEyeModel);

    void onLogout(Activity context, boolean isSessionTimeOut, VolleyError error);

    void openBankHomePage(Activity activity);

    void openPageByDeeplink(Activity activity, String deeplink);

    OauthModuleConfigs provideOathModuleConfig();

    void publishEventFluxEvent(EventType eventType, boolean eventValue);

    void stopLocationData();

    void withApplicationContext(Function1<? super Context, Unit> withContext);
}
