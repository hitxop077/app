package net.one97.paytm.upi;

import Pe.CWlPQz9u;
import Pe.IJQvNt;
import Pj.HawkeyeEventMetaData;
import Vn.Eu8HaRy;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.VolleyError;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.sprint.sdk.debug.DataTraceBuffer;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import com.paytmbank.paymentsBank.utils.DeeplinkManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Predicate;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.DuA2vx;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.chat.moneytransfer.MTPaymentTransactionMode;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.replacement.CJRReplacementReason;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.chat.ChatEventModel;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.moneytransfer.collect.view.activity.PaymentReqActivity;
import net.one97.paytm.moneytransfer.eas.model.ContactDetail;
import net.one97.paytm.moneytransfer.eas.view.activity.MTEnterAmountActivity;
import net.one97.paytm.moneytransfer.eas_revamp.ui.BcXKTU;
import net.one97.paytm.moneytransfer.postpayment.view.MTPostTxnV2;
import net.one97.paytm.nativesdk.NativeSDKHelper;
import net.one97.paytm.nativesdk.common.listeners.UpiLiteTransactionListener;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.pluginupi.common.model.lite.UpiPluginUPILiteDataModel;
import net.one97.paytm.scanner.activity.PaySendActivityV2;
import net.one97.paytm.smssdk.onboarding.SmsOnboardingManager;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.UvR31Td;
import net.one97.paytm.utils.YcaGN;
import net.one97.paytm.wallet.newdesign.acceptmoney.InfoActivity;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.network.SFCallbackListener;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFInterface;
import net.one97.storefront.view.activity.SFBrowseCategoryActivity;
import net.one97.storefront.view.viewmodel.HomeResponse;
import net.one97.storefront.widgets.blueprints.IStaticWidget;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.blueprints.SFWidget;
import p497q7.BgOcqi;
import p634uo.PaymentCombinationRequest;
import p688wj.UPIHawkEyeDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PGzD6265 implements GMtmhHQ, yj.Qq2TyU2J.MY3jR, Qn.AAnYcst {
    public p563se.U080F aXYSYCVY;
    public String eLbhX59K = "key_is_referrel_flow";
    public ProgressDialog eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public class LNd998w implements UpiLiteTransactionListener {
        public final /* synthetic */ Xj.N1vNRFSd eszJ2B0a;

        public LNd998w(Xj.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a = n1vNRFSd;
        }

        @Override // net.one97.paytm.nativesdk.common.listeners.UpiLiteTransactionListener
        public void responseData(String str) {
            this.eszJ2B0a.responseData(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public class N1vNRFSd implements androidx.fragment.app.RNKsLmd {
        public final /* synthetic */ Xj.LNd998w aXYSYCVY;
        public final /* synthetic */ FragmentManager eszJ2B0a;

        public N1vNRFSd(FragmentManager fragmentManager, Xj.LNd998w lNd998w) {
            this.eszJ2B0a = fragmentManager;
            this.aXYSYCVY = lNd998w;
        }

        @Override // androidx.fragment.app.RNKsLmd
        public void eszJ2B0a(String str, Bundle bundle) {
            this.eszJ2B0a.mK94T("paytm_protect_result");
            String string = bundle.getString("paytm_protect_button_action");
            String string2 = bundle.getString("paytm_protect_button_deeplink");
            this.aXYSYCVY.eszJ2B0a(true, "DISMISS".equals(string) || "PROCEED".equals(string) || "deeplink".equalsIgnoreCase(string), bundle.getString("paytm_protect_consent_message"), string2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public class RFQ3AA8 implements UpiLiteTransactionListener {
        public final /* synthetic */ Xj.N1vNRFSd eszJ2B0a;

        public RFQ3AA8(Xj.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a = n1vNRFSd;
        }

        @Override // net.one97.paytm.nativesdk.common.listeners.UpiLiteTransactionListener
        public void responseData(String str) {
            this.eszJ2B0a.responseData(str);
        }
    }

    public PGzD6265() {
        ContextThemeWrapper contextThemeWrapperOsx7Pl0E = p563se.W7Cnq5.osx7Pl0E(CJRJarvisApplication.getAppContext());
        if ((contextThemeWrapperOsx7Pl0E instanceof p563se.HicDZW) && (contextThemeWrapperOsx7Pl0E.getResources() instanceof p563se.U080F)) {
            this.aXYSYCVY = (p563se.U080F) contextThemeWrapperOsx7Pl0E.getResources();
        }
    }

    public static String cn2fu(String str, net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g) {
        if (!TextUtils.isEmpty(str)) {
            net.one97.paytm.pluginupi.common.model.transaction.UjGBKKw mandateDetails = qChIE25g.getMandateDetails();
            String umn = mandateDetails != null ? mandateDetails.getUmn() : null;
            if (!TextUtils.isEmpty(umn)) {
                return Uri.parse(str).buildUpon().appendQueryParameter("umn", umn).build().toString();
            }
        }
        return str;
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void aNB31q(Context context, Bundle bundle) {
        Intent intentELbhX59K = YcaGN.eszJ2B0a.eLbhX59K(context);
        intentELbhX59K.setFlags(268468224);
        intentELbhX59K.setFlags(33554432);
        if (bundle != null && bundle.containsKey(this.eLbhX59K)) {
            String str = this.eLbhX59K;
            intentELbhX59K.putExtra(str, bundle.getBoolean(str, false));
        }
        if (context != null) {
            context.startActivity(intentELbhX59K);
        }
    }

    public final void ajI4U(View view, FragmentActivity fragmentActivity, LinkedHashMap linkedHashMap, IGAHandlerListener iGAHandlerListener) {
        IWidgetProvider iWidgetProvider = (IWidgetProvider) linkedHashMap.get(104);
        if (iWidgetProvider != null) {
            SFWidget widget = iWidgetProvider.getWidget(fragmentActivity, iGAHandlerListener);
            if (widget instanceof IStaticWidget) {
                ((FrameLayout) view).addView(((IStaticWidget) widget).getView());
            }
        }
    }

    @Override // yj.Qq2TyU2J.MY3jR
    public void akPTh9t(Context context, Map map) {
        net.one97.paytm.gtm.LNd998w.owktvLvb(context, map);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public boolean bsO5Vo(String str, boolean z10) {
        return GTMLoader.pGHyP().mK94T(str, z10);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void bzHsCEa(Context context, String str, dp.MY3jR.RFQ3AA8 rfq3aa8, dp.MY3jR.LNd998w lNd998w) {
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) new Gson().fromJson(str, net.one97.paytm.pluginupi.common.model.transaction.QChIE25g.class);
        if (rfq3aa8 != dp.MY3jR.RFQ3AA8.PAY) {
            if (rfq3aa8 == dp.MY3jR.RFQ3AA8.DISMISS) {
                p117dp.MY3jR.oZ7qYn().eLbhX59K(context, qChIE25g, "PaytmHome", lNd998w);
                return;
            } else {
                if (rfq3aa8 == dp.MY3jR.RFQ3AA8.BLOCK) {
                    p117dp.MY3jR.oZ7qYn().rjljd6i(context, qChIE25g, "PaytmHome");
                    return;
                }
                return;
            }
        }
        try {
            if (qChIE25g.getType().equalsIgnoreCase(SFConstants.COLLECT)) {
                net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a.aXYSYCVY(context, net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a.aXYSYCVY(qChIE25g), net.one97.paytm.upi.transaction.common.models.GU39Hcg.AAnYcst.INSTANCE, null);
            } else if (!qChIE25g.getType().equalsIgnoreCase("MANDATE") || qChIE25g.getMandateFeatureType() == null || !qChIE25g.getMandateFeatureType().equalsIgnoreCase("UPI_CIRCLE")) {
                String str2 = ((qChIE25g.getIsIpoTxn() == null || !qChIE25g.getIsIpoTxn().equalsIgnoreCase("y")) ? "paytmmp://upi_mandate_landing?" : "paytmmp://upi_ipo_landing?") + "source=request_popup&umn=" + qChIE25g.getMandateDetails().getUmn() + "&rrn=null";
                if (context != null) {
                    myMyVU(context, "", str2);
                }
            } else if (context != null) {
                p745yi.MY3jR.aXYSYCVY(context, cn2fu(qLLw0g("upi_circle_mandate_popup_deeplink", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXRoIjoiLyMvbXQvdXBpLWNpcmNsZSJ9"), qChIE25g));
            }
            p259id.AAnYcst.njNibPNp.eszJ2B0a(EventType.HOME_EVENT, new p289jd.N1vNRFSd(jd.XbU7b.HicDZW.aXYSYCVY, qChIE25g.getTxnId(), "{txn_id=" + qChIE25g.getTxnId() + "}"));
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public int c1pvtY(String str, int i10) {
        return GTMLoader.pGHyP().pIeOLUO0(str, i10);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void ceTXybVl(Context context, ScanPaymentModelClass scanPaymentModelClass, MPCChatSourceTracker mPCChatSourceTracker) {
        net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a.aXYSYCVY(context, scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, mPCChatSourceTracker);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void checkDeepLinking(Context context, String str) {
        p745yi.MY3jR.aXYSYCVY(context, str);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public Fragment d3penA(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g, Pj.N1vNRFSd n1vNRFSd, String str) {
        return IJQvNt.nixfT0(qChIE25g, n1vNRFSd, str);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void dUI84(Activity activity, int i10) {
        p745yi.MY3jR.eszJ2B0a(activity, DeeplinkManager.PPB_CLICKED_FORGOT_PASSCODE);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void dhljW(int i10, Context context, boolean z10) {
        if (z10) {
            Intent intent = new Intent(context, (Class<?>) AJRAuthActivity.class);
            intent.putExtra("launchSignUp", false);
            intent.putExtra(p497q7.SFMiYa.SET_RESULT_REQUIRED, true);
            intent.putExtra("VERTICAL_NAME", "Wallet");
            ((Activity) context).startActivityForResult(intent, i10);
            return;
        }
        Intent intent2 = new Intent(context, (Class<?>) AJRAuthActivity.class);
        intent2.addFlags(67108864);
        intent2.addFlags(268435456);
        intent2.addFlags(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
        ((Activity) context).startActivityForResult(intent2, i10);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void dropBreadCrumb(String str, String str2) {
        UvR31Td.rjljd6i(str, str2);
    }

    public final void e13FQ6(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((net.one97.storefront.modal.sfcommon.View) it2.next()).mItems.removeIf(new Predicate() { // from class: net.one97.paytm.upi.RkdvoZ
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((Item) obj).getUrl().equals("paytmmp://upi?featuretype=biometric_setting");
                }
            });
        }
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public Zj.MY3jR.AAnYcst eImdmIyv() {
        if (p480pl.MY3jR.zPJpxWz()) {
            return Zj.MY3jR.AAnYcst.RELEASE;
        }
        if (p480pl.MY3jR.q1ORKN()) {
            return Zj.MY3jR.AAnYcst.DEBUG;
        }
        if (p480pl.MY3jR.oZ7qYn()) {
            return Zj.MY3jR.AAnYcst.LAUNCH_TIME;
        }
        if (p480pl.MY3jR.rjljd6i()) {
            return Zj.MY3jR.AAnYcst.PERFORMANCE;
        }
        return p480pl.MY3jR.qLLw0g() ? Zj.MY3jR.AAnYcst.STRICT : Zj.MY3jR.AAnYcst.RELEASE;
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public String eLbhX59K(String str, String str2) {
        return GTMLoader.pGHyP().kHUok5hr(str, str2);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public Boolean eTQUrp(String str, String str2, String str3) {
        Boolean bool = (Boolean) q1ORKN(Arrays.asList(str), str2, str3).get(str);
        return bool != null ? bool : Boolean.FALSE;
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void egsKh(Activity activity, String str) {
        p745yi.MY3jR.eszJ2B0a(activity, str);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public boolean eszJ2B0a() {
        return OAuthPreferenceHelper.eszJ2B0a.ceTXybVl();
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void f4bPf(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        if (str5 != null) {
            n1vNRFSd.vBYu1(str5);
        } else {
            n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.TPAP_UPI.name());
        }
        n1vNRFSd.qTUhfZ(str2);
        n1vNRFSd.tV9jQB5(str3);
        n1vNRFSd.pIeOLUO0(str4);
        n1vNRFSd.u4hrVG5i(str6);
        PI2oT3rO.qLLw0g(n1vNRFSd, str, context);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void fIz14cTt(final View view, final RecyclerView recyclerView, String str, final FragmentActivity fragmentActivity, String str2) {
        HashMap<String, String> map = new HashMap<>();
        map.put("", "");
        boolean z10 = false;
        if (str2 != null && !str2.isEmpty()) {
            SanitizedResponseModel sanitizedResponse = SFInterface.INSTANCE.getSanitizedResponse((HomeResponse) new Gson().fromJson(str2, HomeResponse.class), false);
            if (sanitizedResponse != null) {
                List<net.one97.storefront.modal.sfcommon.View> rvWidgets = sanitizedResponse.getRvWidgets();
                if (recyclerView != null) {
                    iQPti(recyclerView, fragmentActivity, rvWidgets, sanitizedResponse.getGaListener());
                }
            }
            z10 = true;
        }
        final boolean z11 = z10;
        SFInterface.INSTANCE.getStoreFrontReponse(str, map, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, new SFCallbackListener() { // from class: net.one97.paytm.upi.LksRT6
            @Override // net.one97.storefront.network.SFCallbackListener
            public final void onSuccess(SanitizedResponseModel sanitizedResponseModel) {
                this.eszJ2B0a.pGHyP(recyclerView, view, fragmentActivity, z11, sanitizedResponseModel);
            }
        }, "/upi_benefits_page_onboarding_new", 1004, null);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void fk0tr(Context context, Bundle bundle) {
        context.startActivity(new Intent(context, (Class<?>) InfoActivity.class));
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void gA0EO() {
        net.one97.paytm.moneytransfer.eas.helper.GU39Hcg.eszJ2B0a.jAM6dcNA();
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public Ao.W7Cnq5 gOqrBax(Context context, Intent intent, Uri uri, boolean z10) {
        net.one97.paytm.deeplink.AXWzg4r.MY3jR mY3jRRjljd6i = net.one97.paytm.deeplink.AXWzg4r.rjljd6i(intent, uri, z10);
        String strAXYSYCVY = mY3jRRjljd6i.aXYSYCVY() != null ? mY3jRRjljd6i.aXYSYCVY() : "";
        String stringExtra = intent != null ? intent.getStringExtra("android.intent.extra.REFERRER_NAME") : null;
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = net.one97.paytm.deeplink.AXWzg4r.qLLw0g(context, strAXYSYCVY);
        }
        return new Ao.W7Cnq5(strAXYSYCVY, stringExtra != null ? stringExtra : "");
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public Context getApplicationContext() {
        return CJRJarvisApplication.getAppContext();
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public ContextWrapper getBaseContext(Context context) {
        return p563se.W7Cnq5.osx7Pl0E(context);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public String getLocalizedString(String str) {
        p563se.U080F u080f = this.aXYSYCVY;
        if (u080f == null || u080f.zDWsfFRp() == null) {
            return null;
        }
        return this.aXYSYCVY.zDWsfFRp().ivfTYNl(BgOcqi.eLbhX59K(CJRJarvisApplication.getAppContext()), str, 0);
    }

    @Override // Qn.AAnYcst
    public void hOK23P5(Activity activity, String str, Bundle bundle, Exception exc, boolean z10, boolean z11, int i10) {
        NetworkCustomError networkCustomError = new NetworkCustomError();
        networkCustomError.setStatusCode(410);
        UvR31Td.jdF33N(activity, str, bundle, networkCustomError, str != null, z11, i10);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public Fragment htsFy(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g, Pj.N1vNRFSd n1vNRFSd, String str) {
        return CWlPQz9u.dtqdTx(qChIE25g, n1vNRFSd, str);
    }

    public final void iQPti(RecyclerView recyclerView, FragmentActivity fragmentActivity, List list, StoreFrontGAHandler storeFrontGAHandler) {
        if (!qCP0O(recyclerView.getContext()).booleanValue() || !rCZ0V(recyclerView.getContext())) {
            e13FQ6(list);
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(fragmentActivity));
        recyclerView.setAdapter(new AliKj1I(list, fragmentActivity.getSupportFragmentManager(), storeFrontGAHandler));
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public Boolean isStaging() {
        return Boolean.valueOf(p480pl.MY3jR.mTWLV());
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public ContextWrapper ivfTYNl(Context context) {
        return p563se.W7Cnq5.osx7Pl0E(context);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public boolean jAM6dcNA(Activity activity) {
        if (activity instanceof AJRMainActivity) {
            AJRMainActivity aJRMainActivity = (AJRMainActivity) activity;
            if (aJRMainActivity.eeNMl() && !p502qd.N1vNRFSd.eszJ2B0a.aXYSYCVY() && aJRMainActivity.hTBFqFPh()) {
                return true;
            }
        }
        return false;
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void jNLC3lHE(Context context, CollectPaymentModelClass collectPaymentModelClass) {
        net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a.aXYSYCVY(context, collectPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.AAnYcst.INSTANCE, null);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void jdF33N(PaytmActivity paytmActivity, Zj.RFQ3AA8 rfq3aa8, Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, String str5, String str6) {
        String str7;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            try {
                if (TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                    sMxPLer(paytmActivity, "UPI_DebCheck initiateDeviceBinding() : [ #onSuccess:False    #deviceBindingError:Screen Name Empty-Flow Name Non Empty   flowname:" + str + "]", "", str);
                } else if (TextUtils.isEmpty(str2)) {
                    sMxPLer(paytmActivity, "UPI_DebCheck initiateDeviceBinding() : [ #onSuccess:False    #deviceBindingError:Flow Name Empty-Screen Name Empty]", "", "");
                } else {
                    sMxPLer(paytmActivity, "UPI_DebCheck initiateDeviceBinding() : [ #onSuccess:False    #deviceBindingError:Flow Name Empty-Screen Name Non Empty   screenName:" + str2 + "]", str2, "");
                }
            } catch (Exception unused) {
            }
        }
        if (str5 == null) {
            str7 = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        } else {
            str7 = str5.isEmpty() ? DataTraceBuffer.STATUS_EMPTY : str5;
        }
        try {
            sMxPLer(paytmActivity, "UPI_DebCheck initiateDeviceBinding() : [ #autoDeviceBinding:" + bool + "   #isForceDeviceBinding:" + bool2 + "   #flowName:" + str + "   #screenName:" + str2 + "   #reason:" + str3 + "   #subReason:" + str4 + "   #psp:" + str7 + "]", str2, str);
        } catch (Exception unused2) {
        }
        if (str3 == null) {
            str3 = "";
        }
        if (str4 == null) {
            str4 = "";
        }
        Bundle bundle = new Bundle();
        bundle.putString("postDebFlowName", str6);
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.TPAP_UPI;
        net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a.oZ7qYn(paytmActivity, new net.one97.paytm.oauth.utils.SFMiYa.MY3jR(str, verticalId.name(), str2, str5).eLbhX59K(str3).zDWsfFRp(str4).eszJ2B0a(bool.booleanValue()).dUI84(bool2.booleanValue()).ivfTYNl(str).rjljd6i(bundle).q1ORKN(verticalId.name()).aXYSYCVY(), new AAnYcst(paytmActivity, str2, str, rfq3aa8));
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void kOOHmYh(Context context) {
        context.startActivity(new Intent(context, (Class<?>) SFBrowseCategoryActivity.class));
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void m7KrVcu(Context context, Bundle bundle, MPCChatSourceTracker mPCChatSourceTracker) {
        if (context != null) {
            if (bundle.containsKey(p497q7.SFMiYa.IS_FROM_SCAN) || bundle.containsKey("isGalleryScan") || bundle.containsKey("isMidScan")) {
                ScanPaymentModelClass scanPaymentModelClass = new ScanPaymentModelClass();
                scanPaymentModelClass.n40GqHTQ((Uri) bundle.getParcelable("vpa-data"), Boolean.valueOf(bundle.getBoolean("isMidScan", false)), Boolean.valueOf(bundle.getBoolean("isGalleryScan", false)), Long.valueOf(bundle.getLong("eventScanTime", -1L)), Long.valueOf(bundle.getLong("eventStartTime", -1L)), Boolean.valueOf(bundle.getBoolean("isProprietaryQr", false)));
                ceTXybVl(context, scanPaymentModelClass, mPCChatSourceTracker);
            } else if (bundle.containsKey("vpa-data")) {
                Intent intentXnFvJEz = MTEnterAmountActivity.xnFvJEz(context, new IntentPaymentModelClass().cNOKsX((Uri) bundle.getParcelable("vpa-data")), mPCChatSourceTracker);
                intentXnFvJEz.setFlags(33554432);
                context.startActivity(intentXnFvJEz);
            }
        }
    }

    @Override // Qn.AAnYcst
    public void mK94T(Activity activity, VolleyError volleyError, String str, Bundle bundle, String str2) {
        NetworkCustomError networkCustomError = new NetworkCustomError();
        networkCustomError.setStatusCode(410);
        UvR31Td.wtGiK9b(activity, null, null, networkCustomError, false, true);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void mTWLV(Context context, UPIHawkEyeDataModel uPIHawkEyeDataModel) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.xAepMXB(uPIHawkEyeDataModel.getEventType().name());
        n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.TPAP_UPI.name());
        n1vNRFSd.rD35B(uPIHawkEyeDataModel.getEventName().name());
        n1vNRFSd.pwNLHN6(uPIHawkEyeDataModel.getEventScreenName());
        n1vNRFSd.o2Yc6s8(uPIHawkEyeDataModel.getEventAction().name());
        n1vNRFSd.cSo0B(uPIHawkEyeDataModel.getEventDescription().eszJ2B0a());
        n1vNRFSd.oZuW0(uPIHawkEyeDataModel.getEventMeta().eszJ2B0a());
        n1vNRFSd.bJd1xA(uPIHawkEyeDataModel.getEventIdentifier());
        n1vNRFSd.h50zL1N(uPIHawkEyeDataModel.getEventTime());
        if (uPIHawkEyeDataModel.getCustomValue() != null) {
            n1vNRFSd.aB0u11(uPIHawkEyeDataModel.getCustomValue().intValue());
        }
        if (uPIHawkEyeDataModel.getCustomValue1() != null) {
            n1vNRFSd.sgCXktTD(uPIHawkEyeDataModel.getCustomValue1().intValue());
        }
        if (uPIHawkEyeDataModel.getResponseTime() != null) {
            n1vNRFSd.tF6en9aP(uPIHawkEyeDataModel.getResponseTime().longValue());
        }
        if (uPIHawkEyeDataModel.getFlowName() != null) {
            n1vNRFSd.tV9jQB5(uPIHawkEyeDataModel.getFlowName());
        }
        PI2oT3rO.qLLw0g(n1vNRFSd, uPIHawkEyeDataModel.getEventType().name(), context);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void myMyVU(Context context, String str, String str2) {
        p745yi.MY3jR.aXYSYCVY(context, str2 + Base64.encodeToString(str.getBytes(), 2));
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void n84TFkA9(Activity activity, String str, Xj.N1vNRFSd n1vNRFSd) {
        NativeSDKHelper.INSTANCE.goForUpiLitePayment(activity, str, new LNd998w(n1vNRFSd));
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void nyeBEo(Context context, UpiPluginUPILiteDataModel upiPluginUPILiteDataModel, String str) {
        context.startActivity(MTPostTxnV2.verQq(context, upiPluginUPILiteDataModel, str));
        try {
            Activity activity = (Activity) context;
            if (!Objects.equals(str, "AioSDK") && !Objects.equals(str, "LitePlugin")) {
                return;
            }
            activity.finish();
        } catch (Exception e10) {
            e10.getLocalizedMessage();
        }
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void oZ7qYn(Context context, HawkeyeEventMetaData hawkeyeEventMetaData) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.k85yoboL(hawkeyeEventMetaData);
        n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.TPAP_UPI.name());
        PI2oT3rO.qLLw0g(n1vNRFSd, PBHawkeyeErrorHandler.MTPerformance, context);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public Long oqgjooY() {
        return Long.valueOf(PaytmActivity.INSTANCE.aXYSYCVY());
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void osx7Pl0E(ChatEventModel chatEventModel) {
        net.one97.paytm.upi.RFQ3AA8.eszJ2B0a.aXYSYCVY(chatEventModel, getApplicationContext());
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public long oyaOvpOs() {
        return net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a.uTIfLNK0();
    }

    public final /* synthetic */ void pGHyP(RecyclerView recyclerView, View view, FragmentActivity fragmentActivity, boolean z10, SanitizedResponseModel sanitizedResponseModel) {
        if (sanitizedResponseModel != null) {
            LinkedHashMap<Integer, IWidgetProvider> sfWidgets = sanitizedResponseModel.getSfWidgets();
            List<net.one97.storefront.modal.sfcommon.View> rvWidgets = sanitizedResponseModel.getRvWidgets();
            if (recyclerView != null && (!qCP0O(recyclerView.getContext()).booleanValue() || !rCZ0V(recyclerView.getContext()))) {
                e13FQ6(rvWidgets);
            }
            if (view != null) {
                ajI4U(view, fragmentActivity, sfWidgets, sanitizedResponseModel.getGaListener());
            }
            if (recyclerView != null) {
                yRhi0ouT(recyclerView, fragmentActivity, rvWidgets, sanitizedResponseModel.getGaListener(), z10);
            }
        }
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public Fragment pXVfQS() {
        return net.one97.paytm.moneytransfer.eas.view.fragment.EY5bX.INSTANCE.eszJ2B0a();
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public Map q1ORKN(List list, String str, String str2) {
        try {
            sMxPLer(CJRJarvisApplication.getAppContext(), "UPI_DebCheck isDeviceBindingExistForInputPSPs() : [ #flowName:" + str + "   #screenName:" + str2 + "   #psp:" + p021ai.protectt.app.security.attestation.U080F.eszJ2B0a(",", list) + "]", str2, str);
        } catch (Exception unused) {
        }
        StringBuilder sb2 = new StringBuilder();
        p475pg.JQAVH jqavhJAM6dcNA = net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a.jAM6dcNA(CJRCommonNetworkCall.VerticalId.TPAP_UPI.name(), p021ai.protectt.app.security.attestation.U080F.eszJ2B0a(",", list));
        HashMap map = new HashMap();
        if (jqavhJAM6dcNA.getPspIDsStatus() != null) {
            sb2.append("UPI_DebCheck isDeviceBindingExistForInputPSPs() : Result : [");
            for (p475pg.XR9Xco xR9Xco : jqavhJAM6dcNA.getPspIDsStatus()) {
                if (list.contains(xR9Xco.getPspID())) {
                    map.put(xR9Xco.getPspID(), Boolean.valueOf(xR9Xco.getSuccess()));
                    xR9Xco.getPspID();
                    xR9Xco.getSuccess();
                    sb2.append("   #psp:");
                    sb2.append(xR9Xco.getPspID());
                    sb2.append("   #isSuccess:");
                    sb2.append(xR9Xco.getSuccess());
                }
            }
            sb2.append("]");
        }
        try {
            sMxPLer(CJRJarvisApplication.getAppContext(), sb2.toString(), str2, str);
        } catch (Exception unused2) {
        }
        return map;
    }

    public final Boolean qCP0O(Context context) {
        return Boolean.valueOf(androidx.biometric.LNd998w.oZ7qYn(context).eszJ2B0a() != 12);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public String qLLw0g(String str, String str2) {
        return GTMLoader.pGHyP().kHUok5hr(str, str2);
    }

    public final boolean rCZ0V(Context context) {
        return false;
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void rJCQt16(String str, String str2, Throwable th2) {
        UvR31Td.rJCQt16(str, str2, th2);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void rjljd6i(Activity activity, String str, Xj.N1vNRFSd n1vNRFSd) {
        NativeSDKHelper.INSTANCE.getARQCStatus(activity, str, new RFQ3AA8(n1vNRFSd));
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void rrOpSI(Context context, DeepLinkData deepLinkData) {
        if (context != null) {
            if (deepLinkData != null) {
                context.startActivity(PaymentReqActivity.INSTANCE.aXYSYCVY(context, deepLinkData));
            } else {
                PaymentReqActivity.INSTANCE.eLbhX59K(context);
            }
        }
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void rtsRj(Context context, String str, String str2, String str3, String str4) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.TPAP_UPI.name());
        n1vNRFSd.qTUhfZ(str2);
        n1vNRFSd.tV9jQB5(str3);
        n1vNRFSd.pIeOLUO0(str4);
        PI2oT3rO.qLLw0g(n1vNRFSd, str, context);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void sMxPLer(Context context, String str, String str2, String str3) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.TPAP_UPI.name());
        n1vNRFSd.qTUhfZ(str2);
        n1vNRFSd.tV9jQB5(str3);
        n1vNRFSd.pIeOLUO0(str);
        n1vNRFSd.pfHToxF("Exception");
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, context);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void sVizei(Context context) {
        context.startActivity(new Intent(context, (Class<?>) PaySendActivityV2.class));
    }

    @Override // yj.Qq2TyU2J.MY3jR
    public void sendCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        if (TextUtils.isEmpty(str6) || str6.equalsIgnoreCase("moneytransfer") || str6.equalsIgnoreCase("upi")) {
            str6 = CJRCommonNetworkCall.VerticalId.TPAP_UPI.value;
        }
        net.one97.paytm.gtm.LNd998w.tV9jQB5(context, str, str2, str3, str4, str5, str6);
    }

    @Override // yj.Qq2TyU2J.MY3jR
    public void sendNewCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        String str8 = str7;
        if (TextUtils.isEmpty(str8) || str8.equalsIgnoreCase("moneytransfer") || str8.equalsIgnoreCase("upi")) {
            str8 = CJRCommonNetworkCall.VerticalId.TPAP_UPI.value;
        }
        net.one97.paytm.gtm.LNd998w.tLvuDX9(context, str, str2, str3, str4, str5, str6, str8);
    }

    @Override // yj.Qq2TyU2J.MY3jR
    public void sendNewCustomGTMEventsWithMultipleLabel(Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str5) || str5.equalsIgnoreCase("moneytransfer") || str5.equalsIgnoreCase("upi")) {
            str5 = CJRCommonNetworkCall.VerticalId.TPAP_UPI.value;
        }
        net.one97.paytm.gtm.LNd998w.iH2Sq1o7(context, str, str2, arrayList, str3, str4, str5);
    }

    @Override // yj.Qq2TyU2J.MY3jR
    public void sendOpenScreenGTMEventWithMultipleLabels(Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str5) || str5.equalsIgnoreCase("moneytransfer") || str5.equalsIgnoreCase("upi")) {
            str5 = CJRCommonNetworkCall.VerticalId.TPAP_UPI.value;
        }
        net.one97.paytm.gtm.LNd998w.q621agW(context, str, str2, arrayList, str3, str4, str5);
    }

    @Override // yj.Qq2TyU2J.MY3jR
    public void sendOpenScreenWithDeviceInfo(String str, String str2, Context context) {
        if (TextUtils.isEmpty(str2) || str2.equalsIgnoreCase("moneytransfer") || str2.equalsIgnoreCase("upi")) {
            str2 = CJRCommonNetworkCall.VerticalId.TPAP_UPI.value;
        }
        net.one97.paytm.gtm.LNd998w.wsnPLH(str, str2, context);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void sgXstV(final Context context, final IntentPaymentModelClass intentPaymentModelClass, MPCChatSourceTracker mPCChatSourceTracker) {
        List<ActivityManager.AppTask> appTasks;
        if (context != null) {
            final Intent intentXnFvJEz = MTEnterAmountActivity.xnFvJEz(context, intentPaymentModelClass, mPCChatSourceTracker);
            if (!intentPaymentModelClass.pv6OM() && TextUtils.isEmpty(intentPaymentModelClass.getNet.one97.paytm.nativesdk.Constants.SDKConstants.KEY_UTM_SOURCE_MANDATE java.lang.String()) && !intentPaymentModelClass.getIsReplayIntent()) {
                try {
                    ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                    if (activityManager != null && (appTasks = activityManager.getAppTasks()) != null && appTasks.size() > 0) {
                        appTasks.get(0).finishAndRemoveTask();
                    }
                } catch (Exception unused) {
                }
            }
            try {
                if (TextUtils.isEmpty(intentPaymentModelClass.getNet.one97.paytm.nativesdk.Constants.SDKConstants.KEY_UTM_SOURCE_MANDATE java.lang.String())) {
                    intentXnFvJEz.setFlags(268468224);
                    intentXnFvJEz.setFlags(33554432);
                    context.startActivity(intentXnFvJEz);
                } else {
                    ((Activity) context).startActivityForResult(intentXnFvJEz, 50001);
                }
            } catch (Exception unused2) {
                new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.upi.H8UuVVi
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.zgyCN88q(intentPaymentModelClass, intentXnFvJEz, context);
                    }
                }, 1000L);
            }
        }
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void uTIfLNK0(Context context, UPIHawkEyeDataModel uPIHawkEyeDataModel) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.TPAP_UPI.name());
        n1vNRFSd.qTUhfZ(uPIHawkEyeDataModel.getEventScreenName());
        n1vNRFSd.tV9jQB5("Onboarding");
        n1vNRFSd.pIeOLUO0(new Gson().toJson(uPIHawkEyeDataModel.getEventDescription()));
        n1vNRFSd.cNOKsX(new Gson().toJson(uPIHawkEyeDataModel));
        n1vNRFSd.hykDcAq(uPIHawkEyeDataModel.getEventMeta().eszJ2B0a());
        n1vNRFSd.pfHToxF(uPIHawkEyeDataModel.getEventAction().name());
        PI2oT3rO.qLLw0g(n1vNRFSd, uPIHawkEyeDataModel.getEventType().name(), context);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void uYRSwDm(FragmentActivity fragmentActivity, String str, String str2, String str3, byte[] bArr, boolean z10, Xj.LNd998w lNd998w) {
        Bf.XbU7b xbU7bRjljd6i = new Bf.W7Cnq5().rjljd6i(str, str2, z10);
        Bf.MY3jR mY3jR = bArr != null ? new Bf.MY3jR(bArr) : null;
        if (xbU7bRjljd6i == null) {
            lNd998w.eszJ2B0a(false, false, null, null);
            return;
        }
        Bf.XbU7b xbU7bEszJ2B0a = xbU7bRjljd6i.eszJ2B0a(xbU7bRjljd6i.uYRSwDm(), xbU7bRjljd6i.oZ7qYn(), xbU7bRjljd6i.yxejkub(), xbU7bRjljd6i.zDWsfFRp(), xbU7bRjljd6i.uTIfLNK0(), xbU7bRjljd6i.dUI84(), xbU7bRjljd6i.osx7Pl0E(), xbU7bRjljd6i.mTWLV(), xbU7bRjljd6i.ivfTYNl(), xbU7bRjljd6i.rjljd6i(), xbU7bRjljd6i.q1ORKN(), xbU7bRjljd6i.qLLw0g(), xbU7bRjljd6i.zPJpxWz(), str3, mY3jR);
        if (xbU7bEszJ2B0a == null) {
            lNd998w.eszJ2B0a(false, false, null, null);
            return;
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        supportFragmentManager.ueK9oLv("paytm_protect_result", fragmentActivity, new N1vNRFSd(supportFragmentManager, lNd998w));
        try {
            if (supportFragmentManager.ixFdeR()) {
                supportFragmentManager.rtsRj().ivfTYNl(BcXKTU.zECWbFJ(xbU7bEszJ2B0a), "PaytmProtectComposeDialog").qLLw0g();
            } else {
                BcXKTU.zECWbFJ(xbU7bEszJ2B0a).show(supportFragmentManager, "PaytmProtectComposeDialog");
            }
        } catch (Exception unused) {
            lNd998w.eszJ2B0a(false, false, null, null);
        }
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void wZvYQ(Activity activity, Object obj, net.one97.paytm.upi.transaction.common.models.N1vNRFSd n1vNRFSd) {
        if (activity.isFinishing()) {
            return;
        }
        this.eszJ2B0a = ProgressDialog.show(activity, "", "Please wait...", true);
        Bundle bundle = new Bundle();
        CJRReplacementReason cJRReplacementReason = new CJRReplacementReason();
        cJRReplacementReason.setIssueText(n1vNRFSd.getIssueText());
        cJRReplacementReason.setId(n1vNRFSd.getId());
        bundle.putSerializable("intent_extra_cst_order_reasons", cJRReplacementReason);
        bundle.putString("cstorderItem", new Gson().toJson(obj));
        net.one97.paytm.deeplink.AAnYcst.q1ORKN(activity, bundle, new MY3jR());
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public List wtGiK9b(Context context) {
        return new SmsOnboardingManager().osx7Pl0E(context);
    }

    public final void yRhi0ouT(RecyclerView recyclerView, FragmentActivity fragmentActivity, List list, StoreFrontGAHandler storeFrontGAHandler, boolean z10) {
        if (z10) {
            recyclerView.swapAdapter(new AliKj1I(list, fragmentActivity.getSupportFragmentManager(), storeFrontGAHandler), true);
        } else {
            recyclerView.setLayoutManager(new LinearLayoutManager(fragmentActivity));
            recyclerView.setAdapter(new AliKj1I(list, fragmentActivity.getSupportFragmentManager(), storeFrontGAHandler));
        }
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void ydGaB1bU(Activity activity, int i10, int i11, IJRPaytmDataModel iJRPaytmDataModel, boolean z10, p664vo.AAnYcst aAnYcst, HashMap map, MPCChatSourceTracker mPCChatSourceTracker, QLaNltKD qLaNltKD) {
        if (iJRPaytmDataModel instanceof ContactDetail) {
            net.one97.paytm.moneytransfer.eas.helper.GU39Hcg.eszJ2B0a.gOqrBax(activity, i10, i11, (ContactDetail) iJRPaytmDataModel, z10, aAnYcst, new MPCChatSourceTracker("WithoutChat", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, Collections.EMPTY_MAP, map), map, qLaNltKD);
        }
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public boolean yiLiUsMh(String str) {
        return net.one97.paytm.scanner.utils.GU39Hcg.eszJ2B0a.eLbhX59K(str);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void yxejkub(final String str, ArrayList arrayList) {
        HashMap map = new HashMap();
        arrayList.forEach(new Consumer() { // from class: net.one97.paytm.upi.IMpOqqn
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                PGzD6265.baBvqf(str, (String) obj);
            }
        });
        if (arrayList.size() == 1) {
            map.put(net.one97.paytm.network.XbU7b.KEY1, (String) arrayList.get(0));
            net.one97.paytm.network.AAnYcst.eszJ2B0a.aXYSYCVY(str, map);
        } else if (arrayList.size() == 2) {
            map.put(net.one97.paytm.network.XbU7b.KEY1, (String) arrayList.get(0));
            map.put(net.one97.paytm.network.XbU7b.KEY2, (String) arrayList.get(1));
            net.one97.paytm.network.AAnYcst.eszJ2B0a.aXYSYCVY(str, map);
        }
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void z3luKc(Activity activity) {
        if (activity != null) {
            p227hc.LNd998w.uYRSwDm(getApplicationContext(), null);
            p227hc.LNd998w.rJCQt16(activity, false, null, false);
            Intent intentELbhX59K = YcaGN.eszJ2B0a.eLbhX59K(activity);
            intentELbhX59K.putExtra(p497q7.SFMiYa.INTENT_EXTRA_START_LOGIN, true);
            intentELbhX59K.addFlags(67108864);
            intentELbhX59K.addFlags(268435456);
            activity.startActivity(intentELbhX59K);
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x027c  */
    /* JADX WARN: Code duplicated, block: B:53:0x028e  */
    @Override // net.one97.paytm.upi.GMtmhHQ
    public String zDWsfFRp(Context context, MTPaymentTransactionMode mTPaymentTransactionMode, HashMap map, QLaNltKD qLaNltKD) {
        PaymentCombinationRequest paymentCombinationRequest;
        HashMap map2 = map == null ? new HashMap() : map;
        if (mTPaymentTransactionMode instanceof MTPaymentTransactionMode.CustomerID) {
            paymentCombinationRequest = new PaymentCombinationRequest(null, null, null, null, ((MTPaymentTransactionMode.CustomerID) mTPaymentTransactionMode).getCustomerID(), null, null, null, null, null, false, mTPaymentTransactionMode.getUserType(), p497q7.Lx1jI.wsnPLH(context), "", (String) map2.getOrDefault("p2mt_source", null), null);
        } else if (mTPaymentTransactionMode instanceof MTPaymentTransactionMode.MobileNumber) {
            paymentCombinationRequest = new PaymentCombinationRequest(null, null, null, null, null, ((MTPaymentTransactionMode.MobileNumber) mTPaymentTransactionMode).getPhoneNumber(), null, null, null, null, false, mTPaymentTransactionMode.getUserType(), p497q7.Lx1jI.wsnPLH(context), "", (String) map2.getOrDefault("p2mt_source", null), null);
        } else if (mTPaymentTransactionMode instanceof MTPaymentTransactionMode.BankAccountWithAccRefId) {
            paymentCombinationRequest = new PaymentCombinationRequest(null, null, null, null, null, null, ((MTPaymentTransactionMode.BankAccountWithAccRefId) mTPaymentTransactionMode).getAccRefId(), null, null, null, false, mTPaymentTransactionMode.getUserType(), p497q7.Lx1jI.wsnPLH(context), "", (String) map2.getOrDefault("p2mt_source", null), null);
        } else if (mTPaymentTransactionMode instanceof MTPaymentTransactionMode.VPA) {
            MTPaymentTransactionMode.VPA vpa = (MTPaymentTransactionMode.VPA) mTPaymentTransactionMode;
            paymentCombinationRequest = new PaymentCombinationRequest(vpa.getVpa(), null, null, null, null, null, null, null, null, null, false, mTPaymentTransactionMode.getUserType(), p497q7.Lx1jI.wsnPLH(context), "", (String) map2.getOrDefault("p2mt_source", null), Boolean.valueOf(vpa.getIsVpaEntered()));
        } else if (mTPaymentTransactionMode instanceof MTPaymentTransactionMode.CustomerIDWithVPA) {
            MTPaymentTransactionMode.CustomerIDWithVPA customerIDWithVPA = (MTPaymentTransactionMode.CustomerIDWithVPA) mTPaymentTransactionMode;
            paymentCombinationRequest = new PaymentCombinationRequest(customerIDWithVPA.getVpa(), null, null, null, customerIDWithVPA.getCustomerID(), null, null, null, null, null, false, mTPaymentTransactionMode.getUserType(), p497q7.Lx1jI.wsnPLH(context), "", (String) map2.getOrDefault("p2mt_source", null), Boolean.TRUE);
        } else {
            if (!(mTPaymentTransactionMode instanceof MTPaymentTransactionMode.BankAccountWithAccountIFSC)) {
                if (mTPaymentTransactionMode instanceof MTPaymentTransactionMode.Merchant) {
                    paymentCombinationRequest = new PaymentCombinationRequest(null, null, null, null, null, null, null, null, null, null, true, mTPaymentTransactionMode.getUserType(), p497q7.Lx1jI.wsnPLH(context), "", (String) map2.getOrDefault("p2mt_source", null), null);
                    paymentCombinationRequest.setMid(((MTPaymentTransactionMode.Merchant) mTPaymentTransactionMode).getMid());
                } else if (mTPaymentTransactionMode instanceof MTPaymentTransactionMode.QrCode) {
                    try {
                        Uri uri = Uri.parse(((MTPaymentTransactionMode.QrCode) mTPaymentTransactionMode).getQrCode());
                        ScanPaymentModelClass scanPaymentModelClass = new ScanPaymentModelClass();
                        scanPaymentModelClass.n40GqHTQ(uri, Boolean.FALSE, ((MTPaymentTransactionMode.QrCode) mTPaymentTransactionMode).getIsFromGalleryScan(), 0L, 0L, Boolean.valueOf(((MTPaymentTransactionMode.QrCode) mTPaymentTransactionMode).getIsProprietaryQr()));
                        PaymentCombinationRequest paymentCombinationRequest2 = new PaymentCombinationRequest(uri.getQueryParameter("pa"), null, null, uri.getQueryParameter("am"), null, null, null, null, uri.toString(), scanPaymentModelClass, false, mTPaymentTransactionMode.getUserType(), p497q7.Lx1jI.wsnPLH(context), "", (String) map2.getOrDefault("p2mt_source", null), null);
                        try {
                            Eu8HaRy eu8HaRy = Eu8HaRy.eszJ2B0a;
                            String strSgXstV = eu8HaRy.sgXstV();
                            if (((MTPaymentTransactionMode.QrCode) mTPaymentTransactionMode).getIsPaytmQrCode()) {
                                String strCeTXybVl = (TextUtils.isEmpty(paymentCombinationRequest2.getReceiverVpa()) || !SvaBAkIt.dUI84().rJCQt16(paymentCombinationRequest2.getReceiverVpa())) ? eu8HaRy.ceTXybVl() : eu8HaRy.d3penA();
                                strSgXstV = strCeTXybVl;
                                paymentCombinationRequest2.setMVpa(paymentCombinationRequest2.getReceiverVpa());
                                paymentCombinationRequest2.setMid(Uri.parse(((MTPaymentTransactionMode.QrCode) mTPaymentTransactionMode).getQrCode()).getQueryParameter("pyMid"));
                                paymentCombinationRequest2.setQrCodeId(Uri.parse(((MTPaymentTransactionMode.QrCode) mTPaymentTransactionMode).getQrCode()).getQueryParameter(p497q7.SFMiYa.QR_KEY_IN_UPI_DL));
                            }
                            map2.put("combination_category", strSgXstV);
                            paymentCombinationRequest = paymentCombinationRequest2;
                        } catch (Exception e10) {
                            e = e10;
                            paymentCombinationRequest = paymentCombinationRequest2;
                            sMxPLer(context, e.getMessage(), "EAS", "QRCode");
                        }
                    } catch (Exception e11) {
                        e = e11;
                        paymentCombinationRequest = null;
                    }
                } else {
                    paymentCombinationRequest = null;
                }
                if (paymentCombinationRequest != null) {
                    return MTPaymentTransactionMode.class.getSimpleName();
                }
                paymentCombinationRequest.setPulseCategory((String) map2.getOrDefault("combination_category", null));
                return net.one97.paytm.moneytransfer.eas.helper.GU39Hcg.eszJ2B0a.iQPti(context, paymentCombinationRequest, null, qLaNltKD);
            }
            MTPaymentTransactionMode.BankAccountWithAccountIFSC bankAccountWithAccountIFSC = (MTPaymentTransactionMode.BankAccountWithAccountIFSC) mTPaymentTransactionMode;
            paymentCombinationRequest = new PaymentCombinationRequest(null, bankAccountWithAccountIFSC.getBankAccount(), bankAccountWithAccountIFSC.getIfsc(), null, null, null, null, null, null, null, true, mTPaymentTransactionMode.getUserType(), p497q7.Lx1jI.wsnPLH(context), "", (String) map2.getOrDefault("p2mt_source", null), null);
        }
        if (paymentCombinationRequest != null) {
            return MTPaymentTransactionMode.class.getSimpleName();
        }
        paymentCombinationRequest.setPulseCategory((String) map2.getOrDefault("combination_category", null));
        return net.one97.paytm.moneytransfer.eas.helper.GU39Hcg.eszJ2B0a.iQPti(context, paymentCombinationRequest, null, qLaNltKD);
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void zPJpxWz(Map map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new SFVerticalCacheData((String) entry.getKey(), new SFCacheDataType.StringTypeSF((String) entry.getValue()), true));
        }
        map.toString();
        SFCacheUtils.INSTANCE.updateVerticalData((List<SFVerticalCacheData>) arrayList, true);
    }

    public final /* synthetic */ void zgyCN88q(IntentPaymentModelClass intentPaymentModelClass, Intent intent, Context context) {
        if (!TextUtils.isEmpty(intentPaymentModelClass.getNet.one97.paytm.nativesdk.Constants.SDKConstants.KEY_UTM_SOURCE_MANDATE java.lang.String())) {
            intent.setFlags(268435456);
            ((Activity) context).startActivityForResult(intent, 50001);
        } else {
            intent.setFlags(268468224);
            intent.setFlags(33554432);
            getApplicationContext().startActivity(intent);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public class AAnYcst implements p445og.RFQ3AA8 {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ PaytmActivity eszJ2B0a;
        public final /* synthetic */ Zj.RFQ3AA8 zDWsfFRp;

        public AAnYcst(PaytmActivity paytmActivity, String str, String str2, Zj.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = paytmActivity;
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
            this.zDWsfFRp = rfq3aa8;
        }

        @Override // p445og.RFQ3AA8
        public void onFailure(boolean z10, String str, p475pg.Lx1jI lx1jI, Bundle bundle) {
            try {
                PGzD6265.this.sMxPLer(this.eszJ2B0a, "UPI_DebCheck initiateDeviceBinding() : [ #onSuccess:False    #deviceBindingError:" + lx1jI.name() + "]", this.aXYSYCVY, this.eLbhX59K);
            } catch (Exception unused) {
            }
            this.zDWsfFRp.onError(lx1jI.name());
        }

        @Override // p445og.RFQ3AA8
        public void onSuccess(Bundle bundle) {
            try {
                PGzD6265.this.sMxPLer(this.eszJ2B0a, "UPI_DebCheck initiateDeviceBinding() : [ #onSuccess:True ]", this.aXYSYCVY, this.eLbhX59K);
            } catch (Exception unused) {
            }
            this.zDWsfFRp.onSuccess(true);
        }

        @Override // p445og.RFQ3AA8
        public void onContinueWithOtpClicked() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public class MY3jR implements DuA2vx {
        public MY3jR() {
        }

        @Override // net.one97.paytm.DuA2vx
        public void dismiss() {
            PGzD6265.this.eszJ2B0a.dismiss();
        }

        @Override // net.one97.paytm.DuA2vx
        public void show() {
        }
    }

    public static /* synthetic */ void baBvqf(String str, String str2) {
    }

    @Override // net.one97.paytm.upi.GMtmhHQ
    public void aXYSYCVY(Context context, Intent intent) {
    }
}
