package net.one97.paytm.dynamic.module.insurance;

import Zd.MY3jR;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.NetworkCustomError;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.AJREmbedWebView;
import net.one97.paytm.AJROrderSummaryActivity;
import net.one97.paytm.AJRRechargePaymentActivity;
import net.one97.paytm.DuA2vx;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.CJRItem;
import net.one97.paytm.common.entity.CJRPGTokenList;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.controller.RiskInformationController;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.deeplink.ZKBAd;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.instruments.upipush.pojo.VpaFetch;
import net.one97.paytm.utils.H8UuVVi;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.Q5YIo;
import net.one97.paytm.utils.UvR31Td;
import net.one97.paytm.utils.YcaGN;
import p017ae.AAnYcst;
import p346l8.IjfY.LwAUqfUpxBRxY;
import p497q7.LNd998w;
import p497q7.SFMiYa;
import p563se.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class InsuranceImplProvider implements MY3jR {
    private static InsuranceImplProvider mInstance;

    public static void init() {
        if (mInstance == null) {
            InsuranceImplProvider insuranceImplProvider = new InsuranceImplProvider();
            mInstance = insuranceImplProvider;
            AAnYcst.eLbhX59K(insuranceImplProvider);
        }
    }

    public boolean checkDeepLinking(Context context, String str) {
        if (!str.contains("paytmmp://weexoffer")) {
            return Gyx10a.eszJ2B0a.rjljd6i(context, str, null);
        }
        Bundle bundle = new Bundle();
        bundle.putString("title", Uri.parse(str).getQueryParameter("title"));
        return Gyx10a.eszJ2B0a.rjljd6i(context, str, bundle);
    }

    public boolean checkErrorCode(Context context, Exception exc) {
        return UvR31Td.ivfTYNl(context, exc);
    }

    public void clearRiskExtendedInfo() {
        RiskInformationController.aXYSYCVY().eszJ2B0a();
    }

    public boolean containsError(CJRRechargeCart cJRRechargeCart, Context context) {
        return UvR31Td.osx7Pl0E(cJRRechargeCart, context);
    }

    public Class getAJRAuthActivity() {
        return AJRAuthActivity.class;
    }

    public Class getAJROrderSummaryActivityClass() {
        return AJROrderSummaryActivity.class;
    }

    public Class getAJRRechargePaymentActivity() {
        return AJRRechargePaymentActivity.class;
    }

    public String getAadhaarNumber(Context context) {
        return ZKBAd.eszJ2B0a.eLbhX59K(context);
    }

    public String getAddressUrl() {
        return GTMLoader.pGHyP().ivfTYNl();
    }

    public Context getApplicationContext() {
        return CJRJarvisApplication.getAppContext();
    }

    public ContextWrapper getBaseContext(Context context) {
        return W7Cnq5.osx7Pl0E(context);
    }

    public boolean getBooleanFromGTM(String str, boolean z10) {
        return GTMLoader.pGHyP().mK94T(str, z10);
    }

    public String getCartCheckoutUrl() {
        return GTMLoader.pGHyP().zgyCN88q();
    }

    public String getCartVerifyUrl() {
        return GTMLoader.pGHyP().ax4dV();
    }

    public CJRHomePageItem getDeeplinkDataItem(Context context, String str) {
        return Q5YIo.eszJ2B0a(context, str);
    }

    public String getDeeplinkDataKey() {
        return "EXTRA_DEEP_LINK_DATA";
    }

    @Override // Zd.MY3jR
    public String getEmbedWebViewClassName() {
        return AJREmbedWebView.class.getName();
    }

    public Map<String, String> getHeader(Context context) {
        return O0DWnU.zDWsfFRp(context);
    }

    public int getIntFromGTM(String str) {
        return GTMLoader.pGHyP().k1RnCK1W(str);
    }

    public Intent getIntent(String str, Context context, CJRHomePageItem cJRHomePageItem) {
        return null;
    }

    public Intent getKycAddressIntent(Context context, int i10) {
        return ZKBAd.eszJ2B0a.zDWsfFRp(context, i10);
    }

    public Class getLandingActivityClass() {
        return AJRMainActivity.class;
    }

    public String getLandingActivityClassName() {
        return AJRMainActivity.class.getName();
    }

    public String getOrderDetailUrl() {
        p013aa.MY3jR mY3jR = p013aa.MY3jR.eszJ2B0a;
        return (mY3jR.aXYSYCVY() == null || !mY3jR.aXYSYCVY().equalsIgnoreCase("group")) ? GTMLoader.pGHyP().asrpyB() : GTMLoader.pGHyP().tV9jQB5();
    }

    public String getPgToken(CJRPGTokenList cJRPGTokenList) {
        return O0DWnU.osx7Pl0E(cJRPGTokenList);
    }

    public String getRiskExtendedInfoJson() {
        return RiskInformationController.aXYSYCVY().eLbhX59K();
    }

    public String getSSOToken(Context context) {
        return LNd998w.d3penA(context);
    }

    @Override // Zd.MY3jR
    public String getStringFromGTM(String str) {
        return GTMLoader.pGHyP().mO2eijT(str);
    }

    @Override // Zd.MY3jR
    public String getStringFromGTMContainer4(String str) {
        return GTMLoader.pGHyP().kHUok5hr(str, "");
    }

    public String getUserId(Context context) {
        return LNd998w.gOqrBax(context);
    }

    public Dialog getWalletStyleProgressDialog(Activity activity) {
        return ZKBAd.eszJ2B0a.ivfTYNl(activity);
    }

    public void getWalletToken(String str, Activity activity, PaytmCommonApiListener paytmCommonApiListener) {
        O0DWnU.zPJpxWz(activity, paytmCommonApiListener, CJRCommonNetworkCall.VerticalId.INSURANCE);
    }

    public boolean handleDeepLink(Context context, String str, Bundle bundle) {
        return Gyx10a.eszJ2B0a.rjljd6i(context, str, bundle);
    }

    public void handleError(Activity activity, NetworkCustomError networkCustomError, String str, Bundle bundle, Boolean bool) {
        UvR31Td.uTIfLNK0(activity, networkCustomError, null, null, true);
    }

    public void invokeCstModule(Context context, CJROrderSummary cJROrderSummary, DuA2vx duA2vx, Integer num) {
        ZKBAd.eszJ2B0a.rjljd6i(context, cJROrderSummary, duA2vx, num);
    }

    public void launchH5Page(Context context) {
        UjGBKKw.qLLw0g().n84TFkA9(SFMiYa.URL_TYPE_INSURANCE, "bdb415ca7bdaad7236801351d7e0a41c50793d73", !TextUtils.isEmpty(p017ae.MY3jR.eszJ2B0a().ivfTYNl()) ? p017ae.MY3jR.eszJ2B0a().ivfTYNl() : "", null, null, false, context);
    }

    public void loadDeeplink(Context context, String str, IJRDataModel iJRDataModel, String str2, int i10, ArrayList<? extends CJRItem> arrayList, boolean z10, String str3) {
        H8UuVVi.rJCQt16(context, str, iJRDataModel, null, 0, null, false, null, null);
    }

    public void openLandingActivity(Activity activity) {
        activity.startActivity(YcaGN.eszJ2B0a.eLbhX59K(activity));
        activity.finish();
    }

    @Override // Zd.MY3jR
    public void openPaymentPage(final Activity activity, final CJRRechargePayment cJRRechargePayment) {
        if ("1".equals(cJRRechargePayment.isNativeEnabled())) {
            O0DWnU.aXYSYCVY(activity.getApplicationContext(), cJRRechargePayment, new FetchPayOptionsListener() { // from class: net.one97.paytm.dynamic.module.insurance.InsuranceImplProvider.1
                @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
                public void onPaymentOptionsError() {
                    InsuranceImplProvider.this.hitPg(activity, cJRRechargePayment);
                }

                @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
                public void onRequestEnd(CJPayMethodResponse cJPayMethodResponse, VpaFetch vpaFetch) {
                    PaytmSDK.setResponse(cJPayMethodResponse, vpaFetch);
                    InsuranceImplProvider.this.hitPg(activity, cJRRechargePayment);
                }

                @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
                public void onRequestStart() {
                }

                @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
                public void onPaymentOptionsReceived(CJPayMethodResponse cJPayMethodResponse) {
                }

                @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
                public void onVpaReceived(VpaFetch vpaFetch) {
                }
            });
        } else {
            hitPg(activity, cJRRechargePayment);
        }
    }

    public boolean reportError(Context context, NetworkCustomError networkCustomError, String str) {
        return UvR31Td.rtsRj(context, networkCustomError, SFMiYa.UTILITIES_REPORT_ERROR_MAIL_ID);
    }

    public void sendCustomEventWithMap(String str, Map<String, Object> map, Context context) {
        net.one97.paytm.gtm.LNd998w.jwHWK(str, map, context);
    }

    public void sendNewCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        net.one97.paytm.gtm.LNd998w.tLvuDX9(context, str, str2, str3, str4, str5, str6, str7);
    }

    public void sendOpenScreenEvent(Context context, String str) {
        net.one97.paytm.gtm.LNd998w.hdY4U1I(context, str);
    }

    public void sendOpenScreenWithDeviceInfo(String str, String str2, Context context) {
        net.one97.paytm.gtm.LNd998w.wsnPLH(str, str2, context);
    }

    public void setRiskExtendedInfo(Context context, String str, String str2, boolean z10, String str3) {
        RiskInformationController.aXYSYCVY().oZ7qYn(context, str, str2, z10, str3, LNd998w.mK94T(context), LNd998w.gA0EO(context));
    }

    public void showSessionTimeoutAlert(Activity activity, String str, Bundle bundle, NetworkCustomError networkCustomError) {
        UvR31Td.eTQUrp(activity, str, bundle, networkCustomError);
    }

    public void signOut(Activity activity, boolean z10, VolleyError volleyError) {
        p227hc.LNd998w.mTWLV(activity, z10, volleyError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hitPg(Activity activity, CJRRechargePayment cJRRechargePayment) {
        Intent intent = new Intent(activity, (Class<?>) AJRRechargePaymentActivity.class);
        intent.putExtra("Recharge_Payment_info", cJRRechargePayment);
        intent.putExtra("From", "Insurance");
        intent.putExtra(SFMiYa.FROM_INSURANCE_SCREEN, true);
        p013aa.MY3jR mY3jR = p013aa.MY3jR.eszJ2B0a;
        intent.putExtra(LwAUqfUpxBRxY.dLkKbiIhkZr, mY3jR.eszJ2B0a());
        intent.putExtra(SFMiYa.KEY_PRODUCT_NAME, mY3jR.aXYSYCVY());
        ZKBAd.eszJ2B0a.oZ7qYn(intent, cJRRechargePayment);
        activity.startActivityForResult(intent, SFMiYa.REQUEST_CODE_INSURANCE_PG);
    }

    @Override // Zd.MY3jR
    public String getStringFromGTM(String str, String str2) {
        return GTMLoader.pGHyP().kHUok5hr(str, str2);
    }

    public void handleH5Events(AppCompatActivity appCompatActivity, Bundle bundle, String str) {
    }

    public void loadMallPage(Context context, String str, HashMap<String, Serializable> map) {
    }

    public void openNeedHelpBottomSheet(Context context, CJROrderSummary cJROrderSummary, FragmentManager fragmentManager) {
    }

    @Override // Zd.MY3jR
    public void openOrderSummary(Activity activity, String str, String str2) {
    }
}
