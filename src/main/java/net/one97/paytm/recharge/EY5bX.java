package net.one97.paytm.recharge;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.DuA2vx;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.CJRItem;
import net.one97.paytm.common.entity.CJRPGTokenList;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrderList;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryPayment;
import net.one97.paytm.controller.RiskInformationController;
import net.one97.paytm.finance.JarvisFinanceHelper;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.landingpage.activity.HomeBaseActivity;
import net.one97.paytm.nativesdk.NativeSDKHelper;
import net.one97.paytm.nativesdk.NativeSdkPromoHelper;
import net.one97.paytm.nativesdk.Utils.Server;
import net.one97.paytm.nativesdk.app.VerifyPromoCallbackListener;
import net.one97.paytm.nativesdk.common.listeners.NativeSDKListener;
import net.one97.paytm.nativesdk.orflow.interfaces.OnPromoActivityDestroyListener;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.model.Request;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.model.v4.CJRCategoryData;
import net.one97.paytm.utils.HUwff;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.Q5YIo;
import net.one97.paytm.utils.UvR31Td;
import net.one97.paytm.wallet.activity.AJRConfirmIFSCActivity;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.utils.SFInterface;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewmodel.HomeResponse;
import net.one97.storefront.widgets.blueprints.IStaticWidget;
import net.one97.storefront.widgets.blueprints.SFWidget;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class EY5bX implements Pl.N1vNRFSd {
    public final String aXYSYCVY = "pb_passcode_rsa_key";
    public NativeSDKHelper eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class AAnYcst implements p411nc.LNd998w {
        public final /* synthetic */ SFWidget eszJ2B0a;

        public AAnYcst(SFWidget sFWidget) {
            this.eszJ2B0a = sFWidget;
        }

        @Override // p411nc.LNd998w
        public void aXYSYCVY(String str) {
            SFWidget sFWidget = this.eszJ2B0a;
            if (sFWidget instanceof IStaticWidget) {
                IStaticWidget iStaticWidget = (IStaticWidget) sFWidget;
                if (str == null) {
                    str = "";
                }
                iStaticWidget.animateView(str);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.ObjectRef<net.one97.paytm.recharge.RFQ3AA8> $adapter;
        final /* synthetic */ p298jm.N1vNRFSd $dataPopulatedListener;
        final /* synthetic */ SanitizedResponseModel $sanitizedResponseModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(p298jm.N1vNRFSd n1vNRFSd, Ref.ObjectRef<net.one97.paytm.recharge.RFQ3AA8> objectRef, SanitizedResponseModel sanitizedResponseModel, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$dataPopulatedListener = n1vNRFSd;
            this.$adapter = objectRef;
            this.$sanitizedResponseModel = sanitizedResponseModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$dataPopulatedListener, this.$adapter, this.$sanitizedResponseModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$dataPopulatedListener.eszJ2B0a(this.$adapter.element, this.$sanitizedResponseModel.getRvWidgets());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class RFQ3AA8 implements Qa.AXWzg4r {
        public final /* synthetic */ PI2oT3rO.N1vNRFSd njNibPNp;
        public final /* synthetic */ Context vo5p9AUA;

        public RFQ3AA8(PI2oT3rO.N1vNRFSd n1vNRFSd, Context context) {
            this.njNibPNp = n1vNRFSd;
            this.vo5p9AUA = context;
        }

        @Override // Qa.AXWzg4r
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String t10) {
            Intrinsics.checkNotNullParameter(t10, "t");
            this.njNibPNp.tV9jQB5(t10);
            PI2oT3rO.qLLw0g(this.njNibPNp, AddMoneyConstants.THIRD_PARTY_ERROR, this.vo5p9AUA);
        }

        @Override // Qa.AXWzg4r
        public void onError(Throwable e10) {
            Intrinsics.checkNotNullParameter(e10, "e");
            PI2oT3rO.qLLw0g(this.njNibPNp, AddMoneyConstants.THIRD_PARTY_ERROR, this.vo5p9AUA);
        }

        @Override // Qa.AXWzg4r
        public void onSubscribe(Ra.RFQ3AA8 d10) {
            Intrinsics.checkNotNullParameter(d10, "d");
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, net.one97.paytm.recharge.RFQ3AA8] */
    public static final Unit dUI84(CJRHomePageV2 cJRHomePageV2, boolean z10, FragmentActivity fragmentActivity, p298jm.N1vNRFSd n1vNRFSd) {
        HomeResponse homeResponse = (HomeResponse) new Gson().fromJson(new Gson().toJson(cJRHomePageV2), HomeResponse.class);
        SFInterface sFInterface = SFInterface.INSTANCE;
        Intrinsics.checkNotNull(homeResponse);
        SanitizedResponseModel sanitizedResponse$default = SFInterface.getSanitizedResponse$default(sFInterface, homeResponse, false, "RECHARGES", 0, null, z10 ? SFUtils.BannerOrientation.VERTICAL : SFUtils.BannerOrientation.HORIZONTAL, null, 88, null);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new net.one97.paytm.recharge.RFQ3AA8(sanitizedResponse$default.getRvWidgets(), sanitizedResponse$default.getGaListener());
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(fragmentActivity), null, null, new MY3jR(n1vNRFSd, objectRef, sanitizedResponse$default, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final void oZ7qYn(p451om.AAnYcst aAnYcst, Qa.O5Z56VT6 emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (emitter.isDisposed()) {
            return;
        }
        try {
            emitter.onSuccess(new Gson().toJson(aAnYcst.rjljd6i()));
        } catch (Exception e10) {
            emitter.tryOnError(e10);
        }
    }

    public static final void rjljd6i(Context context, View view) {
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        net.one97.paytm.utils.PGzD6265.c1pvtY((Activity) context, view);
    }

    @Override // Pl.N1vNRFSd
    public void checkDeepLinking(Context context, String deeplink) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        p745yi.MY3jR.aXYSYCVY(context, deeplink);
    }

    @Override // Pl.N1vNRFSd
    public boolean checkErrorCode(Context context, Exception inError1) {
        Intrinsics.checkNotNullParameter(inError1, "inError1");
        return UvR31Td.ivfTYNl(context, inError1);
    }

    @Override // Pl.N1vNRFSd
    public void clearNativeSdkHelper() {
        this.eszJ2B0a = null;
    }

    @Override // Pl.N1vNRFSd
    public void clearRiskData() {
        RiskInformationController.aXYSYCVY().eszJ2B0a();
    }

    @Override // Pl.N1vNRFSd
    public void dropBreadCrumb(String tag, String label) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        net.one97.paytm.utils.PGzD6265.zPJpxWz(tag, label);
    }

    @Override // Pl.N1vNRFSd
    public void fetchWalletToken(Context activity, Ml.MY3jR listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        O0DWnU.qLLw0g(activity, listener, CJRCommonNetworkCall.VerticalId.RECHARGES);
    }

    @Override // Pl.N1vNRFSd
    public Context getApplicationContext() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // Pl.N1vNRFSd
    public String getBankAuthPasscodeRSA() {
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT(this.aXYSYCVY);
        Intrinsics.checkNotNullExpressionValue(strMO2eijT, "getString(...)");
        return strMO2eijT;
    }

    @Override // Pl.N1vNRFSd
    public String getCartID(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return O0DWnU.eLbhX59K(context);
    }

    @Override // Pl.N1vNRFSd
    public HashMap getCategoryIdUrl() {
        HashMap mCategoryIdUrl = HomeBaseActivity.aunfN;
        Intrinsics.checkNotNullExpressionValue(mCategoryIdUrl, "mCategoryIdUrl");
        return mCategoryIdUrl;
    }

    @Override // Pl.N1vNRFSd
    public HashMap getCategoryIdUrlType() {
        HashMap mCategoryIdUrlType = HomeBaseActivity.lxTJQA;
        Intrinsics.checkNotNullExpressionValue(mCategoryIdUrlType, "mCategoryIdUrlType");
        return mCategoryIdUrlType;
    }

    @Override // Pl.N1vNRFSd
    public void getCstOrderIssueIntent(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        net.one97.paytm.deeplink.AAnYcst.eLbhX59K(context, bundle);
    }

    @Override // Pl.N1vNRFSd
    public CJRHomePageItem getDeepLinkDataItem(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        CJRHomePageItem cJRHomePageItemEszJ2B0a = Q5YIo.eszJ2B0a(context, url);
        Intrinsics.checkNotNullExpressionValue(cJRHomePageItemEszJ2B0a, "getDeepLinkDataItem(...)");
        return cJRHomePageItemEszJ2B0a;
    }

    @Override // Pl.N1vNRFSd
    public Fragment getFJRGoldSubscriptionListFragment() {
        Fragment fJRGoldSubscriptionListFragment = JarvisFinanceHelper.getInstance().getFinanceAccessProviderListener().getFJRGoldSubscriptionListFragment();
        Intrinsics.checkNotNullExpressionValue(fJRGoldSubscriptionListFragment, "getFJRGoldSubscriptionListFragment(...)");
        return fJRGoldSubscriptionListFragment;
    }

    @Override // Pl.N1vNRFSd
    public CJRFrequentOrderList getFrequentOrderList() {
        CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = CJRJarvisApplication.INSTANCE.aXYSYCVY();
        Intrinsics.checkNotNull(cJRJarvisApplicationAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.app.CJRJarvisApplication");
        return cJRJarvisApplicationAXYSYCVY.getFrequentOrderList();
    }

    @Override // Pl.N1vNRFSd
    public long getFrequentOrderListLastUpdatedTime() {
        CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = CJRJarvisApplication.INSTANCE.aXYSYCVY();
        Intrinsics.checkNotNull(cJRJarvisApplicationAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.app.CJRJarvisApplication");
        return cJRJarvisApplicationAXYSYCVY.getFrequentOrderListLastUpdatedTime();
    }

    @Override // Pl.N1vNRFSd
    public Map getHeader(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return O0DWnU.zDWsfFRp(context);
    }

    @Override // Pl.N1vNRFSd
    public RecyclerView.GU39Hcg getHomeFragmentWidgetAdapter(p298jm.AAnYcst clickListener, final FragmentActivity activity, final CJRHomePageV2 response, String gaKey, RecyclerView fixedInfiniteGridHeader, CJRItem cJRItem, View infiniteTabBorder, final p298jm.N1vNRFSd dataPopulatedListener, IGAHandlerListener gaHandlerListener, final boolean z10) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(gaKey, "gaKey");
        Intrinsics.checkNotNullParameter(fixedInfiniteGridHeader, "fixedInfiniteGridHeader");
        Intrinsics.checkNotNullParameter(infiniteTabBorder, "infiniteTabBorder");
        Intrinsics.checkNotNullParameter(dataPopulatedListener, "dataPopulatedListener");
        Intrinsics.checkNotNullParameter(gaHandlerListener, "gaHandlerListener");
        com.paytm.utility.storage.MY3jR.eszJ2B0a(new Function0() { // from class: net.one97.paytm.recharge.ZKBAd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EY5bX.dUI84(response, z10, activity, dataPopulatedListener);
            }
        });
        return null;
    }

    @Override // Pl.N1vNRFSd
    public Intent getIntent(String url, Context context, CJRHomePageItem item) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        return new Intent();
    }

    @Override // Pl.N1vNRFSd
    public String getPgToken(CJRPGTokenList cJRPGTokenList) {
        return O0DWnU.osx7Pl0E(cJRPGTokenList);
    }

    @Override // Pl.N1vNRFSd
    public boolean getPicassoIsInMemory() {
        return false;
    }

    @Override // Pl.N1vNRFSd
    public View getPostTxnCashBackView(FragmentActivity context, Integer num, String verticalId, int i10, String str, String transactionType, List list, SFWidget sFWidget) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(transactionType, "transactionType");
        p411nc.Gyx10a gyx10aEszJ2B0a = net.one97.paytm.deeplink.RFQ3AA8.ivfTYNl() ? p411nc.JQAVH.eszJ2B0a() : null;
        if (gyx10aEszJ2B0a != null) {
            if (gyx10aEszJ2B0a.rpQQ1bZ(num == null ? 0 : num.intValue(), i10) && (context instanceof AppCompatActivity)) {
                AppCompatActivity appCompatActivity = (AppCompatActivity) context;
                View viewFindViewById = appCompatActivity.getWindow().getDecorView().findViewById(R.id.content);
                if (viewFindViewById == null) {
                    viewFindViewById = null;
                }
                if (viewFindViewById instanceof ViewGroup) {
                    gyx10aEszJ2B0a.unpHX(appCompatActivity);
                    nc.O5Z56VT6.MY3jR mY3jR = new nc.O5Z56VT6.MY3jR();
                    mY3jR.zDWsfFRp(str);
                    mY3jR.oZ7qYn(verticalId);
                    mY3jR.aXYSYCVY(String.valueOf(i10));
                    mY3jR.osx7Pl0E(transactionType);
                    if (list != null && !list.isEmpty()) {
                        String transactionNumber = ((CJROrderSummaryPayment) list.get(0)).getTransactionNumber();
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            CJROrderSummaryPayment cJROrderSummaryPayment = (CJROrderSummaryPayment) it2.next();
                            if (StringsKt.equals(cJROrderSummaryPayment.getPaymentMethod(), "upi", true)) {
                                mY3jR.dUI84(cJROrderSummaryPayment.getBankTransactionId());
                            } else if (StringsKt.equals(cJROrderSummaryPayment.getPaymentMethod(), "paytm cash", true) || StringsKt.equals(cJROrderSummaryPayment.getPaymentBank(), "wallet", true)) {
                                mY3jR.rjljd6i(cJROrderSummaryPayment.getBankTransactionId());
                            }
                        }
                        mY3jR.ivfTYNl(transactionNumber);
                    }
                    gyx10aEszJ2B0a.k85yoboL(mY3jR.eszJ2B0a(), new AAnYcst(sFWidget));
                }
            }
        }
        return null;
    }

    @Override // Pl.N1vNRFSd
    public CJRHomePageV2 getRechargeHomePageTabs() {
        CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = CJRJarvisApplication.INSTANCE.aXYSYCVY();
        Intrinsics.checkNotNull(cJRJarvisApplicationAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.app.CJRJarvisApplication");
        return cJRJarvisApplicationAXYSYCVY.getRechargeHomePageTabs();
    }

    @Override // Pl.N1vNRFSd
    public String getResourceId(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return O0DWnU.dUI84(context);
    }

    @Override // Pl.N1vNRFSd
    public String getRistJsonData() {
        String strELbhX59K = RiskInformationController.aXYSYCVY().eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(strELbhX59K, "getJsonOfRiskExtendedInfo(...)");
        return strELbhX59K;
    }

    @Override // Pl.N1vNRFSd
    public String getSSOToken(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return O0DWnU.oZ7qYn(context);
    }

    @Override // Pl.N1vNRFSd
    public String getStoreFrontAdApiBody(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strJAM6dcNA = UvR31Td.jAM6dcNA(context, "", "Recharge");
        Intrinsics.checkNotNullExpressionValue(strJAM6dcNA, "postRequestBodyForV2(...)");
        return strJAM6dcNA;
    }

    @Override // Pl.N1vNRFSd
    public void getUpdatedCstOrderIssueIntent(Activity activity, Bundle bundle, DuA2vx duA2vx) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (activity != null) {
            if (duA2vx != null) {
                duA2vx.show();
            }
            net.one97.paytm.deeplink.AAnYcst.q1ORKN(activity, bundle, duA2vx);
        } else if (duA2vx != null) {
            duA2vx.dismiss();
        }
    }

    @Override // Pl.N1vNRFSd
    public String getWalletSSOToken(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return O0DWnU.rjljd6i(context);
    }

    @Override // Pl.N1vNRFSd
    public long getWalletTokenExpireTime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return O0DWnU.q1ORKN(context);
    }

    @Override // Pl.N1vNRFSd
    public ContextWrapper getWrapedContextWithRestring(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ContextThemeWrapper contextThemeWrapperOsx7Pl0E = p563se.W7Cnq5.osx7Pl0E(context);
        Intrinsics.checkNotNullExpressionValue(contextThemeWrapperOsx7Pl0E, "wrapContext(...)");
        return contextThemeWrapperOsx7Pl0E;
    }

    @Override // Pl.N1vNRFSd
    public void handleError(Activity activity, Exception exc, String str, Bundle bundle, boolean z10) {
        if (activity == null || exc == null) {
            return;
        }
        UvR31Td.uTIfLNK0(activity, exc, str, bundle, z10);
    }

    @Override // Pl.N1vNRFSd
    public void initializeNativeSdkHelper(Activity context, NativeSDKListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        NativeSDKHelper nativeSDKHelper = new NativeSDKHelper(context);
        this.eszJ2B0a = nativeSDKHelper;
        nativeSDKHelper.setSDKListener(listener);
    }

    @Override // Pl.N1vNRFSd
    public void initiateTransaction(Intent intent, int i10) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra("peek_height", i10);
        NativeSDKHelper nativeSDKHelper = this.eszJ2B0a;
        if (nativeSDKHelper != null) {
            NativeSDKHelper.initializeSDK$default(nativeSDKHelper, false, null, intent, null, null, null, false, null, 224, null);
        }
    }

    @Override // Pl.N1vNRFSd
    public boolean isBuildTypeStaging() {
        return Lp.RFQ3AA8.eLbhX59K();
    }

    public void ivfTYNl(Context context, CJRRechargePayment cJRRechargePayment, net.one97.paytm.recharge.common.utils.IMpOqqn cjrRechargeProceedHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cjrRechargeProceedHelper, "cjrRechargeProceedHelper");
        O0DWnU.aXYSYCVY(context, cJRRechargePayment, cjrRechargeProceedHelper);
    }

    @Override // Pl.N1vNRFSd
    public void launchDeelink(Context context, String url, CJRHomePageItem searchItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(searchItem, "searchItem");
        Bundle bundle = new Bundle();
        bundle.putSerializable("recharge_home_page_item", searchItem);
        net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, context, url, bundle, null, 8, null);
    }

    @Override // Pl.N1vNRFSd
    public void loadPage(Context context, String str, IJRDataModel dataModel, String str2, int i10, ArrayList arrayList, boolean z10, String str3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        net.one97.paytm.utils.H8UuVVi.rJCQt16(context, str, dataModel, str2, i10, arrayList, z10, str3, null);
    }

    @Override // Pl.N1vNRFSd
    public void openDetailPage(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        HUwff.rjljd6i(url);
    }

    @Override // Pl.N1vNRFSd
    public void openHoHoPaymentSuccessActivity(Activity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // Pl.N1vNRFSd
    public void openIFSCCodeActivity(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof Activity) {
            Intent intent = new Intent(context, (Class<?>) AJRConfirmIFSCActivity.class);
            intent.putExtra(p497q7.SFMiYa.SHOW_IFSC_NEW_DESIGN, true);
            ((Activity) context).startActivityForResult(intent, i10);
        }
    }

    @Override // Pl.N1vNRFSd
    public void openPromoSelectionScreen(Context context, String str, double d10, String promoSearchApiResponse, String reqUrl, VerifyPromoCallbackListener listener, OnPromoActivityDestroyListener destroyListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(promoSearchApiResponse, "promoSearchApiResponse");
        Intrinsics.checkNotNullParameter(reqUrl, "reqUrl");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(destroyListener, "destroyListener");
        PromoHelper.Configuration server = new PromoHelper.Configuration().setServer(p480pl.MY3jR.mTWLV() ? Server.STAGING : Server.PRODUCTION);
        String str2 = str == null ? "" : str;
        String strOZ7qYn = O0DWnU.oZ7qYn(context);
        Intrinsics.checkNotNullExpressionValue(strOZ7qYn, "getSSOToken(...)");
        NativeSdkPromoHelper nativeSdkPromoHelper = new NativeSdkPromoHelper(str2, strOZ7qYn, "recharge", server, false, 16, null);
        if (TextUtils.isEmpty(promoSearchApiResponse)) {
            HashMap map = new HashMap();
            String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(context);
            map.put("sso_token", strZDWsfFRp != null ? strZDWsfFRp : "");
            nativeSdkPromoHelper.startPromoSearchActivityWithoutData(context, Double.valueOf(d10), new Request(0, reqUrl, map, null, null), listener);
        } else {
            nativeSdkPromoHelper.startPromoSearchActivity(context, Double.valueOf(d10), promoSearchApiResponse, listener);
        }
        nativeSdkPromoHelper.setOnPromoActivityDestroyListener(destroyListener);
    }

    public CJRCategoryData osx7Pl0E() {
        return null;
    }

    @Override // Pl.N1vNRFSd
    public String postRequestBodyForV2(Context context, String prevPage, String currentPage) {
        Intrinsics.checkNotNullParameter(prevPage, "prevPage");
        Intrinsics.checkNotNullParameter(currentPage, "currentPage");
        return UvR31Td.jAM6dcNA(context, prevPage, currentPage);
    }

    @Override // Pl.N1vNRFSd
    public boolean reportError(Context context, NetworkCustomError error, String mailId) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(mailId, "mailId");
        return UvR31Td.rtsRj(context, error, mailId);
    }

    @Override // Pl.N1vNRFSd
    public void sendEventToPaytmAnalytics(final p451om.AAnYcst error, Context context) {
        String value;
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(context, "context");
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        p451om.XbU7b xbU7bYxejkub = error.yxejkub();
        if (xbU7bYxejkub == null || (value = xbU7bYxejkub.getValue()) == null) {
            value = "rechargeAndUtilities";
        }
        n1vNRFSd.vBYu1(value);
        String strOsx7Pl0E = error.osx7Pl0E();
        n1vNRFSd.iqeJCB(strOsx7Pl0E != null ? Integer.parseInt(strOsx7Pl0E) : 0);
        n1vNRFSd.pfHToxF(error.dUI84());
        n1vNRFSd.hykDcAq(error.uTIfLNK0());
        n1vNRFSd.ksKCnVS(String.valueOf(error.uYRSwDm()));
        n1vNRFSd.qTUhfZ(error.q1ORKN());
        n1vNRFSd.iQPti(error.ivfTYNl());
        n1vNRFSd.k3b39g5(error.zPJpxWz());
        Qa.NUIvmoc.aXYSYCVY(new Qa.JmXmcSi() { // from class: net.one97.paytm.recharge.ItX6BnZf
            @Override // Qa.JmXmcSi
            public final void eszJ2B0a(Qa.O5Z56VT6 o5z56vt6) {
                EY5bX.oZ7qYn(error, o5z56vt6);
            }
        }).oZ7qYn(p014ab.MY3jR.zDWsfFRp()).zDWsfFRp(Pa.AAnYcst.zDWsfFRp()).eszJ2B0a(new RFQ3AA8(n1vNRFSd, context));
    }

    @Override // Pl.N1vNRFSd
    public void setFrequentOrderList(CJRFrequentOrderList frequentOrderList) {
        Intrinsics.checkNotNullParameter(frequentOrderList, "frequentOrderList");
        CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = CJRJarvisApplication.INSTANCE.aXYSYCVY();
        Intrinsics.checkNotNull(cJRJarvisApplicationAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.app.CJRJarvisApplication");
        cJRJarvisApplicationAXYSYCVY.setFrequentOrderList(frequentOrderList);
    }

    @Override // Pl.N1vNRFSd
    public void setRechargeHomePageTabs(CJRHomePageV2 rechargeHomePageTabs) {
        Intrinsics.checkNotNullParameter(rechargeHomePageTabs, "rechargeHomePageTabs");
        CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = CJRJarvisApplication.INSTANCE.aXYSYCVY();
        Intrinsics.checkNotNull(cJRJarvisApplicationAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.app.CJRJarvisApplication");
        cJRJarvisApplicationAXYSYCVY.setRechargeHomePageTabs(rechargeHomePageTabs);
    }

    @Override // Pl.N1vNRFSd
    public void setRiskExtendedInfo(Context context, String str, String str2, boolean z10, String str3) {
        Intrinsics.checkNotNullParameter(context, "context");
        RiskInformationController.aXYSYCVY().oZ7qYn(context, str, str2, z10, str3, p497q7.LNd998w.mK94T(context), p497q7.LNd998w.gA0EO(context));
    }

    @Override // Pl.N1vNRFSd
    public void setupBottomTabs(final Context context, LinearLayout bottomTabsLinearLayout, View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bottomTabsLinearLayout, "bottomTabsLinearLayout");
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            net.one97.paytm.utils.PGzD6265.oyaOvpOs(context, bottomTabsLinearLayout, new View.OnClickListener() { // from class: net.one97.paytm.recharge.GMtmhHQ
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EY5bX.rjljd6i(context, view);
                }
            });
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            Ac.HicDZW.eLbhX59K("BottomNavigation at OrderSummary, results in Crash: " + message);
        }
    }

    @Override // Pl.N1vNRFSd
    public void showSessionTimeoutAlert(Activity activity, String str, Bundle bundle, NetworkCustomError networkCustomError) {
        UvR31Td.wtGiK9b(activity, str, bundle, networkCustomError, false, true);
    }

    @Override // Pl.N1vNRFSd
    public void signOut(Activity mSelectCardActivity, boolean z10, NetworkCustomError networkCustomError) {
        Intrinsics.checkNotNullParameter(mSelectCardActivity, "mSelectCardActivity");
        p227hc.LNd998w.oyaOvpOs(mSelectCardActivity, z10, networkCustomError);
    }

    @Override // Pl.N1vNRFSd
    public void startBCLLSuccessBookingActivity(Activity activity, Intent resultIntent, boolean z10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(resultIntent, "resultIntent");
        Bundle extras = resultIntent.getExtras();
        String string = extras != null ? extras.getString("order_id") : null;
        if (string == null || string.length() == 0) {
            return;
        }
        net.one97.paytm.deeplink.Gyx10a.MY3jR mY3jR = net.one97.paytm.deeplink.Gyx10a.eszJ2B0a;
        String strEszJ2B0a = N1vNRFSd.eLbhX59K.eszJ2B0a();
        Bundle extras2 = resultIntent.getExtras();
        net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(mY3jR, activity, "paytmmp://citybus?url=" + strEszJ2B0a + (extras2 != null ? extras2.getString("order_id") : null), null, null, 8, null);
    }

    @Override // Pl.N1vNRFSd
    public void startHelpAndSupport(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        p745yi.MY3jR.aXYSYCVY(context, "paytmmp://contactus");
    }

    @Override // Pl.N1vNRFSd
    public void updateRecentHistory() {
        net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().uTIfLNK0();
    }

    @Override // Pl.N1vNRFSd
    public void updateStoreFrontResponseData(Activity activity, RecyclerView.GU39Hcg adapter, p298jm.N1vNRFSd dataPopulatedListener, CJRHomePageV2 newResponse) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(dataPopulatedListener, "dataPopulatedListener");
        Intrinsics.checkNotNullParameter(newResponse, "newResponse");
    }

    @Override // Pl.N1vNRFSd
    public void updateTransactionData(double d10, String mid, String str, String str2, String str3, int i10, CJRRechargeCart pRechargeCart) {
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(pRechargeCart, "pRechargeCart");
        NativeSDKHelper nativeSDKHelper = this.eszJ2B0a;
        if (nativeSDKHelper != null) {
            JSONObject jSONObjectDUI84 = net.one97.paytm.recharge.common.utils.ItX6BnZf.eszJ2B0a.dUI84();
            if (jSONObjectDUI84 == null) {
                jSONObjectDUI84 = new JSONObject();
            }
            nativeSDKHelper.updateConvFeeHelper(jSONObjectDUI84, pRechargeCart);
        }
    }

    public void zDWsfFRp() {
        if (Pl.XbU7b.eszJ2B0a.zDWsfFRp().isGTMContainerInitialized()) {
            CJRRechargeUtilities.INSTANCE.getGtmContainerInitializationObservable().onNext(Boolean.TRUE);
        }
    }

    @Override // Pl.N1vNRFSd
    public void showSessionTimeoutAlert(Activity activity, String str, Bundle bundle, NetworkCustomError networkCustomError, boolean z10) {
        UvR31Td.nyeBEo(activity, str, bundle, networkCustomError, z10);
    }

    @Override // Pl.N1vNRFSd
    public void showSessionTimeoutAlert(Activity activity, String str, Bundle bundle, NetworkCustomError networkCustomError, boolean z10, boolean z11) {
        UvR31Td.wtGiK9b(activity, str, bundle, networkCustomError, z10, z11);
    }

    @Override // Pl.N1vNRFSd
    public void showSessionTimeoutAlert(Activity activity, Fragment fragment, String str, Bundle bundle, NetworkCustomError networkCustomError, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        UvR31Td.eImdmIyv(activity, fragment, str, bundle, networkCustomError, z10, z11);
    }

    @Override // Pl.N1vNRFSd
    public void showSessionTimeoutAlert(Activity activity, Fragment fragment, String str, Bundle bundle, NetworkCustomError networkCustomError, boolean z10, boolean z11, int i10) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        UvR31Td.mK94T(activity, fragment, str, bundle, networkCustomError, z10, z11, i10);
    }

    @Override // Pl.N1vNRFSd
    public void showSessionTimeoutAlert(Activity activity, String str, Bundle bundle, NetworkCustomError networkCustomError, boolean z10, boolean z11, int i10) {
        UvR31Td.jdF33N(activity, str, bundle, networkCustomError, z10, z11, i10);
    }
}
