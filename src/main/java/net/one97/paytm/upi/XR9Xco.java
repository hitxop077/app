package net.one97.paytm.upi;

import Mj.UpiBankPspDetail;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.paytm.network.CJRCommonNetworkCall;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageItemCTA;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.moneytransfer.collect.view.activity.PaymentReqActivity;
import net.one97.paytm.moneytransfer.eas.view.activity.MTLinkAccountActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;
import net.one97.paytm.pluginupi.accountlinking.multibank.SignUpAddBankActivity;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.ECK8f;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.helper.model.BankLinkingMetaData;
import net.one97.paytm.upi.onboarding.registration.view.UPISettingsActivity;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;
import net.one97.paytm.upi.transaction.referral.UpiReferralActivity;
import net.one97.paytm.utils.UvR31Td;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class XR9Xco {
    public static final XR9Xco eszJ2B0a = new XR9Xco();
    public static String aXYSYCVY = SDKConstants.GA_UPI_ONBOARDING;
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ MY3jR eszJ2B0a;

        public AAnYcst(MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            UpiBankPspDetail pspLinkedAccount;
            UpiProfileDetail upiProfileDetail;
            UpiProfileDetail upiProfileDetail2;
            if (sFMiYa instanceof UpiMultiPspProfileResponse) {
                UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) sFMiYa;
                if (!StringsKt.equals("success", upiMultiPspProfileResponse.getStatus(), true)) {
                    this.eszJ2B0a.onError();
                    return;
                }
                if (upiMultiPspProfileResponse.getUpiRespDetails() != null) {
                    UpiRespDetails upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails();
                    String vpa = null;
                    if (((upiRespDetails == null || (upiProfileDetail2 = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail2.getUpiVpaDetails()) != null) {
                        UpiRespDetails upiRespDetails2 = upiMultiPspProfileResponse.getUpiRespDetails();
                        UpiSinglePspBankAccount primaryInstrument = (upiRespDetails2 == null || (upiProfileDetail = upiRespDetails2.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getPrimaryInstrument();
                        if (primaryInstrument != null && (pspLinkedAccount = primaryInstrument.getPspLinkedAccount()) != null) {
                            vpa = pspLinkedAccount.getVpa();
                        }
                        String strValueOf = String.valueOf(vpa);
                        if (strValueOf.length() == 0) {
                            this.eszJ2B0a.onError();
                            return;
                        } else {
                            this.eszJ2B0a.onSuccess(strValueOf);
                            return;
                        }
                    }
                }
                this.eszJ2B0a.onError();
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.onError();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void onError();

        void onSuccess(String str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements MY3jR {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ Intent eszJ2B0a;

        public RFQ3AA8(Intent intent, Context context) {
            this.eszJ2B0a = intent;
            this.aXYSYCVY = context;
        }

        @Override // net.one97.paytm.upi.XR9Xco.MY3jR
        public void onError() {
            XR9Xco.eszJ2B0a.eTQUrp(this.aXYSYCVY, this.eszJ2B0a);
        }

        @Override // net.one97.paytm.upi.XR9Xco.MY3jR
        public void onSuccess(String vpa) {
            Intrinsics.checkNotNullParameter(vpa, "vpa");
            this.eszJ2B0a.putExtra("vpa", vpa);
            XR9Xco.eszJ2B0a.eTQUrp(this.aXYSYCVY, this.eszJ2B0a);
        }
    }

    public static final Unit oZ7qYn(final Context context, JSONObject jSONObject, final DeepLinkData deepLinkData, final p023ak.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        new net.one97.paytm.pluginupi.mapperhome.repository.helper.GU39Hcg((Activity) context, jSONObject, new Function1() { // from class: net.one97.paytm.upi.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XR9Xco.rjljd6i(it2, deepLinkData, context, (JSONObject) obj);
            }
        }, it2.qLLw0g()).yxejkub();
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(p023ak.MY3jR mY3jR, DeepLinkData deepLinkData, Context context, JSONObject result) {
        Object objM429constructorimpl;
        CJRHomePageItemCTA cta;
        Intrinsics.checkNotNullParameter(result, "result");
        Objects.toString(mY3jR);
        if (result.getString("isSuccess").equals("true")) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(new JSONObject(result.getString("response")).getJSONObject("respDetails").getString("pspVpa"));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            String url = null;
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            String str = (String) objM429constructorimpl;
            Bundle mBundle = deepLinkData.getMBundle();
            Serializable serializable = mBundle != null ? mBundle.getSerializable("sf_item") : null;
            CJRHomePageItem cJRHomePageItem = serializable instanceof CJRHomePageItem ? (CJRHomePageItem) serializable : null;
            if (cJRHomePageItem != null && (cta = cJRHomePageItem.getCta()) != null) {
                url = cta.getUrl();
            }
            if (str != null) {
                net.one97.paytm.pluginupi.mapperhome.repository.helper.RFQ3AA8 rfq3aa8 = net.one97.paytm.pluginupi.mapperhome.repository.helper.RFQ3AA8.eszJ2B0a;
                rfq3aa8.rJCQt16((Activity) context, rfq3aa8.ivfTYNl(str), true, url);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(net.one97.paytm.pluginupi.common.utils.GMtmhHQ it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) {
            O0DWnU.eszJ2B0a("MAPPER_LOG", "Test[Failure] createCMIDForMapper => " + ((net.one97.paytm.pluginupi.common.network.N1vNRFSd) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) it2).eLbhX59K()).getmErrorCode());
        } else {
            if (!(it2 instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst)) {
                throw new NoWhenBranchMatchedException();
            }
            O0DWnU.eszJ2B0a("MAPPER_LOG", "Test[Success] createCMIDForMapper => " + ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) it2).eLbhX59K());
        }
        return Unit.INSTANCE;
    }

    public final void c1pvtY(Context context, DeepLinkData deepLinkData) {
        Uri uri = Uri.parse(deepLinkData.getMDeepLinkUrl());
        String queryParameter = uri.getQueryParameter("source");
        if (queryParameter == null) {
            queryParameter = "";
        }
        String mFeatureType = deepLinkData.getMFeatureType();
        if (mFeatureType == null) {
            mFeatureType = "";
        }
        String queryParameter2 = uri.getQueryParameter("flowName");
        String str = queryParameter2 != null ? queryParameter2 : "";
        boolean zEquals = TextUtils.isEmpty(uri.getQueryParameter("isDeviceBinded")) ? true : StringsKt.equals(uri.getQueryParameter("isDeviceBinded"), "true", true);
        if (TextUtils.isEmpty(net.one97.paytm.utils.O0DWnU.oZ7qYn(context))) {
            Intent intent = new Intent(context, (Class<?>) AJRAuthActivity.class);
            Bundle mBundle = deepLinkData.getMBundle();
            intent.putExtra(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, mBundle != null ? mBundle.getBoolean(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN) : false);
            context.startActivity(intent);
            return;
        }
        if (!UpiUtilsKT.eszJ2B0a.ax4dV(context, queryParameter)) {
            Intent intent2 = new Intent(context, (Class<?>) SignUpAddBankActivity.class);
            intent2.putExtra("extra_screenName", queryParameter);
            intent2.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, str);
            if (!TextUtils.isEmpty(queryParameter)) {
                intent2.putExtra("source", queryParameter);
            }
            if (!zEquals) {
                intent2.putExtra("isDeviceBinded", zEquals);
            }
            if (TextUtils.isEmpty(mFeatureType)) {
                eTQUrp(context, intent2);
                return;
            } else {
                intent2.putExtra("featureType", mFeatureType);
                osx7Pl0E(context, false, new RFQ3AA8(intent2, context));
                return;
            }
        }
        String str2 = UpiGTMLoader.pv6OM().puVo4fuE() + "&flow_type=MBL";
        if (uri.getQuery() != null) {
            str2 = str2 + "&" + uri.getQuery();
        }
        p745yi.MY3jR.aXYSYCVY(context, str2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final net.one97.paytm.deeplink.JmXmcSi dUI84(Context context, final DeepLinkData deepLinkData) {
        boolean z10;
        String queryParameter;
        boolean z11;
        String queryParameter2;
        String path;
        CJRHomePageItemCTA cta;
        String str;
        final Context context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        deepLinkData.getMDeepLinkUrl();
        try {
            p688wj.O5Z56VT6 o5z56vt6 = p688wj.O5Z56VT6.eszJ2B0a;
            p688wj.HicDZW hicDZW = p688wj.HicDZW.LOCAL;
            p688wj.GU39Hcg gU39Hcg = p688wj.GU39Hcg.ImplicitEvent;
            p688wj.N1vNRFSd n1vNRFSd = p688wj.N1vNRFSd.SUCCESS;
            String mDeepLinkUrl = deepLinkData.getMDeepLinkUrl();
            String strOZ7qYn = net.one97.paytm.utils.O0DWnU.oZ7qYn(context2);
            boolean z12 = (strOZ7qYn == null || strOZ7qYn.length() == 0) ? false : true;
            Zj.GU39Hcg.MY3jR mY3jR = Zj.GU39Hcg.ivfTYNl;
            try {
                p688wj.Lx1jI lx1jI = new p688wj.Lx1jI("UPIDeeplinkHandler", "[Deeplink] " + mDeepLinkUrl + ", [tokenExist] " + z12 + ",availability [upiUser " + mY3jR.eszJ2B0a().rtsRj().eImdmIyv(context2) + ",  deviceBinding " + net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, "TPAP_UPI", null, null, false, 14, null).getSuccess() + ",  bankAccountAdded " + mY3jR.eszJ2B0a().rtsRj().mK94T(context2) + ",  upiProfileExist " + mY3jR.eszJ2B0a().rtsRj().nyeBEo(context2) + ",  mpinSet " + mY3jR.eszJ2B0a().rtsRj().eszJ2B0a(context2) + ", ");
                context2 = context;
                p688wj.O5Z56VT6.zDWsfFRp(o5z56vt6, context2, hicDZW, gU39Hcg, "UPIDeeplinkHandler", n1vNRFSd, lx1jI, null, 64, null);
            } catch (Exception unused) {
                context2 = context;
            }
        } catch (Exception unused2) {
        }
        byte[] bytes = null;
        url = null;
        String url = null;
        if (StringsKt.equals$default(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_UPI_PASSBOOK, false, 2, null)) {
            z10 = true;
            if (StringsKt.equals(deepLinkData.getMFeatureType(), "transactiondetail", true)) {
                UpiUtilsKT.eszJ2B0a.tV9jQB5(context2);
                return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
            }
        } else {
            z10 = true;
        }
        if (StringsKt.equals(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_UPI_PASSBOOK, z10)) {
            context2.startActivity(PaymentReqActivity.INSTANCE.aXYSYCVY(context2, deepLinkData));
            return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals$default(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_UPI_REFERRAL, false, 2, null)) {
            if (TextUtils.isEmpty(net.one97.paytm.utils.O0DWnU.oZ7qYn(context2))) {
                Intent intent = new Intent(context2, (Class<?>) AJRAuthActivity.class);
                Bundle mBundle = deepLinkData.getMBundle();
                intent.putExtra(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, mBundle != null ? mBundle.getBoolean(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN) : false);
                intent.putExtra("resultant activity", UpiReferralActivity.class.getName());
                context2.startActivity(intent);
            } else {
                Intent intent2 = new Intent(context2, (Class<?>) UpiReferralActivity.class);
                intent2.setFlags(268435456);
                context2.startActivity(intent2);
            }
            return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals$default(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_UPI_LANDING, false, 2, null)) {
            if (!TextUtils.isEmpty(net.one97.paytm.utils.O0DWnU.oZ7qYn(context2))) {
                if (!(context2 instanceof Activity)) {
                    return new net.one97.paytm.deeplink.JmXmcSi.MY3jR("Context failure");
                }
                net.one97.paytm.upi.onboarding.helper.MY3jR.eszJ2B0a.osx7Pl0E((Activity) context2);
                return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
            }
            Intent intent3 = new Intent(context2, (Class<?>) AJRAuthActivity.class);
            Bundle mBundle2 = deepLinkData.getMBundle();
            intent3.putExtra(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, mBundle2 != null ? mBundle2.getBoolean(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN) : false);
            intent3.putExtra("deeplink", deepLinkData.getMDeepLinkUrl());
            intent3.putExtra("resultant activity", UPISettingsActivity.class.getName());
            intent3.setFlags(268435456);
            context2.startActivity(intent3);
            return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (!StringsKt.equals$default(deepLinkData.getUrlType(), "upi", false, 2, null)) {
            if (StringsKt.equals$default(deepLinkData.getUrlType(), "pay", false, 2, null)) {
                qLLw0g(context, deepLinkData);
                return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
            }
            String mDeepLinkUrl2 = deepLinkData.getMDeepLinkUrl();
            if (mDeepLinkUrl2 != null && StringsKt.startsWith$default(mDeepLinkUrl2, "upimeta://link", false, 2, (Object) null)) {
                String strSgsBv = UpiGTMLoader.pv6OM().sgsBv();
                String mDeepLinkUrl3 = deepLinkData.getMDeepLinkUrl();
                if (mDeepLinkUrl3 != null) {
                    bytes = mDeepLinkUrl3.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                }
                p745yi.MY3jR.aXYSYCVY(context2, strSgsBv + Base64.encodeToString(bytes, 2));
                return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (StringsKt.equals$default(deepLinkData.getUrlType(), "upi_mandate_landing", false, 2, null)) {
                Uri uri = Uri.parse(deepLinkData.getMDeepLinkUrl());
                if (uri != null) {
                    String path2 = uri.getPath();
                    if (path2 == null || StringsKt.isBlank(path2) || (path = uri.getPath()) == null) {
                        z11 = false;
                    } else {
                        z11 = false;
                        if (StringsKt.startsWith$default(path, "/ipo", false, 2, (Object) null)) {
                            yxejkub(context);
                        }
                    }
                    if (!StringsKt.equals$default(deepLinkData.getMFeatureType(), "mandate", z11, 2, null) || (queryParameter2 = uri.getQueryParameter("umn")) == null || queryParameter2.length() == 0) {
                        String queryParameter3 = uri.getQueryParameter("rrn");
                        if (queryParameter3 == null || queryParameter3.length() == 0) {
                            jAM6dcNA(context);
                        } else {
                            uYRSwDm(uri, context2);
                        }
                    } else {
                        eImdmIyv(uri, context2);
                    }
                } else {
                    yxejkub(context);
                }
                return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (StringsKt.equals$default(deepLinkData.getUrlType(), "upi_ipo_landing", false, 2, null)) {
                Uri uri2 = Uri.parse(deepLinkData.getMDeepLinkUrl());
                if (uri2 == null) {
                    yxejkub(context);
                } else if (!StringsKt.equals$default(deepLinkData.getMFeatureType(), "mandate", false, 2, null) || (queryParameter = uri2.getQueryParameter("umn")) == null || queryParameter.length() == 0) {
                    String queryParameter4 = uri2.getQueryParameter("rrn");
                    if (queryParameter4 == null || queryParameter4.length() == 0) {
                        yxejkub(context);
                    } else {
                        uYRSwDm(uri2, context2);
                    }
                } else {
                    eImdmIyv(uri2, context2);
                }
                return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (!StringsKt.equals$default(deepLinkData.getUrlType(), "upi_qr_landing", false, 2, null)) {
                if (StringsKt.equals$default(deepLinkData.getUrlType(), aXYSYCVY, false, 2, null)) {
                    c1pvtY(context, deepLinkData);
                    return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
                }
                if (!StringsKt.equals$default(deepLinkData.getUrlType(), "upi_bank_link", false, 2, null)) {
                    return StringsKt.equals$default(deepLinkData.getUrlType(), "mandate", false, 2, null) ? mK94T(context2, deepLinkData.getMDeepLinkUrl(), deepLinkData.getIsInternal()) : new net.one97.paytm.deeplink.JmXmcSi.MY3jR("Not handled by UPI Handler");
                }
                rtsRj(context, deepLinkData);
                return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (TextUtils.isEmpty(net.one97.paytm.utils.O0DWnU.oZ7qYn(context2))) {
                Intent intent4 = new Intent(context2, (Class<?>) AJRAuthActivity.class);
                Bundle mBundle3 = deepLinkData.getMBundle();
                intent4.putExtra(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, mBundle3 != null ? mBundle3.getBoolean(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN) : false);
                intent4.putExtra("resultant activity", MTLinkAccountActivity.class.getName());
                context2.startActivity(intent4);
            } else {
                net.one97.paytm.upi.onboarding.helper.MY3jR.eszJ2B0a.dUI84(context2);
            }
            return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (deepLinkData.getMFeatureType() == null) {
            String mDeepLinkUrl4 = deepLinkData.getMDeepLinkUrl();
            if (mDeepLinkUrl4 == null || !StringsKt.startsWith$default(mDeepLinkUrl4, "paytmmp://upi/pay?", false, 2, (Object) null)) {
                return new net.one97.paytm.deeplink.JmXmcSi.MY3jR("Not Handled for upi");
            }
            if (ZTkvew3.yiLiUsMh(Uri.parse(deepLinkData.getMDeepLinkUrl()))) {
                qLLw0g(context, deepLinkData);
                net.one97.paytm.deeplink.JmXmcSi.AAnYcst aAnYcst = net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
            }
            return new net.one97.paytm.deeplink.JmXmcSi.MY3jR("Not P2M flow");
        }
        String mFeatureType = deepLinkData.getMFeatureType();
        if (mFeatureType != null) {
            switch (mFeatureType.hashCode()) {
                case -1800381683:
                    if (mFeatureType.equals("manage_vpa")) {
                        oyaOvpOs(context, deepLinkData);
                        return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
                    }
                    break;
                case -962512790:
                    if (mFeatureType.equals("updateProfileData")) {
                        q1ORKN(context, deepLinkData);
                        return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
                    }
                    break;
                case -801908935:
                    if (mFeatureType.equals("viewLinkedBanks")) {
                        rJCQt16(context, deepLinkData);
                        return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
                    }
                    break;
                case -452984794:
                    if (mFeatureType.equals("reactivate")) {
                        Uri uri3 = Uri.parse(deepLinkData.getMDeepLinkUrl());
                        String queryParameter5 = uri3.getQueryParameter("source");
                        if (queryParameter5 == null) {
                            queryParameter5 = "";
                        }
                        String queryParameter6 = uri3.getQueryParameter("flowName");
                        n84TFkA9(context2, deepLinkData, queryParameter5, queryParameter6 != null ? queryParameter6 : "");
                        return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
                    }
                    break;
                case -385319144:
                    if (mFeatureType.equals("quick_mapper_interstitial")) {
                        if (!ECK8f.eszJ2B0a.zDWsfFRp(context2, "upiMapperViaDeeplink")) {
                            try {
                                Bundle mBundle4 = deepLinkData.getMBundle();
                                Serializable serializable = mBundle4 != null ? mBundle4.getSerializable("sf_item") : null;
                                CJRHomePageItem cJRHomePageItem = serializable instanceof CJRHomePageItem ? (CJRHomePageItem) serializable : null;
                                if (cJRHomePageItem != null && (cta = cJRHomePageItem.getCta()) != null) {
                                    url = cta.getUrl();
                                }
                                net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.zPJpxWz((Activity) context2, new net.one97.paytm.pluginupi.AAnYcst("deeplink", "feature_type_quick_mapper_interstitial", CJRCommonNetworkCall.VerticalId.TPAP_UPI.toString(), null, null, null, 56, null), url, new Function1() { // from class: net.one97.paytm.upi.JmXmcSi
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return XR9Xco.zPJpxWz((net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
                                    }
                                });
                                Unit unit = Unit.INSTANCE;
                            } catch (Exception e10) {
                                UvR31Td.rJCQt16("quick_mapper_interstitial", "DeeplinkHandler", e10);
                                new net.one97.paytm.deeplink.JmXmcSi.MY3jR("Exception Occurred in Quick Mapper Interstitial");
                            }
                            break;
                        } else {
                            try {
                                String queryParameter7 = Uri.parse(deepLinkData.getMDeepLinkUrl()).getQueryParameter("source");
                                if (queryParameter7 == null) {
                                    queryParameter7 = "mapper_home_interestitial";
                                }
                                if (Intrinsics.areEqual(queryParameter7, "mapper_home_interestitial")) {
                                    str = queryParameter7;
                                    net.one97.paytm.pluginupi.mapperhome.repository.helper.JQAVH.aXYSYCVY(net.one97.paytm.pluginupi.mapperhome.repository.helper.JQAVH.eszJ2B0a, net.one97.paytm.pluginupi.mapperhome.repository.helper.JQAVH.MY3jR.DEEPLINK_SOURCE_EMPTY, str, context, null, null, null, 56, null);
                                    context2 = context;
                                } else {
                                    str = queryParameter7;
                                }
                                final JSONObject jSONObject = new JSONObject();
                                jSONObject.put("source", str);
                                Wn.VVpVRy.eLbhX59K(Wn.VVpVRy.eszJ2B0a, (Activity) context2, null, new Function1() { // from class: net.one97.paytm.upi.AXWzg4r
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return XR9Xco.oZ7qYn(context2, jSONObject, deepLinkData, (p023ak.MY3jR) obj);
                                    }
                                }, 2, null);
                                Unit unit2 = Unit.INSTANCE;
                            } catch (Exception e11) {
                                UvR31Td.rJCQt16("upiMapperViaDeeplink", "DeeplinkHandler", e11);
                                new net.one97.paytm.deeplink.JmXmcSi.MY3jR("Exception Occurred in Quick Mapper Interstitial V2");
                            }
                            break;
                        }
                        return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
                    }
                    break;
                case -350362170:
                    if (mFeatureType.equals("resetPin")) {
                        return bsO5Vo(context, deepLinkData);
                    }
                    break;
                case 1042433427:
                    if (mFeatureType.equals("bank_account_linking")) {
                        mTWLV(context, deepLinkData);
                        return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
                    }
                    break;
                case 1193647446:
                    if (mFeatureType.equals("linkBank")) {
                        String queryParameter8 = Uri.parse(deepLinkData.getMDeepLinkUrl()).getQueryParameter("action");
                        if (TextUtils.isEmpty(queryParameter8) || !StringsKt.equals(queryParameter8, "onboarding", true)) {
                            rJCQt16(context, deepLinkData);
                        } else {
                            c1pvtY(context, deepLinkData);
                        }
                        return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
                    }
                    break;
                case 1803343837:
                    if (mFeatureType.equals("select_default_bank")) {
                        sMxPLer(context, deepLinkData);
                        return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
                    }
                    break;
            }
        }
        return new net.one97.paytm.deeplink.JmXmcSi.MY3jR("Not handled");
    }

    public final void eImdmIyv(Uri uri, Context context) {
        QChIE25g.zDWsfFRp().ivfTYNl().myMyVU(context, "", QChIE25g.zDWsfFRp().ivfTYNl().qLLw0g("mt_h5_view_detail_deeplink", "paytmmp://mini-app?aId=7ee85e9b76c544f59ccc0c8b5fcdd655&data=eyJzcGFyYW1zIjp7ImNhblB1bGxEb3duIjpmYWxzZSwic2hvd1RpdGxlQmFyIjpmYWxzZX0sInBhdGgiOiIvIy9tdC9hdXRvbWF0aWMtcGF5bWVudHMvbWFuZGF0ZS1kZXRhaWxzIn0=&umn=") + uri.getQueryParameter("umn"));
    }

    public final void eTQUrp(Context context, Intent intent) {
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, 2001);
        } else {
            context.startActivity(intent);
        }
    }

    public final boolean ivfTYNl(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (StringsKt.equals$default(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_UPI_PASSBOOK, false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "upi", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_UPI_LANDING, false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_UPI_REFERRAL, false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_UPI_AWARENESS, false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "pay", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "upi_mandate_landing", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "upi_ipo_landing", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "upi_qr_landing", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "request_money", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), aXYSYCVY, false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "manage_vpa", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "upi_bank_link", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "mandate", false, 2, null)) {
            return true;
        }
        String mDeepLinkUrl = deepLinkData.getMDeepLinkUrl();
        return mDeepLinkUrl != null && StringsKt.startsWith$default(mDeepLinkUrl, "upimeta://link", false, 2, (Object) null);
    }

    public final void jAM6dcNA(Context context) {
        QChIE25g.zDWsfFRp().ivfTYNl().myMyVU(context, "", QChIE25g.zDWsfFRp().ivfTYNl().qLLw0g("h5_upi_mandate_listing_deeplink", "paytmmp://mini-app?aId=7ee85e9b76c544f59ccc0c8b5fcdd655&data=eyJzcGFyYW1zIjp7ImNhblB1bGxEb3duIjpmYWxzZSwic2hvd1RpdGxlQmFyIjpmYWxzZX0sInBhdGgiOiIvIy9tdC9hdXRvbWF0aWMtcGF5bWVudHMvdXBpIn0="));
    }

    public final net.one97.paytm.deeplink.JmXmcSi mK94T(Context context, String str, boolean z10) {
        String queryParameter;
        if (str == null || str.length() == 0) {
            return new net.one97.paytm.deeplink.JmXmcSi.MY3jR("Deeplink empty in mandate flow");
        }
        if (!z10 && ((queryParameter = Uri.parse(str).getQueryParameter(SDKConstants.KEY_UTM_SOURCE_MANDATE)) == null || queryParameter.length() == 0)) {
            try {
                Object systemService = context.getSystemService("activity");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                List<ActivityManager.AppTask> appTasks = ((ActivityManager) systemService).getAppTasks();
                if (appTasks != null && appTasks.size() > 0) {
                    appTasks.get(0).finishAndRemoveTask();
                }
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
        }
        QChIE25g.zDWsfFRp().ivfTYNl().myMyVU(context, str + "&isInternal=" + z10, UpiGTMLoader.pv6OM().pIeOLUO0());
        return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final void mTWLV(Context context, DeepLinkData deepLinkData) {
        Uri uri = Uri.parse(deepLinkData.getMDeepLinkUrl());
        String queryParameter = uri.getQueryParameter("source");
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (!UpiUtilsKT.eszJ2B0a.ax4dV(context, queryParameter)) {
            Zj.GU39Hcg.ivfTYNl.eszJ2B0a().sgXstV(context, deepLinkData);
            return;
        }
        String str = UpiGTMLoader.pv6OM().puVo4fuE() + "&flow_type=LAP";
        if (net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN.aXYSYCVY(context, null).pXVfQS()) {
            QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            str = str + "&upiState=" + mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g("upi_plugin_is_upi_user", false, false);
        }
        if (uri.getQuery() != null) {
            str = str + "&" + uri.getQuery();
        }
        p745yi.MY3jR.aXYSYCVY(context, str);
    }

    public final void n84TFkA9(Context context, DeepLinkData deepLinkData, String str, String str2) {
        Wn.Lx1jI.eszJ2B0a.mTWLV(context, deepLinkData, str, str2);
    }

    public final void osx7Pl0E(Context context, boolean z10, MY3jR mY3jR) {
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR.eLbhX59K(net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN, context, null, 2, null).oZ7qYn(new AAnYcst(mY3jR), "", "");
    }

    public final void oyaOvpOs(Context context, DeepLinkData deepLinkData) {
        String string;
        String string2;
        String string3;
        Uri uri = Uri.parse(deepLinkData.getMDeepLinkUrl());
        String queryParameter = uri.getQueryParameter("flowType");
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("showCongratulation", false);
        String queryParameter2 = uri.getQueryParameter("source");
        String queryParameter3 = uri.getQueryParameter(SFAsyncDataSourceManager.DESTINATION_HEADER);
        String queryParameter4 = uri.getQueryParameter("subHeader");
        String queryParameter5 = uri.getQueryParameter("flowName");
        if (TextUtils.isEmpty(net.one97.paytm.utils.O0DWnU.oZ7qYn(context))) {
            Intent intent = new Intent(context, (Class<?>) AJRAuthActivity.class);
            Bundle mBundle = deepLinkData.getMBundle();
            intent.putExtra(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, mBundle != null ? mBundle.getBoolean(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN) : false);
            context.startActivity(intent);
            return;
        }
        boolean zEquals = StringsKt.equals(queryParameter != null ? StringsKt.trim((CharSequence) queryParameter).toString() : null, "multiBank", true);
        if (queryParameter2 == null || (string = StringsKt.trim((CharSequence) queryParameter2).toString()) == null) {
            string = "NA";
        }
        BankLinkingMetaData bankLinkingMetaData = new BankLinkingMetaData(zEquals, booleanQueryParameter, string, (queryParameter3 == null || (string3 = StringsKt.trim((CharSequence) queryParameter3).toString()) == null) ? "" : string3, (queryParameter4 == null || (string2 = StringsKt.trim((CharSequence) queryParameter4).toString()) == null) ? "" : string2, false, 32, null);
        Wn.Lx1jI lx1jI = Wn.Lx1jI.eszJ2B0a;
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        if (queryParameter5 == null) {
            queryParameter5 = "";
        }
        lx1jI.qLLw0g(context, bankLinkingMetaData, queryParameter2, queryParameter5);
    }

    public final void q1ORKN(Context context, DeepLinkData deepLinkData) {
        if (TextUtils.isEmpty(net.one97.paytm.utils.O0DWnU.oZ7qYn(context))) {
            return;
        }
        try {
            long jLongValue = 0;
            try {
                String queryParameter = Uri.parse(deepLinkData.getMDeepLinkUrl()).getQueryParameter("delayInMillis");
                if (queryParameter == null) {
                    queryParameter = "0";
                }
                Long longOrNull = StringsKt.toLongOrNull(queryParameter);
                if (longOrNull != null) {
                    jLongValue = longOrNull.longValue();
                }
            } catch (Exception unused) {
            }
            net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.eImdmIyv(context, new net.one97.paytm.pluginupi.AAnYcst("deeplink", "invalidateAndUpdateUpiCache", CJRCommonNetworkCall.VerticalId.TPAP_UPI.toString(), null, null, null, 56, null), jLongValue);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void qLLw0g(Context context, DeepLinkData deepLinkData) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        Bundle mBundle;
        Bundle mBundle2;
        String queryParameter4;
        Uri uri = Uri.parse(deepLinkData.getMDeepLinkUrl());
        String mDeepLinkUrl = deepLinkData.getMDeepLinkUrl();
        if (mDeepLinkUrl != null && StringsKt.startsWith$default(mDeepLinkUrl, "paytmmp://", false, 2, (Object) null) && ((!deepLinkData.getIsInternal() || ((queryParameter4 = uri.getQueryParameter(SDKConstants.KEY_UTM_SOURCE)) != null && !StringsKt.isBlank(queryParameter4))) && (deepLinkData.getMBundle() == null || ((mBundle = deepLinkData.getMBundle()) != null && !mBundle.getBoolean("isFromScan") && (mBundle2 = deepLinkData.getMBundle()) != null && !mBundle2.getBoolean("isGalleryScan"))))) {
            Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri == null || (queryParameter3 = mDeepLinkUri.getQueryParameter("source")) == null) {
                queryParameter3 = SDKConstants.PUSH_FROM_INTENT;
            }
            MPCChatSourceTracker mPCChatSourceTracker = new MPCChatSourceTracker(queryParameter3, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, !deepLinkData.getIsInternal() ? MapsKt.emptyMap() : MapsKt.mapOf(new Pair("event_label5", "internal_intent")), null, 8, null);
            IntentPaymentModelClass intentPaymentModelClass = new IntentPaymentModelClass();
            intentPaymentModelClass.wzitIAJ8(deepLinkData.getIsInternal());
            IntentPaymentModelClass.pGHyP(intentPaymentModelClass, deepLinkData.getMBundle(), null, 2, null);
            QChIE25g.zDWsfFRp().ivfTYNl().sgXstV(context, intentPaymentModelClass.cNOKsX(uri), mPCChatSourceTracker);
            return;
        }
        String mDeepLinkUrl2 = deepLinkData.getMDeepLinkUrl();
        if (mDeepLinkUrl2 != null && StringsKt.startsWith$default(mDeepLinkUrl2, "paytmmp://", false, 2, (Object) null) && deepLinkData.getIsInternal()) {
            Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
            Intent intentEszJ2B0a = net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a.eszJ2B0a(context, net.one97.paytm.upi.transaction.common.models.GU39Hcg.RFQ3AA8.INSTANCE, new MPCChatSourceTracker((mDeepLinkUri2 == null || (queryParameter2 = mDeepLinkUri2.getQueryParameter("source")) == null) ? p497q7.SFMiYa.URL_TYPE_SCAN : queryParameter2, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.emptyMap(), null, 8, null), null);
            deepLinkData.setMFeatureType("money_transfer");
            Unit unit = Unit.INSTANCE;
            intentEszJ2B0a.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
            context.startActivity(intentEszJ2B0a);
            return;
        }
        Uri mDeepLinkUri3 = deepLinkData.getMDeepLinkUri();
        MPCChatSourceTracker mPCChatSourceTracker2 = new MPCChatSourceTracker((mDeepLinkUri3 == null || (queryParameter = mDeepLinkUri3.getQueryParameter("source")) == null) ? p497q7.SFMiYa.URL_TYPE_SCAN : queryParameter, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.emptyMap(), null, 8, null);
        ScanPaymentModelClass scanPaymentModelClass = new ScanPaymentModelClass();
        scanPaymentModelClass.wzitIAJ8(deepLinkData.getIsInternal());
        IntentPaymentModelClass.pGHyP(scanPaymentModelClass, deepLinkData.getMBundle(), null, 2, null);
        Boolean bool = Boolean.FALSE;
        QChIE25g.zDWsfFRp().ivfTYNl().ceTXybVl(context, ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, bool, bool, null, null, bool, null, 64, null), mPCChatSourceTracker2);
    }

    public final void rJCQt16(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (TextUtils.isEmpty(net.one97.paytm.utils.O0DWnU.oZ7qYn(context))) {
            Intent intent = new Intent(context, (Class<?>) AJRAuthActivity.class);
            Bundle mBundle = deepLinkData.getMBundle();
            intent.putExtra(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, mBundle != null ? mBundle.getBoolean(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN) : false);
            intent.putExtra("resultant activity", MTLinkAccountActivity.class.getName());
            context.startActivity(intent);
            return;
        }
        net.one97.paytm.pluginupi.common.utils.UjGBKKw ujGBKKwRtsRj = Zj.GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        if (!ujGBKKwRtsRj.eImdmIyv(applicationContext)) {
            if (context instanceof Activity) {
                net.one97.paytm.upi.onboarding.helper.MY3jR.eszJ2B0a.osx7Pl0E((Activity) context);
            }
        } else {
            Intent intent2 = new Intent(context, (Class<?>) MTLinkAccountActivity.class);
            intent2.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData.getMDeepLinkUrl());
            intent2.putExtra("EXTRA_DEEP_LINK_FLAG", true);
            intent2.setFlags(268435456);
            context.startActivity(intent2);
        }
    }

    public final void rtsRj(Context context, DeepLinkData deepLinkData) {
        String string;
        String string2;
        String str;
        Uri uri = Uri.parse(deepLinkData.getMDeepLinkUrl());
        String queryParameter = uri.getQueryParameter("flowType");
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("showCongratulation", false);
        String queryParameter2 = uri.getQueryParameter("source");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        String queryParameter3 = uri.getQueryParameter(SFAsyncDataSourceManager.DESTINATION_HEADER);
        String queryParameter4 = uri.getQueryParameter("subHeader");
        String queryParameter5 = uri.getQueryParameter("flowName");
        String str2 = queryParameter5 == null ? "" : queryParameter5;
        if (TextUtils.isEmpty(net.one97.paytm.utils.O0DWnU.oZ7qYn(context))) {
            Intent intent = new Intent(context, (Class<?>) AJRAuthActivity.class);
            Bundle mBundle = deepLinkData.getMBundle();
            intent.putExtra(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, mBundle != null ? mBundle.getBoolean(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN) : false);
            context.startActivity(intent);
            return;
        }
        if (!UpiUtilsKT.eszJ2B0a.ax4dV(context, queryParameter2)) {
            boolean zEquals = StringsKt.equals(queryParameter != null ? StringsKt.trim((CharSequence) queryParameter).toString() : null, "multiBank", true);
            String string3 = StringsKt.trim((CharSequence) queryParameter2).toString();
            if (string3 == null) {
                string3 = "NA";
            }
            Wn.Lx1jI.rjljd6i(Wn.Lx1jI.eszJ2B0a, context, new BankLinkingMetaData(zEquals, booleanQueryParameter, string3, (queryParameter3 == null || (string2 = StringsKt.trim((CharSequence) queryParameter3).toString()) == null) ? "" : string2, (queryParameter4 == null || (string = StringsKt.trim((CharSequence) queryParameter4).toString()) == null) ? "" : string, false, 32, null), queryParameter2, str2, 0, 16, null);
            return;
        }
        if (StringsKt.equals(queryParameter != null ? StringsKt.trim((CharSequence) queryParameter).toString() : null, "multiBank", true)) {
            str = "MBL";
        } else {
            str = StringsKt.equals(queryParameter != null ? StringsKt.trim((CharSequence) queryParameter).toString() : null, "singleBank", true) ? "LAP" : "NULL";
        }
        String str3 = UpiGTMLoader.pv6OM().puVo4fuE() + "&flow_type=" + str;
        if (uri.getQuery() != null) {
            str3 = str3 + "&" + uri.getQuery();
        }
        p745yi.MY3jR.aXYSYCVY(context, str3);
    }

    public final void sMxPLer(Context context, DeepLinkData deepLinkData) {
        if (TextUtils.isEmpty(net.one97.paytm.utils.O0DWnU.oZ7qYn(context))) {
            Intent intent = new Intent(context, (Class<?>) AJRAuthActivity.class);
            Bundle mBundle = deepLinkData.getMBundle();
            intent.putExtra(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, mBundle != null ? mBundle.getBoolean(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN) : false);
            context.startActivity(intent);
            return;
        }
        String queryParameter = Uri.parse(deepLinkData.getMDeepLinkUrl()).getQueryParameter("source");
        if (queryParameter == null) {
            queryParameter = "NA";
        }
        Wn.Lx1jI.eszJ2B0a.yxejkub(context, queryParameter);
    }

    public final boolean uTIfLNK0(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        String urlType = deepLinkData.getUrlType();
        if (urlType != null) {
            return StringsKt.equals(urlType, "upi_mandate_landing", true) || StringsKt.equals(urlType, "upi_ipo_landing", true) || StringsKt.equals(urlType, "pay", true) || StringsKt.equals(urlType, "request_money", true) || StringsKt.equals(urlType, p497q7.SFMiYa.URL_TYPE_UPI_PASSBOOK, true);
        }
        return false;
    }

    public final void uYRSwDm(Uri uri, Context context) {
        String str = QChIE25g.zDWsfFRp().ivfTYNl().qLLw0g("h5_mandate_eas_deeplink", "paytmmp://mini-app?aId=7ee85e9b76c544f59ccc0c8b5fcdd655&data=eyJzcGFyYW1zIjp7ImNhblB1bGxEb3duIjpmYWxzZSwic2hvd1RpdGxlQmFyIjpmYWxzZX0sInBhdGgiOiIvIy9tdC9hdXRvbWF0aWMtcGF5bWVudHMvZW50ZXItYW1vdW50In0=") + "&rrn=" + uri.getQueryParameter("rrn");
        String queryParameter = uri.getQueryParameter("umn");
        if (queryParameter != null && queryParameter.length() != 0) {
            str = str + "&umn=" + uri.getQueryParameter("umn");
        }
        String queryParameter2 = uri.getQueryParameter("source");
        if (queryParameter2 != null && queryParameter2.length() != 0) {
            str = str + "&source=" + uri.getQueryParameter("source");
        }
        QChIE25g.zDWsfFRp().ivfTYNl().myMyVU(context, "", str);
    }

    public final void yxejkub(Context context) {
        QChIE25g.zDWsfFRp().ivfTYNl().myMyVU(context, "", QChIE25g.zDWsfFRp().ivfTYNl().qLLw0g("h5_ipo_listing_deeplink", "paytmmp://mini-app?aId=7ee85e9b76c544f59ccc0c8b5fcdd655&data=eyJzcGFyYW1zIjp7ImNhblB1bGxEb3duIjpmYWxzZSwic2hvd1RpdGxlQmFyIjpmYWxzZX0sInBhdGgiOiIvIy9tdC9hdXRvbWF0aWMtcGF5bWVudHMvaXBvIn0="));
    }

    public final net.one97.paytm.deeplink.JmXmcSi bsO5Vo(Context context, DeepLinkData deepLinkData) {
        String queryParameter = Uri.parse(deepLinkData.getMDeepLinkUrl()).getQueryParameter(RMYshdd.CDikLfcZHXZAv);
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (!p454op.AAnYcst.dUI84(queryParameter)) {
            Intent intentELbhX59K = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.ivfTYNl().eLbhX59K(context);
            if (intentELbhX59K != null) {
                intentELbhX59K.putExtra("selected_acc_ref_id", queryParameter);
            }
            context.startActivity(intentELbhX59K);
            return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
        }
        return new net.one97.paytm.deeplink.JmXmcSi.MY3jR("Missing AccRefId");
    }
}
