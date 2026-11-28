package net.one97.paytm.dynamic.module.cashback;

import C6.AAnYcst;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.gson.Gson;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import net.one97.paytm.AJRWebViewActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.ChatLaunchOption;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.vipcashback.CashbackDeeplinkItem;
import net.one97.paytm.common.entity.vipcashback.VIPCashBackOffer;
import net.one97.paytm.deeplink.ChatDeepLinkHandler;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.deeplink.NUIvmoc;
import net.one97.paytm.eventflux.model.chat.ChatEventModel;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.utils.AliKj1I;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.CWlPQz9u;
import net.one97.paytm.utils.FsJiNjAN;
import net.one97.paytm.utils.H8UuVVi;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.Qq2TyU2J;
import net.one97.paytm.utils.UvR31Td;
import net.one97.paytm.utils.YcaGN;
import net.one97.paytm.vipcashback.helper.HicDZW;
import net.one97.paytm.vipcashback.helper.N1vNRFSd;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import p497q7.LNd998w;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p563se.W7Cnq5;
import p745yi.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class CashbackJarvisHelper implements HicDZW {
    private static CashbackJarvisHelper mInstance;

    private CashbackJarvisHelper() {
    }

    public static void init() {
        if (mInstance == null) {
            mInstance = new CashbackJarvisHelper();
        }
        N1vNRFSd.ivfTYNl(mInstance, "paytm");
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public boolean checkDeepLinking(Context context, String str) {
        MY3jR.aXYSYCVY(context, str);
        return true;
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public void generateBrandedLink(Context context, String str, HashMap<String, String> map, Function2<? super String, ? super Integer, ?> function2, int i10) {
        AliKj1I.eszJ2B0a.jAM6dcNA(context, str, map, function2, i10);
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public HashMap<String, String> getAppCommonHeaders() {
        return null;
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public Context getApplicationContext() {
        return CJRJarvisApplication.getAppContext();
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public String getApplicationId() {
        return "net.one97.paytm";
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public ContextWrapper getBaseContext(Context context) {
        return W7Cnq5.osx7Pl0E(context);
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public boolean getBooleanFromGTM(String str, boolean z10) {
        return GTMLoader.pGHyP().mK94T(str, z10);
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public String getBrandDomainName() {
        return "https://p.paytm.me";
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public String getBuildType() {
        return p480pl.MY3jR.eLbhX59K();
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public CashbackDeeplinkItem getCashbackDeeplinkItem(IJRDataModel iJRDataModel) {
        if (iJRDataModel == null) {
            return null;
        }
        Gson gson = new Gson();
        return (CashbackDeeplinkItem) gson.fromJson(gson.toJson(iJRDataModel, CJRHomePageItem.class), CashbackDeeplinkItem.class);
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public DeepLinkData getDeepLinkDataFromUrl(Context context, String str, Bundle bundle) {
        return NUIvmoc.eszJ2B0a(context, str, bundle);
    }

    public DrawerLayout getDrawerLayout(Activity activity) {
        if (activity instanceof AJRMainActivity) {
            return ((AJRMainActivity) activity).njNibPNp();
        }
        return null;
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public AAnYcst getHomePref(Context context) {
        return CPitRVD.eszJ2B0a(context);
    }

    public int getIntFromGTM(String str) {
        return GTMLoader.pGHyP().k1RnCK1W(str);
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public String getLandingActivityClassName(Activity activity) {
        return YcaGN.eszJ2B0a.aXYSYCVY(activity);
    }

    public Uri getProfilePic(Context context) {
        if (TextUtils.isEmpty(Lx1jI.k3b39g5(context))) {
            return null;
        }
        return Uri.parse(Lx1jI.k3b39g5(context));
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public Bitmap getQrCode(String str, Context context, int i10, int i11, boolean z10) throws Exception {
        return p035b1.MY3jR.eszJ2B0a(str, context, i10, i11, z10);
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public String getSSOToken() {
        return LNd998w.d3penA(getApplicationContext());
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public String getStringFromGTM(String str) {
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT(str);
        return TextUtils.isEmpty(strMO2eijT) ? GTMLoader.pGHyP().kHUok5hr(str, null) : strMO2eijT;
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public String getUserId(Context context) {
        return LNd998w.gOqrBax(context);
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public void getUserNameFromHomeUtil(IVerticalCallbackListener<Pair<Integer, String>> iVerticalCallbackListener) {
        Qq2TyU2J.eszJ2B0a.dUI84(CJRJarvisApplication.getAppContext(), iVerticalCallbackListener);
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public String get_EXTRA_INTENT_IS_FROM_MESSAGE_TO_HOME_key() {
        return SFMiYa.EXTRA_INTENT_IS_FROM_MESSAGE_TO_HOME;
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public void handleError(Activity activity, Exception exc, String str, Bundle bundle, boolean z10) {
        UvR31Td.uTIfLNK0(activity, exc, str, null, false);
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public void invokeChatForReferral(Context context, String str, String str2, String str3) {
        ChatLaunchOption.LaunchChatWithMessage launchChatWithMessage = new ChatLaunchOption.LaunchChatWithMessage(str2, false);
        ChatDeepLinkHandler.eszJ2B0a.qLLw0g(context, new CustomerChatPayeeUser(str, str3, null, null, null), launchChatWithMessage, new MPCChatSourceTracker("referral", CJRCommonNetworkCall.VerticalId.CASHBACK, new HashMap(), new HashMap()));
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public boolean isComsConsentAvailable() {
        return false;
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public boolean isDarkModeEnabled() {
        return LNd998w.akPTh9t().booleanValue();
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public boolean isReceiveMoneyEvent(ChatEventModel chatEventModel) {
        return FsJiNjAN.eszJ2B0a(chatEventModel);
    }

    public void loadPage(Context context, String str, IJRDataModel iJRDataModel) {
        H8UuVVi.rJCQt16(context, ((CJRHomePageItem) iJRDataModel).getURLType(), iJRDataModel, null, 0, null, false, null, null);
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public void logNonFatalExceptionFromCashback(String str) {
        Ac.HicDZW.zDWsfFRp(new IllegalAccessError(str));
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public void openLandingActivity(Activity activity) {
        Intent intentELbhX59K = YcaGN.eszJ2B0a.eLbhX59K(activity);
        intentELbhX59K.setFlags(67108864);
        activity.startActivity(intentELbhX59K);
        activity.finish();
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public void openWebViewActivity(Context context, String str, String str2) {
        Intent intent = new Intent(context, (Class<?>) AJRWebViewActivity.class);
        intent.putExtra("url", str);
        intent.putExtra("title", str2);
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public void sendCashbackHawkEyeEvent(ArrayList<String> arrayList, String str, String str2, Context context, String str3, String str4) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        String json = new Gson().toJson(arrayList);
        n1vNRFSd.vBYu1(str3);
        n1vNRFSd.pIeOLUO0(json);
        n1vNRFSd.cNOKsX(str);
        n1vNRFSd.u4hrVG5i(str2);
        if ("referral".equalsIgnoreCase(str)) {
            n1vNRFSd.qTUhfZ(str);
        }
        n1vNRFSd.xAepMXB(str4);
        PI2oT3rO.qLLw0g(n1vNRFSd, str4, context);
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public void sendNewCustomGTMEventsWithMultipleLabel(Context context, String str, String str2, ArrayList<String> arrayList, String str3, String str4, String str5) {
        net.one97.paytm.gtm.LNd998w.iH2Sq1o7(context, str, str2, arrayList, str3, str4, str5);
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public void sendOpenScreenWithDeviceInfo(String str, String str2, Context context) {
        net.one97.paytm.gtm.LNd998w.wsnPLH(str, str2, context);
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public void sendReferralAppFlyerEvent(Context context, String str, HashMap<String, Object> map) {
        CWlPQz9u.eszJ2B0a.uTIfLNK0(context, str, map);
    }

    public void showNetworkDialog(CJRCommonNetworkCall cJRCommonNetworkCall, Context context) {
        UvR31Td.bsO5Vo(cJRCommonNetworkCall, context);
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public void showSessionTimeOutAlert(Activity activity, String str, Bundle bundle, Exception exc, boolean z10, boolean z11) {
        UvR31Td.wtGiK9b(activity, str, bundle, null, z10, z11);
    }

    @Override // net.one97.paytm.vipcashback.helper.HicDZW
    public int getIntFromGTM(String str, int i10) {
        return GTMLoader.pGHyP().pIeOLUO0(str, i10);
    }

    public boolean isMerchantEligibleForCashback() {
        String strN40GqHTQ = Lx1jI.n40GqHTQ(getApplicationContext());
        String strVY04b = Lx1jI.vY04b(getApplicationContext());
        if (!TextUtils.isEmpty(strN40GqHTQ) && !TextUtils.isEmpty(strVY04b) && lLImZ.fdtXZdPY.equals(strN40GqHTQ) && "merchant".equalsIgnoreCase(strVY04b)) {
            return true;
        }
        return false;
    }

    public void openPostTxnView(Context context, VIPCashBackOffer vIPCashBackOffer) {
    }
}
