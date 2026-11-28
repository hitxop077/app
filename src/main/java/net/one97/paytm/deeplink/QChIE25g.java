package net.one97.paytm.deeplink;

import Oa.zP.COsHXoE;
import Z1.RXa.UMYqOM;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.paytmbank.bankCommon.activity.PBWebViewActivity;
import com.paytmbank.kych5.utils.KycH5FlowUtil;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.utils.DeeplinkManager;
import com.paytmbank.upgradeKyc.activity.KYCConstants;
import com.paytmbank.upgradeKyc.activity.KYCNavigationActivity;
import com.paytmbank.upgradeKyc.activity.KycAppointmentOrderSummary;
import com.paytmbank.upgradeKyc.helper.UpgradeKycGTMHelper;
import com.paytmbank.upgradeKyc.manager.KycStatusManager;
import com.paytmbank.walletnew.utils.KYCInfoListener;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class QChIE25g {
    public static final QChIE25g eszJ2B0a = new QChIE25g();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $infoType;
        final /* synthetic */ KYCInfoListener $kycInfoListener;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(KYCInfoListener kYCInfoListener, Context context, int i10, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$kycInfoListener = kYCInfoListener;
            this.$context = context;
            this.$infoType = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$kycInfoListener, this.$context, this.$infoType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            KYCInfoListener kYCInfoListener;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                KYCInfoListener kYCInfoListener2 = this.$kycInfoListener;
                if (kYCInfoListener2 != null) {
                    KycStatusManager companion = KycStatusManager.INSTANCE.getInstance();
                    Context context = this.$context;
                    int i11 = this.$infoType;
                    this.L$0 = kYCInfoListener2;
                    this.label = 1;
                    Object kycStatus = companion.getKycStatus(context, i11, this);
                    if (kycStatus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    kYCInfoListener = kYCInfoListener2;
                    obj = kycStatus;
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kYCInfoListener = (KYCInfoListener) this.L$0;
            ResultKt.throwOnFailure(obj);
            kYCInfoListener.getIsKycExpired((Integer) obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final String aXYSYCVY(Uri uri) {
        if (uri == null) {
            return null;
        }
        return uri.getQueryParameter("callbackDl");
    }

    public final boolean dUI84(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (deepLinkData.getMDeepLinkUri() != null) {
            Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
            if (!TextUtils.isEmpty(mDeepLinkUri != null ? mDeepLinkUri.getQueryParameter("verifierId") : null)) {
                return false;
            }
        }
        return eszJ2B0a(deepLinkData);
    }

    public final String eLbhX59K(String str) {
        Uri uri = Uri.parse(StringsKt.replace$default(str, Typography.dollar, Typography.amp, false, 4, (Object) null));
        if (uri == null) {
            return null;
        }
        return aXYSYCVY(uri);
    }

    public final Class ivfTYNl(boolean z10) {
        return KYCNavigationActivity.class;
    }

    public final boolean oZ7qYn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.utils.CPitRVD.MY3jR mY3jR = net.one97.paytm.utils.CPitRVD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext).qLLw0g(p497q7.SFMiYa.USERINFO_MIN_KYC, false, true);
    }

    public final void qLLw0g(Intent intent, Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(context, "context");
        intent.setClass(context, KYCNavigationActivity.class);
        intent.putExtra(KYCConstants.EXTRA_PAGE_CALLED_FOR, 7);
        if (deepLinkData != null) {
            intent.putExtra(KYCConstants.EXTRA_DEEPLINK_DATA, deepLinkData);
        }
    }

    public final void rjljd6i(DeeplinkManager.DeeplinkData deeplinkData, Context context) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(deeplinkData, "deeplinkData");
        if (TextUtils.isEmpty(deeplinkData.getActionType()) || TextUtils.isEmpty(deeplinkData.getAction()) || context == null) {
            return;
        }
        String actionType = deeplinkData.getActionType();
        if (actionType != null) {
            lowerCase = actionType.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (Intrinsics.areEqual(lowerCase, "webpage")) {
            PBWebViewActivity.INSTANCE.launchWebPage(context, deeplinkData.getAction(), context.getString(R.string.paytm_payments_bank));
            return;
        }
        if (Intrinsics.areEqual(lowerCase, "h5")) {
            UjGBKKw ujGBKKwQLLw0g = UjGBKKw.qLLw0g();
            CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = CJRJarvisApplication.INSTANCE.aXYSYCVY();
            Intrinsics.checkNotNull(cJRJarvisApplicationAXYSYCVY, "null cannot be cast to non-null type android.app.Application");
            ujGBKKwQLLw0g.oyaOvpOs(cJRJarvisApplicationAXYSYCVY);
            KycH5FlowUtil.INSTANCE.loadH5Url(context, deeplinkData.getAction());
        }
    }

    public final void zDWsfFRp(Context context, int i10, KYCInfoListener kYCInfoListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new MY3jR(kYCInfoListener, context, i10, null), 3, null);
    }

    public final void zPJpxWz(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) ivfTYNl(false));
        intent.putExtra("is_from_onboarding_flow", true);
        intent.putExtra("flowType", "onboarding");
        intent.putExtra(KYCConstants.EXTRA_PAGE_CALLED_FOR, 0);
        activity.startActivityForResult(intent, 2002);
    }

    public final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return StringsKt.equals$default(deepLinkData.getUrlType(), PaymentBankConstants.FEATURE_UPGRADE_KYC, false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "upgrade_wallet", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), vCeOCsg.aKXtqVAwnTz, false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "min_kyc", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "nearby", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "add_aadhaar", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "video_kyc", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "bank_profile", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "kyc_module", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "common_kyc", false, 2, null);
    }

    public final JmXmcSi osx7Pl0E(Context context, DeepLinkData deepLinkData) {
        JmXmcSi.AAnYcst aAnYcst;
        String str;
        String mDeepLinkUrl;
        String queryParameter;
        String mDeepLinkUrl2;
        UpgradeKycGTMHelper companion;
        String string;
        DeeplinkManager.DeeplinkData deeplinkDataIsDeeplinkValid;
        Intrinsics.checkNotNullParameter(context, UMYqOM.kdmJUQl);
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (!(context instanceof Activity)) {
            return new JmXmcSi.MY3jR("context is not activity");
        }
        String mDeepLinkUrl3 = deepLinkData.getMDeepLinkUrl();
        if (mDeepLinkUrl3 != null && !StringsKt.isBlank(mDeepLinkUrl3) && (mDeepLinkUrl2 = deepLinkData.getMDeepLinkUrl()) != null && (companion = UpgradeKycGTMHelper.INSTANCE.getInstance()) != null && (string = companion.getString("kyc_bypass_deeplink")) != null && (deeplinkDataIsDeeplinkValid = DeeplinkManager.INSTANCE.isDeeplinkValid(mDeepLinkUrl2, string)) != null) {
            eszJ2B0a.rjljd6i(deeplinkDataIsDeeplinkValid, context);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals$default(deepLinkData.getUrlType(), "kyc_module", false, 2, null)) {
            if (StringsKt.equals$default(deepLinkData.getMFeatureType(), "ca-update", false, 2, null)) {
                UjGBKKw ujGBKKwQLLw0g = UjGBKKw.qLLw0g();
                CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = CJRJarvisApplication.INSTANCE.aXYSYCVY();
                Intrinsics.checkNotNull(cJRJarvisApplicationAXYSYCVY, "null cannot be cast to non-null type android.app.Application");
                ujGBKKwQLLw0g.oyaOvpOs(cJRJarvisApplicationAXYSYCVY);
                KycH5FlowUtil.INSTANCE.loadCurrentAddressDeeplink(context);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (StringsKt.equals$default(deepLinkData.getMFeatureType(), "kyc_deficiency_ovd", false, 2, null)) {
                UjGBKKw ujGBKKwQLLw0g2 = UjGBKKw.qLLw0g();
                CJRJarvisApplication cJRJarvisApplicationAXYSYCVY2 = CJRJarvisApplication.INSTANCE.aXYSYCVY();
                Intrinsics.checkNotNull(cJRJarvisApplicationAXYSYCVY2, "null cannot be cast to non-null type android.app.Application");
                ujGBKKwQLLw0g2.oyaOvpOs(cJRJarvisApplicationAXYSYCVY2);
                KycH5FlowUtil.INSTANCE.loadOvdDeficiencyPage(context);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (StringsKt.equals$default(deepLinkData.getMFeatureType(), "fraud_redressal", false, 2, null)) {
                UjGBKKw ujGBKKwQLLw0g3 = UjGBKKw.qLLw0g();
                CJRJarvisApplication cJRJarvisApplicationAXYSYCVY3 = CJRJarvisApplication.INSTANCE.aXYSYCVY();
                Intrinsics.checkNotNull(cJRJarvisApplicationAXYSYCVY3, "null cannot be cast to non-null type android.app.Application");
                ujGBKKwQLLw0g3.oyaOvpOs(cJRJarvisApplicationAXYSYCVY3);
                KycH5FlowUtil.INSTANCE.loadFraudRedressalDeeplink(context, deepLinkData);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (StringsKt.equals$default(deepLinkData.getMFeatureType(), "qr_generator", false, 2, null)) {
                UjGBKKw ujGBKKwQLLw0g4 = UjGBKKw.qLLw0g();
                CJRJarvisApplication cJRJarvisApplicationAXYSYCVY4 = CJRJarvisApplication.INSTANCE.aXYSYCVY();
                Intrinsics.checkNotNull(cJRJarvisApplicationAXYSYCVY4, "null cannot be cast to non-null type android.app.Application");
                ujGBKKwQLLw0g4.oyaOvpOs(cJRJarvisApplicationAXYSYCVY4);
                KycH5FlowUtil.INSTANCE.loadQrCodeDeeplink(context);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (StringsKt.equals$default(deepLinkData.getMFeatureType(), "minor_guardian_consent", false, 2, null)) {
                UjGBKKw ujGBKKwQLLw0g5 = UjGBKKw.qLLw0g();
                CJRJarvisApplication cJRJarvisApplicationAXYSYCVY5 = CJRJarvisApplication.INSTANCE.aXYSYCVY();
                Intrinsics.checkNotNull(cJRJarvisApplicationAXYSYCVY5, "null cannot be cast to non-null type android.app.Application");
                ujGBKKwQLLw0g5.oyaOvpOs(cJRJarvisApplicationAXYSYCVY5);
                Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
                if (mDeepLinkUri == null || (queryParameter = mDeepLinkUri.getQueryParameter(p524r4.HicDZW.KEY_PHONE)) == null) {
                    queryParameter = "";
                }
                KycH5FlowUtil.INSTANCE.loadMinorKycDeeplink(context, queryParameter);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (StringsKt.equals$default(deepLinkData.getMFeatureType(), "addmoney", false, 2, null)) {
                UjGBKKw ujGBKKwQLLw0g6 = UjGBKKw.qLLw0g();
                CJRJarvisApplication cJRJarvisApplicationAXYSYCVY6 = CJRJarvisApplication.INSTANCE.aXYSYCVY();
                Intrinsics.checkNotNull(cJRJarvisApplicationAXYSYCVY6, "null cannot be cast to non-null type android.app.Application");
                ujGBKKwQLLw0g6.oyaOvpOs(cJRJarvisApplicationAXYSYCVY6);
                KycH5FlowUtil.INSTANCE.loadaddMoneyPage(context);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (StringsKt.equals$default(deepLinkData.getMFeatureType(), "openCKYC", false, 2, null)) {
                UjGBKKw ujGBKKwQLLw0g7 = UjGBKKw.qLLw0g();
                CJRJarvisApplication cJRJarvisApplicationAXYSYCVY7 = CJRJarvisApplication.INSTANCE.aXYSYCVY();
                Intrinsics.checkNotNull(cJRJarvisApplicationAXYSYCVY7, "null cannot be cast to non-null type android.app.Application");
                ujGBKKwQLLw0g7.oyaOvpOs(cJRJarvisApplicationAXYSYCVY7);
                KycH5FlowUtil.INSTANCE.loadCkycPage(context);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (StringsKt.equals$default(deepLinkData.getMFeatureType(), "ckycSelfieFlow", false, 2, null)) {
                UjGBKKw ujGBKKwQLLw0g8 = UjGBKKw.qLLw0g();
                CJRJarvisApplication cJRJarvisApplicationAXYSYCVY8 = CJRJarvisApplication.INSTANCE.aXYSYCVY();
                Intrinsics.checkNotNull(cJRJarvisApplicationAXYSYCVY8, "null cannot be cast to non-null type android.app.Application");
                ujGBKKwQLLw0g8.oyaOvpOs(cJRJarvisApplicationAXYSYCVY8);
                KycH5FlowUtil.INSTANCE.loadCkycSubFlowPage(context, deepLinkData);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
        }
        Intent intent = new Intent();
        new JmXmcSi.MY3jR("Intent not identified");
        if ((StringsKt.equals$default(deepLinkData.getUrlType(), "kyc_module", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "common_kyc", false, 2, null)) && (StringsKt.equals$default(deepLinkData.getMFeatureType(), "common", false, 2, null) || StringsKt.equals$default(deepLinkData.getMFeatureType(), "common_mini", false, 2, null))) {
            intent.setClass(context, KYCNavigationActivity.class);
            intent.putExtra(KYCConstants.EXTRA_PAGE_CALLED_FOR, 1);
            intent.putExtra(KYCConstants.EXTRA_DEEPLINK_DATA, deepLinkData);
            aAnYcst = JmXmcSi.AAnYcst.eszJ2B0a;
        } else if (StringsKt.equals$default(deepLinkData.getUrlType(), "upgrade_wallet", false, 2, null)) {
            intent.setClass(context, KYCNavigationActivity.class);
            intent.putExtra(KYCConstants.EXTRA_PAGE_CALLED_FOR, 8);
            aAnYcst = JmXmcSi.AAnYcst.eszJ2B0a;
        } else if (StringsKt.equals$default(deepLinkData.getUrlType(), "add_pan", false, 2, null)) {
            intent.putExtra(p497q7.SFMiYa.KYC_DEEPLINK_PAN, true);
            intent.putExtra(KYCConstants.EXTRA_PAGE_CALLED_FOR, 4);
            intent.setClass(context, KYCNavigationActivity.class);
            aAnYcst = JmXmcSi.AAnYcst.eszJ2B0a;
        } else {
            boolean zEquals$default = StringsKt.equals$default(deepLinkData.getUrlType(), "min_kyc", false, 2, null);
            String str2 = COsHXoE.XLwvXTPLNHog;
            if (zEquals$default) {
                intent.setClass(context, ivfTYNl(false));
                intent.putExtra(KYCConstants.EXTRA_PAGE_CALLED_FOR, 0);
                JmXmcSi.AAnYcst aAnYcst2 = JmXmcSi.AAnYcst.eszJ2B0a;
                if (deepLinkData.getMFeatureType() == null || !StringsKt.equals$default(deepLinkData.getMFeatureType(), "popup", false, 2, null)) {
                    str = "minKyc_others";
                } else {
                    intent.setClass(context, ivfTYNl(true));
                    str = "wallet";
                }
                if (deepLinkData.getMDeepLinkUrl() != null && (mDeepLinkUrl = deepLinkData.getMDeepLinkUrl()) != null && StringsKt.contains$default((CharSequence) mDeepLinkUrl, (CharSequence) "callbackDl", false, 2, (Object) null)) {
                    CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
                    String mDeepLinkUrl4 = deepLinkData.getMDeepLinkUrl();
                    cJRHomePageItem.setCallBackUrl(mDeepLinkUrl4 != null ? eszJ2B0a.eLbhX59K(mDeepLinkUrl4) : null);
                    intent.putExtra("extra_home_data", cJRHomePageItem);
                }
                if (deepLinkData.getMFeatureType() != null && StringsKt.equals$default(deepLinkData.getMFeatureType(), "onboarding", false, 2, null)) {
                    if (!oZ7qYn(context)) {
                        zPJpxWz((Activity) context);
                    }
                    return aAnYcst2;
                }
                Intrinsics.checkNotNull(intent.putExtra(str2, str));
                aAnYcst = aAnYcst2;
            } else if (StringsKt.equals$default(deepLinkData.getUrlType(), "nearby", false, 2, null)) {
                intent.setClass(context, KYCNavigationActivity.class);
                intent.putExtra(KYCConstants.EXTRA_PAGE_CALLED_FOR, 2);
                if (deepLinkData.getMFeatureType() != null && StringsKt.equals$default(deepLinkData.getMFeatureType(), "FASTag", false, 2, null)) {
                    intent.putExtra(str2, "fasTag");
                }
                aAnYcst = JmXmcSi.AAnYcst.eszJ2B0a;
            } else if (StringsKt.equals$default(deepLinkData.getUrlType(), PaymentBankConstants.FEATURE_UPGRADE_KYC, false, 2, null) && StringsKt.equals$default(deepLinkData.getMFeatureType(), "aotp", false, 2, null)) {
                intent.setClass(context, KYCNavigationActivity.class);
                intent.putExtra(KYCConstants.EXTRA_PAGE_CALLED_FOR, 5);
                aAnYcst = JmXmcSi.AAnYcst.eszJ2B0a;
            } else if (StringsKt.equals$default(deepLinkData.getUrlType(), "video_kyc", false, 2, null) && deepLinkData.getMFeatureType() != null) {
                intent.putExtra(str2, deepLinkData.getMFeatureType());
                intent.setClass(context, KYCNavigationActivity.class);
                intent.putExtra(KYCConstants.EXTRA_PAGE_CALLED_FOR, 5);
                if (Intrinsics.areEqual(deepLinkData.getMFeatureType(), "proceed_video_kyc_internal")) {
                    intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
                }
                aAnYcst = JmXmcSi.AAnYcst.eszJ2B0a;
            } else if (StringsKt.equals$default(deepLinkData.getMFeatureType(), "home_visit_orderlist", false, 2, null)) {
                intent.setClass(context, KycAppointmentOrderSummary.class);
                if (deepLinkData.getMDeepLinkUri() != null) {
                    Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
                    if ((mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter("order_id") : null) != null) {
                        Uri mDeepLinkUri3 = deepLinkData.getMDeepLinkUri();
                        intent.putExtra("orderid", mDeepLinkUri3 != null ? mDeepLinkUri3.getQueryParameter("order_id") : null);
                    }
                }
                aAnYcst = JmXmcSi.AAnYcst.eszJ2B0a;
            } else {
                qLLw0g(intent, context, null);
                aAnYcst = JmXmcSi.AAnYcst.eszJ2B0a;
            }
        }
        ((Activity) context).startActivity(intent);
        return aAnYcst;
    }
}
