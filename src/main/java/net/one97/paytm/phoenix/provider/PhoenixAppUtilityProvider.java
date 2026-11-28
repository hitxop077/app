package net.one97.paytm.phoenix.provider;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.location.Location;
import android.net.Uri;
import android.telephony.TelephonyManager;
import android.view.View;
import androidx.activity.ComponentActivity;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH¦@¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00192\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010%\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H&¢\u0006\u0004\b%\u0010&J+\u0010*\u001a\u0016\u0012\u0004\u0012\u00020(\u0018\u00010'j\n\u0012\u0004\u0012\u00020(\u0018\u0001`)2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b*\u0010+J!\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b2\u00101J\u001f\u00104\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u0007H&¢\u0006\u0004\b4\u00105J!\u00108\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u00107\u001a\u0004\u0018\u000106H&¢\u0006\u0004\b8\u00109J\u001f\u0010<\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010;\u001a\u00020:H&¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0011H&¢\u0006\u0004\b>\u0010\u0013J\u000f\u0010@\u001a\u00020?H&¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0011H&¢\u0006\u0004\bB\u0010\u0013J\u000f\u0010C\u001a\u00020\u0016H&¢\u0006\u0004\bC\u0010DJ\u000f\u0010F\u001a\u00020EH&¢\u0006\u0004\bF\u0010GJ\u000f\u0010I\u001a\u00020HH&¢\u0006\u0004\bI\u0010JJ\u001f\u0010N\u001a\u00020\u00112\u0006\u0010L\u001a\u00020K2\u0006\u0010M\u001a\u00020\u0007H&¢\u0006\u0004\bN\u0010OJE\u0010V\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020P2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00070Q2\u001e\u0010U\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110T\u0012\u0004\u0012\u00020\u00160SH&¢\u0006\u0004\bV\u0010WJ\u000f\u0010Y\u001a\u00020XH&¢\u0006\u0004\bY\u0010Z¨\u0006["}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixAppUtilityProvider;", "", "Landroid/content/Context;", "context", "", "getVersionCode", "(Landroid/content/Context;)I", "", "getVersionName", "(Landroid/content/Context;)Ljava/lang/String;", "Lorg/json/JSONObject;", "getDefaultParams", "(Landroid/content/Context;)Lorg/json/JSONObject;", "Lorg/json/JSONArray;", CJRConstants.KEY_KEYS, "getDefaultParamsByKeys", "(Landroid/content/Context;Lorg/json/JSONArray;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isStagingApp", "()Z", "Landroid/app/Activity;", "activity", "", "showSessionTimeOutPopup", "(Landroid/app/Activity;)V", "", "getLanguageSelected", "(Landroid/content/Context;)[Ljava/lang/String;", "LOi/MY3jR;", "containerProvider", "LNi/MY3jR;", "activityRequestResultHandler", "Lnet/one97/paytm/phoenix/manager/N1vNRFSd;", "handler", "", "Landroid/net/Uri;", "uriData", "getCropper", "(LOi/MY3jR;LNi/MY3jR;Lnet/one97/paytm/phoenix/manager/N1vNRFSd;Ljava/util/List;)V", "Ljava/util/ArrayList;", "Landroid/content/pm/ShortcutInfo;", "Lkotlin/collections/ArrayList;", "provideAlreadyExistingAppShortcuts", "(Landroid/content/Context;)Ljava/util/ArrayList;", "deeplink", "Landroid/content/Intent;", "getIntentForMiniAppDeeplink", "(Ljava/lang/String;Landroid/content/Context;)Landroid/content/Intent;", "isUserSignedIn", "(Landroid/content/Context;)Z", "isScreenRecordingAllowed", "screenshotMode", "handleScreenshotMode", "(Landroid/app/Activity;Ljava/lang/String;)V", "Landroid/telephony/TelephonyManager;", "inTelephonyManger", "getUniqueDeviceId", "(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/lang/String;", "Landroid/location/Location;", "location", "updateLocationInPref", "(Landroid/content/Context;Landroid/location/Location;)V", "isUltraEnabled", "Landroid/app/Application;", "getApplicationContext", "()Landroid/app/Application;", "fragmentDeferredFlowEnabled", "setWebViewDebuggableConfig", "()V", "", "getTrueTimeEpochMillis", "()J", "Ljava/util/Date;", "getTrueTimeDate", "()Ljava/util/Date;", "Landroid/view/View;", SFConstants.VIEW, "feedbackType", "performHapticFeedback", "(Landroid/view/View;Ljava/lang/String;)Z", "Landroidx/activity/ComponentActivity;", "", "monitors", "Lkotlin/Function1;", "", "callback", "getDeviceIntegrityStatus", "(Landroidx/activity/ComponentActivity;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)V", "Lnet/one97/paytm/phoenix/provider/ThreatDetectionStatus;", "getThreatDetectionStatus", "()Lnet/one97/paytm/phoenix/provider/ThreatDetectionStatus;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixAppUtilityProvider {
    boolean fragmentDeferredFlowEnabled();

    Application getApplicationContext();

    void getCropper(Oi.MY3jR containerProvider, Ni.MY3jR activityRequestResultHandler, net.one97.paytm.phoenix.manager.N1vNRFSd handler, List<Uri> uriData);

    JSONObject getDefaultParams(Context context);

    Object getDefaultParamsByKeys(Context context, JSONArray jSONArray, Continuation<? super JSONObject> continuation);

    void getDeviceIntegrityStatus(ComponentActivity context, Set<String> monitors, Function1<? super Map<String, Boolean>, Unit> callback);

    Intent getIntentForMiniAppDeeplink(String deeplink, Context context);

    String[] getLanguageSelected(Context context);

    ThreatDetectionStatus getThreatDetectionStatus();

    Date getTrueTimeDate();

    long getTrueTimeEpochMillis();

    String getUniqueDeviceId(Context context, TelephonyManager inTelephonyManger);

    int getVersionCode(Context context);

    String getVersionName(Context context);

    void handleScreenshotMode(Activity activity, String screenshotMode);

    boolean isScreenRecordingAllowed(Context context);

    boolean isStagingApp();

    boolean isUltraEnabled();

    boolean isUserSignedIn(Context context);

    boolean performHapticFeedback(View view, String feedbackType);

    ArrayList<ShortcutInfo> provideAlreadyExistingAppShortcuts(Context context);

    void setWebViewDebuggableConfig();

    void showSessionTimeOutPopup(Activity activity);

    void updateLocationInPref(Context context, Location location);
}
