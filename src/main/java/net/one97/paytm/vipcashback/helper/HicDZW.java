package net.one97.paytm.vipcashback.helper;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.functions.Function2;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.vipcashback.CashbackDeeplinkItem;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.eventflux.model.chat.ChatEventModel;
import net.one97.storefront.listeners.IVerticalCallbackListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public interface HicDZW {
    boolean checkDeepLinking(Context context, String str);

    void generateBrandedLink(Context context, String str, HashMap map, Function2 function2, int i10);

    HashMap getAppCommonHeaders();

    Context getApplicationContext();

    String getApplicationId();

    ContextWrapper getBaseContext(Context context);

    boolean getBooleanFromGTM(String str, boolean z10);

    String getBrandDomainName();

    String getBuildType();

    CashbackDeeplinkItem getCashbackDeeplinkItem(IJRDataModel iJRDataModel);

    DeepLinkData getDeepLinkDataFromUrl(Context context, String str, Bundle bundle);

    C6.AAnYcst getHomePref(Context context);

    int getIntFromGTM(String str, int i10);

    String getLandingActivityClassName(Activity activity);

    Bitmap getQrCode(String str, Context context, int i10, int i11, boolean z10);

    String getSSOToken();

    String getStringFromGTM(String str);

    String getUserId(Context context);

    void getUserNameFromHomeUtil(IVerticalCallbackListener iVerticalCallbackListener);

    String get_EXTRA_INTENT_IS_FROM_MESSAGE_TO_HOME_key();

    void handleError(Activity activity, Exception exc, String str, Bundle bundle, boolean z10);

    void invokeChatForReferral(Context context, String str, String str2, String str3);

    boolean isComsConsentAvailable();

    boolean isDarkModeEnabled();

    boolean isReceiveMoneyEvent(ChatEventModel chatEventModel);

    void logNonFatalExceptionFromCashback(String str);

    void openLandingActivity(Activity activity);

    void openWebViewActivity(Context context, String str, String str2);

    void sendCashbackHawkEyeEvent(ArrayList arrayList, String str, String str2, Context context, String str3, String str4);

    void sendNewCustomGTMEventsWithMultipleLabel(Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5);

    void sendOpenScreenWithDeviceInfo(String str, String str2, Context context);

    void sendReferralAppFlyerEvent(Context context, String str, HashMap map);

    void showSessionTimeOutAlert(Activity activity, String str, Bundle bundle, Exception exc, boolean z10, boolean z11);
}
