package net.one97.paytm.nativesdk;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Utils.Server;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.app.VerifyPromoCallbackListener;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.orflow.interfaces.GAEventListener;
import net.one97.paytm.nativesdk.orflow.interfaces.OnPromoActivityDestroyListener;
import net.one97.paytm.nativesdk.orflow.promo.DeeplinkCommunicator;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.model.Request;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\rB+\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u000eJ$\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00120\u0011j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0012`\u0013H\u0002J/\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001cH\u0007¢\u0006\u0002\u0010\u001dJ/\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007¢\u0006\u0002\u0010!J0\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020\u001cJ&\u0010*\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0012\u0018\u00010,H\u0016J&\u0010-\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010.\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016J\u000e\u0010/\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0002J\u0010\u00100\u001a\u00020\u00152\u0006\u00101\u001a\u00020\nH\u0016J\u0006\u00102\u001a\u00020\nJ\u0006\u00103\u001a\u00020\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lnet/one97/paytm/nativesdk/NativeSdkPromoHelper;", "Lnet/one97/paytm/nativesdk/orflow/interfaces/GAEventListener;", "Lnet/one97/paytm/nativesdk/orflow/interfaces/OnPromoActivityDestroyListener;", "mid", "", SDKConstants.KEY_SSO_TOKEN, "verticalName", "configuration", "Lnet/one97/paytm/nativesdk/orflow/promo/PromoHelper$Configuration;", "isMultiItemEmiFlow", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/orflow/promo/PromoHelper$Configuration;Z)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "onPromoActivityDestroyListener", "getGTMValues", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "startPromoSearchActivity", "", "context", "Landroid/content/Context;", "amount", "", "promoSearchResponse", "listener", "Lnet/one97/paytm/nativesdk/app/VerifyPromoCallbackListener;", "(Landroid/content/Context;Ljava/lang/Double;Ljava/lang/String;Lnet/one97/paytm/nativesdk/app/VerifyPromoCallbackListener;)V", "startPromoSearchActivityWithoutData", "promoSearchRequest", "Lnet/one97/paytm/nativesdk/orflow/promo/model/Request;", "(Landroid/content/Context;Ljava/lang/Double;Lnet/one97/paytm/nativesdk/orflow/promo/model/Request;Lnet/one97/paytm/nativesdk/app/VerifyPromoCallbackListener;)V", "openPromoPayOptionsBottomSheet", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "cjPayMethodResponse", "Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;", "responseParam", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$VerifyResponseData;", "verifyPromoCallbackListener", "sendGAEvents", "eventMap", "", "sendScreenViewEvent", "screenName", "setOnPromoActivityDestroyListener", "onPromoSearchActivityDestroy", "b", "isPaymentIntentPresent", "resetPaymentIntent", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeSdkPromoHelper implements GAEventListener, OnPromoActivityDestroyListener {
    public static final int $stable = 8;
    private PromoHelper.Configuration configuration;
    private boolean isMultiItemEmiFlow;
    private String mid;
    private OnPromoActivityDestroyListener onPromoActivityDestroyListener;
    private String ssoToken;
    private String verticalName;

    public NativeSdkPromoHelper(String mid, String ssoToken, String verticalName, PromoHelper.Configuration configuration, boolean z10) {
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(ssoToken, "ssoToken");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.mid = mid;
        this.ssoToken = ssoToken;
        this.verticalName = verticalName;
        this.configuration = configuration;
        this.isMultiItemEmiFlow = z10;
        if (TextUtils.isEmpty(configuration.getMVerticalName())) {
            this.configuration.setVerticalName(this.verticalName);
        }
        if (StringsKt.equals("mall", this.verticalName, true)) {
            PromoHelper.INSTANCE.getInstance().setMultiItemEmiFlow(true);
        } else {
            PromoHelper.INSTANCE.getInstance().setMultiItemEmiFlow(this.isMultiItemEmiFlow);
        }
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        companion.getInstance().setGTMStringValues(getGTMValues());
        PaytmSDK.setServer(p480pl.MY3jR.mTWLV() ? Server.STAGING : Server.PRODUCTION);
        NativeSDKInteractor.INSTANCE.registerProductionUpiListeners(false);
        companion.getInstance().setORFlowOpenDeeplinkCommunicator(new DeeplinkCommunicator() { // from class: net.one97.paytm.nativesdk.NativeSdkPromoHelper.1
            @Override // net.one97.paytm.nativesdk.orflow.promo.DeeplinkCommunicator
            public void openScreenViaDeeplink(Context context, String s10) {
                p745yi.MY3jR.aXYSYCVY(context, s10);
            }
        });
    }

    private final HashMap<String, Object> getGTMValues() {
        HashMap<String, Object> map = new HashMap<>();
        map.put(SDKConstants.KEY_GTM_CONSENT_COFT_LIMITED_VALUE, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.KEY_GTM_CONSENT_COFT_LIMITED_VALUE, 2)));
        map.put(SDKConstants.KEY_GTM_PG_VSC_ENABLED_NEW_CARD, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_GTM_PG_VSC_ENABLED_NEW_CARD, false)));
        map.put(SDKConstants.KEY_GTM_PG_ENABLE_SCP_TEXT_NEW, GTMLoader.pGHyP().kHUok5hr(SDKConstants.KEY_GTM_PG_ENABLE_SCP_TEXT_NEW, "Enable Single Click Payments up to Rs.2000 with one-time OTP setup. (Please uncheck if you do not wish to enable)"));
        map.put(SDKConstants.KEY_GTM_PG_SCP_ENABLED_INFO_DESCRIPTION_NEW, GTMLoader.pGHyP().kHUok5hr(SDKConstants.KEY_GTM_PG_SCP_ENABLED_INFO_DESCRIPTION_NEW, "For payments up to 2000, OTP  and CVV are not required"));
        map.put(SDKConstants.KEY_GTM_COFT_PRE_TICK_CONSENT, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_GTM_COFT_PRE_TICK_CONSENT, true)));
        map.put(SDKConstants.KEY_GTM_COFT_BIN_DIGIT_LENGTH, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.KEY_GTM_COFT_BIN_DIGIT_LENGTH, 9)));
        map.put(SDKConstants.KEY_VISA_CONSENT, Integer.valueOf(GTMLoader.pGHyP().pIeOLUO0(SDKConstants.KEY_VISA_CONSENT, -1)));
        map.put(SDKConstants.PG_KEY_APP_BASEURL, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_APP_PAYMENT_BASEURL, SDKConstants.PG_PAYMENTS_BASE_URL));
        map.put("JRWalletReactivationDeeplink", GTMLoader.pGHyP().kHUok5hr("JRWalletReactivationDeeplink", ""));
        map.put(SDKConstants.PG_KEY_GTM_WALLET_REACTIVATION_STRING, GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_GTM_WALLET_REACTIVATION_STRING, ""));
        map.put(SDKConstants.KEY_PG_CHARGE_CCF_RUPAY_CC, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_PG_CHARGE_CCF_RUPAY_CC, true)));
        map.put(SDKConstants.PG_SHOULD_REMOVE_WALLET_IF_INACTIVE, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.PG_SHOULD_REMOVE_WALLET_IF_INACTIVE, true)));
        map.put(SDKConstants.GTM_PAY_ASSIST_CLIENT_ID, GTMLoader.pGHyP().kHUok5hr(SDKConstants.GTM_PAY_ASSIST_CLIENT_ID, ""));
        map.put(SDKConstants.GTM_PAY_ASSIST_SECRET_KEY, GTMLoader.pGHyP().kHUok5hr(SDKConstants.GTM_PAY_ASSIST_SECRET_KEY, ""));
        map.put(SDKConstants.KEY_ENABLE_UPI_OR_FLOW, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_ENABLE_UPI_OR_FLOW, true)));
        map.put(SDKConstants.KEY_SHOW_UPI_POSTPAID_AVAILABLE_LIMIT, Boolean.valueOf(GTMLoader.pGHyP().mK94T(SDKConstants.KEY_SHOW_UPI_POSTPAID_AVAILABLE_LIMIT, true)));
        return map;
    }

    public final boolean isPaymentIntentPresent() {
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        ArrayList<PaymentIntent> paymentIntent = companion.getInstance().getPaymentIntent();
        return paymentIntent != null && companion.getInstance().getPaymentIntent() != null && paymentIntent.size() > 0 && StringsKt.equals("mall", companion.getInstance().getVerticalName(), true);
    }

    @Override // net.one97.paytm.nativesdk.orflow.interfaces.OnPromoActivityDestroyListener
    public void onPromoSearchActivityDestroy(boolean b10) {
        OnPromoActivityDestroyListener onPromoActivityDestroyListener = this.onPromoActivityDestroyListener;
        if (onPromoActivityDestroyListener != null) {
            onPromoActivityDestroyListener.onPromoSearchActivityDestroy(b10);
        }
    }

    public final void openPromoPayOptionsBottomSheet(FragmentManager fragmentManager, double amount, CJPayMethodResponse cjPayMethodResponse, PaytmSDKRequestClient.VerifyResponseData responseParam, VerifyPromoCallbackListener verifyPromoCallbackListener) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(cjPayMethodResponse, "cjPayMethodResponse");
        Intrinsics.checkNotNullParameter(verifyPromoCallbackListener, "verifyPromoCallbackListener");
        NativeSDKInteractor.INSTANCE.registerProductionUpiListeners(false);
        PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        companion.getInstance().setGaEventListener(this);
        companion.getInstance().setOnPromoActivityDestroyListener(this);
        companion.getInstance().openPromoPayOptionsBottomSheet(fragmentManager, amount, this.mid, this.ssoToken, cjPayMethodResponse, responseParam, this.configuration, verifyPromoCallbackListener);
    }

    public final void resetPaymentIntent() {
        PromoHelper.INSTANCE.getInstance().clearPaymentIntent();
    }

    @Override // net.one97.paytm.nativesdk.orflow.interfaces.GAEventListener
    public void sendGAEvents(Context context, Map<String, Object> eventMap) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (eventMap != null) {
            try {
                eventMap.put("user_id", p497q7.LNd998w.gOqrBax(context));
                net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", eventMap, context);
            } catch (Exception unused) {
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.interfaces.GAEventListener
    public void sendScreenViewEvent(Context context, String screenName, String verticalName) {
        net.one97.paytm.gtm.LNd998w.wsnPLH(screenName, verticalName, context);
    }

    public final void setOnPromoActivityDestroyListener(OnPromoActivityDestroyListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onPromoActivityDestroyListener = listener;
    }

    public final void startPromoSearchActivity(Context context, Double amount, String promoSearchResponse, VerifyPromoCallbackListener listener) throws NullPointerException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(promoSearchResponse, "promoSearchResponse");
        Intrinsics.checkNotNullParameter(listener, "listener");
        NativeSDKInteractor.INSTANCE.registerProductionUpiListeners(false);
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        companion.getInstance().setGaEventListener(this);
        companion.getInstance().setOnPromoActivityDestroyListener(this);
        PromoHelper companion2 = companion.getInstance();
        Intrinsics.checkNotNull(amount);
        companion2.startPromoSearchActivity(context, amount.doubleValue(), this.mid, this.ssoToken, promoSearchResponse, this.configuration, listener);
    }

    public final void startPromoSearchActivityWithoutData(Context context, Double amount, Request promoSearchRequest, VerifyPromoCallbackListener listener) throws NullPointerException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(promoSearchRequest, "promoSearchRequest");
        Intrinsics.checkNotNullParameter(listener, "listener");
        NativeSDKInteractor.INSTANCE.registerProductionUpiListeners(false);
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        companion.getInstance().setGaEventListener(this);
        companion.getInstance().setOnPromoActivityDestroyListener(this);
        PromoHelper companion2 = companion.getInstance();
        Intrinsics.checkNotNull(amount);
        companion2.startPromoSearchActivityWithoutData(context, amount.doubleValue(), this.mid, this.ssoToken, promoSearchRequest, this.configuration, listener);
    }

    public /* synthetic */ NativeSdkPromoHelper(String str, String str2, String str3, PromoHelper.Configuration configuration, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, configuration, (i10 & 16) != 0 ? false : z10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NativeSdkPromoHelper(String mid, String ssoToken, String verticalName) {
        this(mid, ssoToken, verticalName, new PromoHelper.Configuration().setServer(Server.PRODUCTION), false);
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(ssoToken, "ssoToken");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
    }

    public /* synthetic */ NativeSdkPromoHelper(String str, String str2, String str3, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? false : z10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NativeSdkPromoHelper(String mid, String ssoToken, String verticalName, boolean z10) {
        this(mid, ssoToken, verticalName, new PromoHelper.Configuration().setServer(Server.PRODUCTION), z10);
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(ssoToken, "ssoToken");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
    }
}
