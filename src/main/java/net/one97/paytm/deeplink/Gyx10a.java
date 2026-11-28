package net.one97.paytm.deeplink;

import Oa.zP.COsHXoE;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkHandler;
import com.paytmbank.walletnew.provider.BankDeepLinkResult;
import com.paytmbank.walletnew.provider.P2BDeepLinkHandler;
import com.paytmbank.walletnew.provider.WalletLimitDeepLinkHandler;
import com.paytmbank.walletnew.provider.WalletPassbookDeeplinkHandler;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class Gyx10a {
    public static JmXmcSi aXYSYCVY;
    public static CJRCommonNetworkCall.VerticalId eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Unit jAM6dcNA(String str, Context context, DeepLinkData deepLinkData, D7.RFQ3AA8 rfq3aa8, Bundle bundle, boolean z10) {
            if (z10) {
                MY3jR mY3jR = Gyx10a.eszJ2B0a;
                Gyx10a.aXYSYCVY = net.one97.paytm.addmoney.bankmoneytransfer.MY3jR.eszJ2B0a.aXYSYCVY(context, deepLinkData);
                CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.PAYMENTSBANK;
                Gyx10a.eLbhX59K = verticalId;
                D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8.aXYSYCVY("webLink", deepLinkData != null ? deepLinkData.getMDeepLinkUrl() : null).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData != null ? deepLinkData.getMUrlType() : null).aXYSYCVY("customType", verticalId.toString()), false, 1, null);
                Gyx10a.eszJ2B0a.bsO5Vo(deepLinkData, bundle, context, "Handled", String.valueOf(Gyx10a.eLbhX59K));
            }
            return Unit.INSTANCE;
        }

        public static final Unit mTWLV(String str, Context context, DeepLinkData deepLinkData, D7.RFQ3AA8 rfq3aa8, Bundle bundle, boolean z10) {
            if (z10) {
                MY3jR mY3jR = Gyx10a.eszJ2B0a;
                Gyx10a.aXYSYCVY = Ob.RFQ3AA8.eszJ2B0a.eszJ2B0a(P2BDeepLinkHandler.handleDeepLink(context, deepLinkData));
                CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.P2B;
                Gyx10a.eLbhX59K = verticalId;
                D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8.aXYSYCVY("webLink", deepLinkData != null ? deepLinkData.getMDeepLinkUrl() : null).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData != null ? deepLinkData.getMUrlType() : null).aXYSYCVY("customType", verticalId.toString()), false, 1, null);
                Gyx10a.eszJ2B0a.bsO5Vo(deepLinkData, bundle, context, "Handled", String.valueOf(Gyx10a.eLbhX59K));
            }
            return Unit.INSTANCE;
        }

        public static final Unit q1ORKN(String str, Context context, DeepLinkData deepLinkData, D7.RFQ3AA8 rfq3aa8, Bundle bundle, boolean z10) {
            if (z10) {
                MY3jR mY3jR = Gyx10a.eszJ2B0a;
                Gyx10a.aXYSYCVY = Ob.RFQ3AA8.eszJ2B0a.eszJ2B0a(WalletLimitDeepLinkHandler.handleDeepLink(context, deepLinkData));
                CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.ADDMONEY;
                Gyx10a.eLbhX59K = verticalId;
                D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8.aXYSYCVY("webLink", deepLinkData != null ? deepLinkData.getMDeepLinkUrl() : null).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData != null ? deepLinkData.getMUrlType() : null).aXYSYCVY("customType", verticalId.toString()), false, 1, null);
                Gyx10a.eszJ2B0a.bsO5Vo(deepLinkData, bundle, context, "Handled", String.valueOf(Gyx10a.eLbhX59K));
            }
            return Unit.INSTANCE;
        }

        public static /* synthetic */ boolean qLLw0g(MY3jR mY3jR, Context context, String str, Bundle bundle, Jg4Z0Io9 jg4Z0Io9, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                jg4Z0Io9 = null;
            }
            return mY3jR.zPJpxWz(context, str, bundle, jg4Z0Io9);
        }

        public static final Unit rJCQt16(String str, Context context, DeepLinkData deepLinkData, D7.RFQ3AA8 rfq3aa8, Bundle bundle, boolean z10) {
            if (z10) {
                MY3jR mY3jR = Gyx10a.eszJ2B0a;
                Gyx10a.aXYSYCVY = Ob.RFQ3AA8.eszJ2B0a.eszJ2B0a(WalletPassbookDeeplinkHandler.INSTANCE.handleDeepLink(context, deepLinkData));
                Gyx10a.eLbhX59K = CJRCommonNetworkCall.VerticalId.ADDMONEY;
                D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8.aXYSYCVY("webLink", deepLinkData != null ? deepLinkData.getMDeepLinkUrl() : null).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData != null ? deepLinkData.getMUrlType() : null).aXYSYCVY("customType", CJRCommonNetworkCall.VerticalId.TPAP_PASSBOOK.toString()), false, 1, null);
                Gyx10a.eszJ2B0a.bsO5Vo(deepLinkData, bundle, context, "Handled", String.valueOf(Gyx10a.eLbhX59K));
            }
            return Unit.INSTANCE;
        }

        public static final Unit rtsRj(String str, Context context, DeepLinkData deepLinkData, D7.RFQ3AA8 rfq3aa8, Bundle bundle, boolean z10) {
            if (z10) {
                MY3jR mY3jR = Gyx10a.eszJ2B0a;
                Gyx10a.aXYSYCVY = Pb.MY3jR.eszJ2B0a.eLbhX59K(context, deepLinkData);
                CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.PAYMENTSBANK;
                Gyx10a.eLbhX59K = verticalId;
                D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8.aXYSYCVY("webLink", deepLinkData != null ? deepLinkData.getMDeepLinkUrl() : null).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData != null ? deepLinkData.getMUrlType() : null).aXYSYCVY("customType", verticalId.toString()), false, 1, null);
                Gyx10a.eszJ2B0a.bsO5Vo(deepLinkData, bundle, context, "Handled", String.valueOf(Gyx10a.eLbhX59K));
            }
            return Unit.INSTANCE;
        }

        public static final Unit uTIfLNK0(String str, Context context, Bundle bundle, DeepLinkData deepLinkData, D7.RFQ3AA8 rfq3aa8, boolean z10) {
            if (z10) {
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                net.one97.paytm.phoenix.util.B7egvu.zDWsfFRp((AppCompatActivity) context);
                Objects.toString(context);
                if (bundle != null && bundle.containsKey("qrCodeId")) {
                    deepLinkData.setMBundle(bundle);
                }
                MY3jR mY3jR = Gyx10a.eszJ2B0a;
                Gyx10a.aXYSYCVY = AL02fFI.eszJ2B0a.zDWsfFRp(context, deepLinkData);
                Gyx10a.eLbhX59K = CJRCommonNetworkCall.VerticalId.PAYMENTSBANK;
                D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8.aXYSYCVY("webLink", deepLinkData != null ? deepLinkData.getMDeepLinkUrl() : null).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData != null ? deepLinkData.getMUrlType() : null).aXYSYCVY("customType", String.valueOf(Gyx10a.eLbhX59K)), false, 1, null);
                Gyx10a.eszJ2B0a.bsO5Vo(deepLinkData, bundle, context, "Handled", String.valueOf(Gyx10a.eLbhX59K));
            }
            return Unit.INSTANCE;
        }

        public static final Unit uYRSwDm(String str, Context context, DeepLinkData deepLinkData, D7.RFQ3AA8 rfq3aa8, Bundle bundle, boolean z10) {
            if (z10) {
                MY3jR mY3jR = Gyx10a.eszJ2B0a;
                Gyx10a.aXYSYCVY = QChIE25g.eszJ2B0a.osx7Pl0E(context, deepLinkData);
                CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.KYC;
                Gyx10a.eLbhX59K = verticalId;
                D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8.aXYSYCVY("webLink", deepLinkData != null ? deepLinkData.getMDeepLinkUrl() : null).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData != null ? deepLinkData.getMUrlType() : null).aXYSYCVY("customType", verticalId.toString()), false, 1, null);
                Gyx10a.eszJ2B0a.bsO5Vo(deepLinkData, bundle, context, "Handled", String.valueOf(Gyx10a.eLbhX59K));
            }
            return Unit.INSTANCE;
        }

        public static final Unit yxejkub(String str, Context context, DeepLinkData deepLinkData, D7.RFQ3AA8 rfq3aa8, Bundle bundle, boolean z10) {
            BankDeepLinkResult bankDeepLinkResultHandleDeepLink;
            if (z10) {
                MY3jR mY3jR = Gyx10a.eszJ2B0a;
                AddMoneyDeepLinkHandler companion = AddMoneyDeepLinkHandler.INSTANCE.getInstance();
                Gyx10a.aXYSYCVY = (companion == null || (bankDeepLinkResultHandleDeepLink = companion.handleDeepLink(context, deepLinkData)) == null) ? null : Ob.RFQ3AA8.eszJ2B0a.eszJ2B0a(bankDeepLinkResultHandleDeepLink);
                CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.ADDMONEY;
                Gyx10a.eLbhX59K = verticalId;
                D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8.aXYSYCVY("webLink", deepLinkData != null ? deepLinkData.getMDeepLinkUrl() : null).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData != null ? deepLinkData.getMUrlType() : null).aXYSYCVY("customType", verticalId.toString()), false, 1, null);
                Gyx10a.eszJ2B0a.bsO5Vo(deepLinkData, bundle, context, "Handled", verticalId.toString());
            }
            return Unit.INSTANCE;
        }

        public final void bsO5Vo(DeepLinkData deepLinkData, Bundle bundle, Context context, String captured, String verticalName) {
            Intrinsics.checkNotNullParameter(captured, "captured");
            Intrinsics.checkNotNullParameter(verticalName, "verticalName");
            if (context == null || deepLinkData == null || !GTMLoader.pGHyP().mtvoSHYx()) {
                return;
            }
            PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
            PI2oT3rO.AAnYcst aAnYcst = new PI2oT3rO.AAnYcst();
            aAnYcst.aXYSYCVY(deepLinkData.getMDeepLinkUrl());
            aAnYcst.osx7Pl0E(deepLinkData.getMUrlType());
            if (bundle == null) {
                aAnYcst.zDWsfFRp(false);
            }
            n1vNRFSd.pIeOLUO0(captured);
            n1vNRFSd.rE2D9ww(aAnYcst);
            n1vNRFSd.vBYu1(verticalName);
            PI2oT3rO.RFQ3AA8 rfq3aa8 = PI2oT3rO.RFQ3AA8.DeepLinkLog;
            n1vNRFSd.xAepMXB(rfq3aa8.stringValue);
            PI2oT3rO.qLLw0g(n1vNRFSd, rfq3aa8.stringValue, context);
        }

        public final void c1pvtY(DeepLinkData deepLinkData, String str, String verticalName) {
            Intrinsics.checkNotNullParameter(verticalName, "verticalName");
            HashMap map = new HashMap();
            map.put("event_action", "deeplink_result");
            String mDeepLinkUrl = deepLinkData != null ? deepLinkData.getMDeepLinkUrl() : null;
            if (mDeepLinkUrl == null) {
                mDeepLinkUrl = "";
            }
            map.put("event_label", mDeepLinkUrl);
            String mUrlType = deepLinkData != null ? deepLinkData.getMUrlType() : null;
            map.put("event_label2", mUrlType != null ? mUrlType : "");
            map.put("event_label3", Boolean.valueOf(str == null));
            map.put("vertical_name", verticalName);
            if (str != null) {
                map.put("event_label4", str);
            }
            p066c2.MY3jR.qLLw0g(new p466p6.Lx1jI(GAUtil.KEY_CUSTOM_EVENT, map, 0));
        }

        public final void oyaOvpOs(Context context, DeepLinkData deepLinkData, Bundle bundle, Jg4Z0Io9 jg4Z0Io9) {
            CJRCommonNetworkCall.VerticalId verticalId;
            JmXmcSi jmXmcSi = Gyx10a.aXYSYCVY;
            if (jmXmcSi != null) {
                jmXmcSi.aXYSYCVY();
            }
            JmXmcSi jmXmcSi2 = Gyx10a.aXYSYCVY;
            if (jmXmcSi2 != null) {
                jmXmcSi2.eszJ2B0a();
            }
            JmXmcSi jmXmcSi3 = Gyx10a.aXYSYCVY;
            if (jmXmcSi3 == null || (verticalId = Gyx10a.eLbhX59K) == null) {
                return;
            }
            if (jg4Z0Io9 != null) {
                jg4Z0Io9.eszJ2B0a(deepLinkData != null ? deepLinkData.getMDeepLinkUrl() : null, bundle, jmXmcSi3, verticalId);
            }
            MY3jR mY3jR = Gyx10a.eszJ2B0a;
            mY3jR.c1pvtY(deepLinkData, jmXmcSi3.eszJ2B0a(), verticalId.toString());
            if (jmXmcSi3 instanceof JmXmcSi.MY3jR) {
                mY3jR.sMxPLer(context, deepLinkData, ((JmXmcSi.MY3jR) jmXmcSi3).eLbhX59K(), verticalId.toString());
            }
            Unit unit = Unit.INSTANCE;
        }

        public final boolean rjljd6i(Context context, String str, Bundle bundle) {
            return qLLw0g(this, context, str, bundle, null, 8, null);
        }

        public final void sMxPLer(Context context, DeepLinkData deepLinkData, String errorMessage, String verticalName) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            Intrinsics.checkNotNullParameter(verticalName, "verticalName");
            PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
            PI2oT3rO.AAnYcst aAnYcst = new PI2oT3rO.AAnYcst();
            aAnYcst.aXYSYCVY(deepLinkData != null ? deepLinkData.getMDeepLinkUrl() : null);
            aAnYcst.osx7Pl0E(deepLinkData != null ? deepLinkData.getMUrlType() : null);
            n1vNRFSd.tV9jQB5("deeplink_failure");
            n1vNRFSd.pIeOLUO0(errorMessage);
            n1vNRFSd.rE2D9ww(aAnYcst);
            n1vNRFSd.vBYu1(verticalName);
            PI2oT3rO.RFQ3AA8 rfq3aa8 = PI2oT3rO.RFQ3AA8.DeepLinkLog;
            n1vNRFSd.xAepMXB(rfq3aa8.stringValue);
            PI2oT3rO.qLLw0g(n1vNRFSd, rfq3aa8.stringValue, context);
            PI2oT3rO.eLbhX59K();
        }

        public final boolean zPJpxWz(final Context context, final String str, final Bundle bundle, Jg4Z0Io9 jg4Z0Io9) {
            String mDeepLinkUrl;
            Bundle bundle2;
            MY3jR mY3jR;
            String mDeepLinkUrl2;
            String mDeepLinkUrl3;
            String str2;
            String mDeepLinkUrl4;
            Uri mDeepLinkUri;
            List<String> queryParameters;
            CJRJarvisApplication.INSTANCE.aXYSYCVY().appLaunchFinished("handle_deeplink_flow");
            net.one97.paytm.utils.Db8eU7XV db8eU7XV = net.one97.paytm.utils.Db8eU7XV.eszJ2B0a;
            db8eU7XV.eszJ2B0a();
            db8eU7XV.ivfTYNl();
            D7.RFQ3AA8.MY3jR mY3jR2 = D7.RFQ3AA8.rjljd6i;
            List listListOf = CollectionsKt.listOf((Object[]) new D7.MY3jR[]{D7.MY3jR.HAWKEYE, D7.MY3jR.PULSE});
            CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.JARVIS;
            final D7.RFQ3AA8 rfq3aa8ZDWsfFRp = mY3jR2.zDWsfFRp(new D7.HicDZW(new D7.GU39Hcg("deepLink", "home", listListOf, verticalId.toString()), D7.JQAVH.eszJ2B0a.eszJ2B0a(context)));
            rfq3aa8ZDWsfFRp.uTIfLNK0("deepLink_engine");
            Gyx10a.aXYSYCVY = null;
            Gyx10a.eLbhX59K = null;
            boolean z10 = false;
            if (((str == null || str.length() == 0) && bundle == null) || context == null) {
                rfq3aa8ZDWsfFRp.osx7Pl0E();
                return false;
            }
            DeepLinkData deepLinkDataEszJ2B0a = NUIvmoc.eszJ2B0a(context, str, bundle);
            com.paytm.paicommon.HicDZW.bsO5Vo.myMyVU((deepLinkDataEszJ2B0a == null || (mDeepLinkUri = deepLinkDataEszJ2B0a.getMDeepLinkUri()) == null || (queryParameters = mDeepLinkUri.getQueryParameters("fs")) == null) ? null : (String) CollectionsKt.lastOrNull((List) queryParameters));
            if (deepLinkDataEszJ2B0a == null) {
                bsO5Vo(deepLinkDataEszJ2B0a, bundle, context, "Not-Handled", "");
                rfq3aa8ZDWsfFRp.osx7Pl0E();
                return false;
            }
            if (n84TFkA9(bundle)) {
                String mDeepLinkUrl5 = deepLinkDataEszJ2B0a.getMDeepLinkUrl();
                if (mDeepLinkUrl5 != null && mDeepLinkUrl5.length() != 0 && (mDeepLinkUrl4 = deepLinkDataEszJ2B0a.getMDeepLinkUrl()) != null && !StringsKt.contains$default((CharSequence) mDeepLinkUrl4, (CharSequence) p497q7.SFMiYa.KEY_DEEPLINK_IS_INTERNAL_PARAM, false, 2, (Object) null)) {
                    deepLinkDataEszJ2B0a.setInternal(true);
                    deepLinkDataEszJ2B0a.getMDeepLinkUrl();
                }
            } else {
                String mDeepLinkUrl6 = deepLinkDataEszJ2B0a.getMDeepLinkUrl();
                if (mDeepLinkUrl6 != null && mDeepLinkUrl6.length() != 0 && (mDeepLinkUrl = deepLinkDataEszJ2B0a.getMDeepLinkUrl()) != null && !StringsKt.contains$default((CharSequence) mDeepLinkUrl, (CharSequence) p497q7.SFMiYa.KEY_DEEPLINK_IS_INTERNAL_PARAM, false, 2, (Object) null)) {
                    deepLinkDataEszJ2B0a.setInternal(false);
                    deepLinkDataEszJ2B0a.getMDeepLinkUrl();
                }
            }
            if (NUIvmoc.oZ7qYn(context, deepLinkDataEszJ2B0a)) {
                NUIvmoc.eszJ2B0a.q1ORKN(context, deepLinkDataEszJ2B0a, bundle);
                D7.W7Cnq5 w7Cnq5AXYSYCVY = rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkDataEszJ2B0a.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkDataEszJ2B0a.getMUrlType());
                CJRCommonNetworkCall.VerticalId verticalId2 = CJRCommonNetworkCall.VerticalId.OAUTH;
                D7.W7Cnq5.MY3jR.eszJ2B0a(w7Cnq5AXYSYCVY.aXYSYCVY("customType", verticalId2.toString()), false, 1, null);
                bsO5Vo(deepLinkDataEszJ2B0a, bundle, context, "Handled", verticalId2.toString());
                return true;
            }
            final DeepLinkData deepLinkData = deepLinkDataEszJ2B0a;
            String mUrlType = deepLinkData.getMUrlType();
            if (mUrlType != null) {
                Bi.LNd998w.eszJ2B0a.oyaOvpOs(mUrlType);
                Unit unit = Unit.INSTANCE;
            }
            if (StringsKt.equals$default(deepLinkData.getMUrlType(), "nolink", false, 2, null)) {
                rfq3aa8ZDWsfFRp.osx7Pl0E();
                bsO5Vo(deepLinkData, bundle, context, "Not-Handled", "");
                return false;
            }
            final Context context2 = context;
            if (!TextUtils.isEmpty(str)) {
                NUIvmoc nUIvmoc = NUIvmoc.eszJ2B0a;
                nUIvmoc.zPJpxWz(context2, deepLinkData.getMDeepLinkUri());
                nUIvmoc.qLLw0g(context2, deepLinkData);
            }
            AliKj1I aliKj1I = AliKj1I.eszJ2B0a;
            if (aliKj1I.osx7Pl0E(context2, deepLinkData)) {
                Gyx10a.aXYSYCVY = aliKj1I.zPJpxWz(context2, deepLinkData);
                CJRCommonNetworkCall.VerticalId verticalId3 = CJRCommonNetworkCall.VerticalId.HOME;
                Gyx10a.eLbhX59K = verticalId3;
                D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", verticalId3.toString()), false, 1, null);
                mY3jR = this;
                bundle2 = bundle;
                mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
            } else {
                Wg91SLQ wg91SLQ = Wg91SLQ.eszJ2B0a;
                if (wg91SLQ.eszJ2B0a(context2, deepLinkData)) {
                    Gyx10a.aXYSYCVY = wg91SLQ.zPJpxWz(context2, deepLinkData);
                    CJRCommonNetworkCall.VerticalId verticalId4 = CJRCommonNetworkCall.VerticalId.HOME;
                    Gyx10a.eLbhX59K = verticalId4;
                    D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", verticalId4.toString()), false, 1, null);
                    mY3jR = this;
                    bundle2 = bundle;
                    mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                } else {
                    net.one97.paytm.sprintSdk.HicDZW hicDZW = net.one97.paytm.sprintSdk.HicDZW.eszJ2B0a;
                    if (hicDZW.eszJ2B0a(context2, deepLinkData)) {
                        Gyx10a.aXYSYCVY = hicDZW.zDWsfFRp(context2, deepLinkData);
                        CJRCommonNetworkCall.VerticalId verticalId5 = CJRCommonNetworkCall.VerticalId.HOME;
                        Gyx10a.eLbhX59K = verticalId5;
                        D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", verticalId5.toString()), false, 1, null);
                        mY3jR = this;
                        bundle2 = bundle;
                        mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                    } else if (UjGBKKw.qLLw0g().eLbhX59K(deepLinkData)) {
                        db8eU7XV.qLLw0g(null);
                        deepLinkData.getMDeepLinkUrl();
                        Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
                        Uri uriEszJ2B0a = mDeepLinkUri2 != null ? net.one97.paytm.phoenix.LNd998w.eszJ2B0a.eszJ2B0a(context2, mDeepLinkUri2) : null;
                        Objects.toString(uriEszJ2B0a);
                        deepLinkData.setMDeepLinkUri(uriEszJ2B0a);
                        net.one97.paytm.phoenix.LNd998w.eszJ2B0a.oZ7qYn(deepLinkData);
                        Objects.toString(deepLinkData.getMDeepLinkUri());
                        Gyx10a.aXYSYCVY = UjGBKKw.qLLw0g().rJCQt16(context2, deepLinkData);
                        CJRCommonNetworkCall.VerticalId verticalId6 = CJRCommonNetworkCall.VerticalId.f809H5;
                        Gyx10a.eLbhX59K = verticalId6;
                        D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", verticalId6.toString()), false, 1, null);
                        String string = verticalId6.toString();
                        mY3jR = this;
                        bundle2 = bundle;
                        mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", string);
                    } else if (UjGBKKw.qLLw0g().aXYSYCVY(deepLinkData)) {
                        db8eU7XV.qLLw0g(null);
                        String mFormattedDeeplink = deepLinkData.getMFormattedDeeplink();
                        Gyx10a.aXYSYCVY = UjGBKKw.qLLw0g().yxejkub(context2, mFormattedDeeplink != null ? net.one97.paytm.phoenix.XbU7b.eszJ2B0a.ivfTYNl(context2, mFormattedDeeplink) : null, deepLinkData);
                        CJRCommonNetworkCall.VerticalId verticalId7 = CJRCommonNetworkCall.VerticalId.f809H5;
                        Gyx10a.eLbhX59K = verticalId7;
                        D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", verticalId7.toString()), false, 1, null);
                        String string2 = verticalId7.toString();
                        mY3jR = this;
                        bundle2 = bundle;
                        mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", string2);
                    } else {
                        if (UjGBKKw.qLLw0g().zDWsfFRp(deepLinkData)) {
                            db8eU7XV.qLLw0g(null);
                            String mFormattedDeeplink2 = deepLinkData.getMFormattedDeeplink();
                            Gyx10a.aXYSYCVY = UjGBKKw.qLLw0g().yxejkub(context2, mFormattedDeeplink2 != null ? net.one97.paytm.phoenix.SFMiYa.eszJ2B0a.zPJpxWz(context2, mFormattedDeeplink2) : null, deepLinkData);
                            CJRCommonNetworkCall.VerticalId verticalId8 = CJRCommonNetworkCall.VerticalId.f809H5;
                            Gyx10a.eLbhX59K = verticalId8;
                            D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", verticalId8.toString()), false, 1, null);
                            String string3 = verticalId8.toString();
                            mY3jR = this;
                            bundle2 = bundle;
                            mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", string3);
                        } else {
                            AddMoneyDeepLinkHandler companion = AddMoneyDeepLinkHandler.INSTANCE.getInstance();
                            if (companion == null || !companion.canHandleDeepLink(deepLinkData)) {
                                context2 = context;
                                if (P2BDeepLinkHandler.canHandleDeepLink(deepLinkData)) {
                                    net.one97.paytm.bank.appmanager.MY3jR.C1588MY3jR c1588MY3jR = net.one97.paytm.bank.appmanager.MY3jR.eszJ2B0a;
                                    Function1 function1 = new Function1() { // from class: net.one97.paytm.deeplink.JQAVH
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Gyx10a.MY3jR.mTWLV(str, context2, deepLinkData, rfq3aa8ZDWsfFRp, bundle, ((Boolean) obj).booleanValue());
                                        }
                                    };
                                    deepLinkData = deepLinkData;
                                    context2 = context2;
                                    c1588MY3jR.eLbhX59K(context2, function1);
                                } else if (WalletPassbookDeeplinkHandler.INSTANCE.canHandle(deepLinkData)) {
                                    net.one97.paytm.bank.appmanager.MY3jR.C1588MY3jR c1588MY3jR2 = net.one97.paytm.bank.appmanager.MY3jR.eszJ2B0a;
                                    Function1 function2 = new Function1() { // from class: net.one97.paytm.deeplink.Lx1jI
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Gyx10a.MY3jR.rJCQt16(str, context2, deepLinkData, rfq3aa8ZDWsfFRp, bundle, ((Boolean) obj).booleanValue());
                                        }
                                    };
                                    deepLinkData = deepLinkData;
                                    context2 = context2;
                                    c1588MY3jR2.eLbhX59K(context2, function2);
                                } else if (net.one97.paytm.addmoney.bankmoneytransfer.MY3jR.eszJ2B0a.eszJ2B0a(deepLinkData, context2)) {
                                    net.one97.paytm.bank.appmanager.MY3jR.C1588MY3jR c1588MY3jR3 = net.one97.paytm.bank.appmanager.MY3jR.eszJ2B0a;
                                    Function1 function3 = new Function1() { // from class: net.one97.paytm.deeplink.Bv3FS
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Gyx10a.MY3jR.jAM6dcNA(str, context2, deepLinkData, rfq3aa8ZDWsfFRp, bundle, ((Boolean) obj).booleanValue());
                                        }
                                    };
                                    deepLinkData = deepLinkData;
                                    context2 = context2;
                                    c1588MY3jR3.eLbhX59K(context2, function3);
                                } else if (Pb.MY3jR.eszJ2B0a.eszJ2B0a(deepLinkData, context2)) {
                                    net.one97.paytm.bank.appmanager.MY3jR.C1588MY3jR c1588MY3jR4 = net.one97.paytm.bank.appmanager.MY3jR.eszJ2B0a;
                                    Function1 function4 = new Function1() { // from class: net.one97.paytm.deeplink.VVpVRy
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Gyx10a.MY3jR.rtsRj(str, context2, deepLinkData, rfq3aa8ZDWsfFRp, bundle, ((Boolean) obj).booleanValue());
                                        }
                                    };
                                    deepLinkData = deepLinkData;
                                    context2 = context2;
                                    c1588MY3jR4.eLbhX59K(context2, function4);
                                } else if (WalletLimitDeepLinkHandler.canHandleDeepLink(deepLinkData)) {
                                    net.one97.paytm.bank.appmanager.MY3jR.C1588MY3jR c1588MY3jR5 = net.one97.paytm.bank.appmanager.MY3jR.eszJ2B0a;
                                    Function1 function5 = new Function1() { // from class: net.one97.paytm.deeplink.SFMiYa
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Gyx10a.MY3jR.q1ORKN(str, context2, deepLinkData, rfq3aa8ZDWsfFRp, bundle, ((Boolean) obj).booleanValue());
                                        }
                                    };
                                    deepLinkData = deepLinkData;
                                    context2 = context2;
                                    c1588MY3jR5.eLbhX59K(context2, function5);
                                } else {
                                    ZTkvew3 zTkvew3 = ZTkvew3.eszJ2B0a;
                                    if (zTkvew3.aXYSYCVY(deepLinkData)) {
                                        Gyx10a.aXYSYCVY = zTkvew3.osx7Pl0E(context2, deepLinkData);
                                        CJRCommonNetworkCall.VerticalId verticalId9 = CJRCommonNetworkCall.VerticalId.TPAP_PASSBOOK;
                                        Gyx10a.eLbhX59K = verticalId9;
                                        D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", verticalId9.toString()), false, 1, null);
                                        mY3jR = this;
                                        bundle2 = bundle;
                                        mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                    } else {
                                        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
                                        if (rfq3aa8.eszJ2B0a(deepLinkData)) {
                                            Gyx10a.aXYSYCVY = rfq3aa8.zDWsfFRp(context2, deepLinkData);
                                            CJRCommonNetworkCall.VerticalId verticalId10 = CJRCommonNetworkCall.VerticalId.CASHBACK;
                                            Gyx10a.eLbhX59K = verticalId10;
                                            D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", verticalId10.toString()), false, 1, null);
                                            mY3jR = this;
                                            bundle2 = bundle;
                                            mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                        } else {
                                            net.one97.paytm.moneytransfer.AAnYcst aAnYcst = net.one97.paytm.moneytransfer.AAnYcst.eszJ2B0a;
                                            if (aAnYcst.eszJ2B0a(deepLinkData)) {
                                                Gyx10a.aXYSYCVY = aAnYcst.eLbhX59K(context2, deepLinkData);
                                                CJRCommonNetworkCall.VerticalId verticalId11 = CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER;
                                                Gyx10a.eLbhX59K = verticalId11;
                                                D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", verticalId11.toString()), false, 1, null);
                                                mY3jR = this;
                                                bundle2 = bundle;
                                                mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                            } else {
                                                net.one97.paytm.upi.XR9Xco xR9Xco = net.one97.paytm.upi.XR9Xco.eszJ2B0a;
                                                if (xR9Xco.ivfTYNl(deepLinkData)) {
                                                    Gyx10a.aXYSYCVY = xR9Xco.dUI84(context2, deepLinkData);
                                                    CJRCommonNetworkCall.VerticalId verticalId12 = CJRCommonNetworkCall.VerticalId.TPAP_UPI;
                                                    Gyx10a.eLbhX59K = verticalId12;
                                                    D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", verticalId12.toString()), false, 1, null);
                                                    mY3jR = this;
                                                    bundle2 = bundle;
                                                    mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                                } else {
                                                    PDDeeplinkHandler pDDeeplinkHandler = PDDeeplinkHandler.eszJ2B0a;
                                                    if (pDDeeplinkHandler.aXYSYCVY(deepLinkData)) {
                                                        Gyx10a.aXYSYCVY = pDDeeplinkHandler.zPJpxWz(context2, deepLinkData);
                                                        CJRCommonNetworkCall.VerticalId verticalId13 = CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY;
                                                        Gyx10a.eLbhX59K = verticalId13;
                                                        D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", verticalId13.toString()), false, 1, null);
                                                        String string4 = verticalId13.toString();
                                                        mY3jR = this;
                                                        bundle2 = bundle;
                                                        mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", string4);
                                                    } else if (!ZIAa4n.eszJ2B0a(deepLinkData)) {
                                                        N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
                                                        if (n1vNRFSd.eszJ2B0a(deepLinkData)) {
                                                            Gyx10a.aXYSYCVY = n1vNRFSd.zDWsfFRp(context2, deepLinkData);
                                                            Gyx10a.eLbhX59K = CJRCommonNetworkCall.VerticalId.CITY_BUS;
                                                            db8eU7XV.q1ORKN(deepLinkData.getMDeepLinkUrl(), deepLinkData.getMUrlType());
                                                            D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", String.valueOf(Gyx10a.eLbhX59K)), false, 1, null);
                                                            mY3jR = this;
                                                            bundle2 = bundle;
                                                            mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                                        } else {
                                                            Ctz0A ctz0A = Ctz0A.eszJ2B0a;
                                                            if (ctz0A.aXYSYCVY(deepLinkData)) {
                                                                Gyx10a.aXYSYCVY = ctz0A.c1pvtY(context2, deepLinkData);
                                                                Gyx10a.eLbhX59K = CJRCommonNetworkCall.VerticalId.TRAVEL_HOME;
                                                                D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", String.valueOf(Gyx10a.eLbhX59K)), false, 1, null);
                                                                mY3jR = this;
                                                                bundle2 = bundle;
                                                                mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                                            } else if (AL02fFI.eszJ2B0a.eszJ2B0a(deepLinkData)) {
                                                                net.one97.paytm.phoenix.util.B7egvu.zDWsfFRp((AppCompatActivity) context);
                                                                context.toString();
                                                                net.one97.paytm.bank.appmanager.MY3jR.C1588MY3jR c1588MY3jR6 = net.one97.paytm.bank.appmanager.MY3jR.eszJ2B0a;
                                                                Function1 function6 = new Function1() { // from class: net.one97.paytm.deeplink.U080F
                                                                    @Override // kotlin.jvm.functions.Function1
                                                                    public final Object invoke(Object obj) {
                                                                        return Gyx10a.MY3jR.uTIfLNK0(str, context, bundle, deepLinkData, rfq3aa8ZDWsfFRp, ((Boolean) obj).booleanValue());
                                                                    }
                                                                };
                                                                context2 = context;
                                                                deepLinkData = deepLinkData;
                                                                c1588MY3jR6.eLbhX59K(context2, function6);
                                                            } else {
                                                                context2 = context;
                                                                p200gg.MY3jR mY3jR3 = p200gg.MY3jR.eszJ2B0a;
                                                                if (mY3jR3.eszJ2B0a(deepLinkData)) {
                                                                    Gyx10a.aXYSYCVY = mY3jR3.aXYSYCVY(context2, deepLinkData);
                                                                    Gyx10a.eLbhX59K = verticalId;
                                                                    D7.W7Cnq5 w7Cnq5AXYSYCVY2 = rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType());
                                                                    CJRCommonNetworkCall.VerticalId verticalId14 = CJRCommonNetworkCall.VerticalId.f809H5;
                                                                    D7.W7Cnq5.MY3jR.eszJ2B0a(w7Cnq5AXYSYCVY2.aXYSYCVY("customType", verticalId14.toString()), false, 1, null);
                                                                    String string5 = verticalId14.toString();
                                                                    mY3jR = this;
                                                                    bundle2 = bundle;
                                                                    mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", string5);
                                                                } else {
                                                                    LksRT6 lksRT6 = LksRT6.eszJ2B0a;
                                                                    if (lksRT6.eszJ2B0a(deepLinkData)) {
                                                                        Gyx10a.aXYSYCVY = lksRT6.eLbhX59K(context2, deepLinkData);
                                                                        Gyx10a.eLbhX59K = CJRCommonNetworkCall.VerticalId.FINANCE;
                                                                        D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", String.valueOf(Gyx10a.eLbhX59K)), false, 1, null);
                                                                        mY3jR = this;
                                                                        bundle2 = bundle;
                                                                        mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                                                    } else {
                                                                        ECK8f eCK8f = ECK8f.eszJ2B0a;
                                                                        if (eCK8f.aXYSYCVY(deepLinkData)) {
                                                                            Gyx10a.aXYSYCVY = eCK8f.osx7Pl0E(context2, deepLinkData);
                                                                            Gyx10a.eLbhX59K = CJRCommonNetworkCall.VerticalId.AUTH;
                                                                            D7.W7Cnq5 w7Cnq5AXYSYCVY3 = rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType());
                                                                            CJRCommonNetworkCall.VerticalId verticalId15 = CJRCommonNetworkCall.VerticalId.OAUTH;
                                                                            D7.W7Cnq5.MY3jR.eszJ2B0a(w7Cnq5AXYSYCVY3.aXYSYCVY("customType", verticalId15.toString()), false, 1, null);
                                                                            String string6 = verticalId15.toString();
                                                                            mY3jR = this;
                                                                            bundle2 = bundle;
                                                                            mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", string6);
                                                                        } else if (CWlPQz9u.eszJ2B0a(deepLinkData)) {
                                                                            Gyx10a.aXYSYCVY = CWlPQz9u.aXYSYCVY(context2, deepLinkData);
                                                                            Gyx10a.eLbhX59K = CJRCommonNetworkCall.VerticalId.MOVIES;
                                                                            D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", String.valueOf(Gyx10a.eLbhX59K)), false, 1, null);
                                                                            mY3jR = this;
                                                                            bundle2 = bundle;
                                                                            mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                                                        } else if (H8UuVVi.eszJ2B0a(deepLinkData)) {
                                                                            Gyx10a.aXYSYCVY = H8UuVVi.eLbhX59K(context2, deepLinkData);
                                                                            Gyx10a.eLbhX59K = CJRCommonNetworkCall.VerticalId.EVENT;
                                                                            D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", String.valueOf(Gyx10a.eLbhX59K)), false, 1, null);
                                                                            mY3jR = this;
                                                                            bundle2 = bundle;
                                                                            mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                                                        } else {
                                                                            bundle2 = bundle;
                                                                            if (AAnYcst.eszJ2B0a(deepLinkData)) {
                                                                                CJRCommonNetworkCall.VerticalId verticalId16 = CJRCommonNetworkCall.VerticalId.CST;
                                                                                Gyx10a.eLbhX59K = verticalId16;
                                                                                String string7 = bundle2 != null ? bundle2.getString(p497q7.SFMiYa.INTENT_EXTRA_ISSUE_TICKET_NUMBER) : null;
                                                                                Bundle mBundle = deepLinkData.getMBundle();
                                                                                if (mBundle != null) {
                                                                                    mBundle.putString(p497q7.SFMiYa.INTENT_EXTRA_ISSUE_TICKET_NUMBER, string7);
                                                                                    Unit unit2 = Unit.INSTANCE;
                                                                                }
                                                                                Gyx10a.aXYSYCVY = AAnYcst.oZ7qYn(context2, deepLinkData);
                                                                                D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", verticalId16.toString()), false, 1, null);
                                                                                String string8 = verticalId16.toString();
                                                                                mY3jR = this;
                                                                                mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", string8);
                                                                            } else {
                                                                                ZKBAd zKBAd = ZKBAd.eszJ2B0a;
                                                                                if (zKBAd.eszJ2B0a(deepLinkData)) {
                                                                                    Gyx10a.aXYSYCVY = zKBAd.osx7Pl0E(context2, deepLinkData, bundle2);
                                                                                    Gyx10a.eLbhX59K = CJRCommonNetworkCall.VerticalId.INSURANCE;
                                                                                    D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", String.valueOf(Gyx10a.eLbhX59K)), false, 1, null);
                                                                                    mY3jR = this;
                                                                                    mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                                                                } else {
                                                                                    UvR31Td uvR31Td = UvR31Td.eszJ2B0a;
                                                                                    if (uvR31Td.eszJ2B0a(deepLinkData)) {
                                                                                        Gyx10a.aXYSYCVY = uvR31Td.rJCQt16(context2, deepLinkData);
                                                                                        Gyx10a.eLbhX59K = CJRCommonNetworkCall.VerticalId.MALL;
                                                                                        D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", String.valueOf(Gyx10a.eLbhX59K)), false, 1, null);
                                                                                        mY3jR = this;
                                                                                        bundle2 = bundle;
                                                                                        mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                                                                    } else {
                                                                                        if (!XR9Xco.eszJ2B0a(deepLinkData)) {
                                                                                            W7Cnq5 w7Cnq5 = W7Cnq5.eszJ2B0a;
                                                                                            if (w7Cnq5.eszJ2B0a(deepLinkData)) {
                                                                                                Gyx10a.aXYSYCVY = w7Cnq5.aXYSYCVY(context2, deepLinkData);
                                                                                                Gyx10a.eLbhX59K = CJRCommonNetworkCall.VerticalId.CREDIT_CARD;
                                                                                                D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", String.valueOf(Gyx10a.eLbhX59K)), false, 1, null);
                                                                                                mY3jR = this;
                                                                                                bundle2 = bundle;
                                                                                                mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                                                                            } else if (QChIE25g.eszJ2B0a.eszJ2B0a(deepLinkData)) {
                                                                                                net.one97.paytm.bank.appmanager.MY3jR.C1588MY3jR c1588MY3jR7 = net.one97.paytm.bank.appmanager.MY3jR.eszJ2B0a;
                                                                                                Function1 function7 = new Function1() { // from class: net.one97.paytm.deeplink.VI3TfJlk
                                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                                    public final Object invoke(Object obj) {
                                                                                                        return Gyx10a.MY3jR.uYRSwDm(str, context, deepLinkData, rfq3aa8ZDWsfFRp, bundle, ((Boolean) obj).booleanValue());
                                                                                                    }
                                                                                                };
                                                                                                deepLinkData = deepLinkData;
                                                                                                context2 = context;
                                                                                                c1588MY3jR7.eLbhX59K(context2, function7);
                                                                                            } else {
                                                                                                context2 = context;
                                                                                                ZQB7k zQB7k = ZQB7k.eszJ2B0a;
                                                                                                if (zQB7k.eszJ2B0a(deepLinkData)) {
                                                                                                    zQB7k.aXYSYCVY(context2, deepLinkData);
                                                                                                    D7.W7Cnq5 w7Cnq5AXYSYCVY4 = rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType());
                                                                                                    CJRCommonNetworkCall.VerticalId verticalId17 = CJRCommonNetworkCall.VerticalId.PAYMENTS;
                                                                                                    D7.W7Cnq5.MY3jR.eszJ2B0a(w7Cnq5AXYSYCVY4.aXYSYCVY("customType", verticalId17.toString()), false, 1, null);
                                                                                                    bsO5Vo(deepLinkData, bundle, context2, "Handled", verticalId17.toString());
                                                                                                    return true;
                                                                                                }
                                                                                                RechargeAndUtilityDeepLinkHandler rechargeAndUtilityDeepLinkHandler = RechargeAndUtilityDeepLinkHandler.eszJ2B0a;
                                                                                                if (rechargeAndUtilityDeepLinkHandler.eszJ2B0a(context2, deepLinkData)) {
                                                                                                    Gyx10a.aXYSYCVY = rechargeAndUtilityDeepLinkHandler.oZ7qYn(context2, deepLinkData);
                                                                                                    Gyx10a.eLbhX59K = CJRCommonNetworkCall.VerticalId.RECHARGES;
                                                                                                    D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", String.valueOf(Gyx10a.eLbhX59K)), false, 1, null);
                                                                                                    mY3jR = this;
                                                                                                    bundle2 = bundle;
                                                                                                    mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                                                                                } else {
                                                                                                    BgOcqi bgOcqi = BgOcqi.eszJ2B0a;
                                                                                                    if (bgOcqi.eszJ2B0a(deepLinkData)) {
                                                                                                        Gyx10a.aXYSYCVY = bgOcqi.zDWsfFRp(context2, deepLinkData, bundle);
                                                                                                        Gyx10a.eLbhX59K = CJRCommonNetworkCall.VerticalId.PAYMENTS;
                                                                                                        D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", CJRCommonNetworkCall.VerticalId.NATIVE_SDK.toString()), false, 1, null);
                                                                                                        mY3jR = this;
                                                                                                        mY3jR.bsO5Vo(deepLinkData, bundle, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                                                                                    } else if (FtRxP0tp.eLbhX59K().eszJ2B0a(deepLinkData)) {
                                                                                                        Gyx10a.aXYSYCVY = FtRxP0tp.zDWsfFRp(context2, deepLinkData);
                                                                                                        Gyx10a.eLbhX59K = CJRCommonNetworkCall.VerticalId.PAYTM_MONEY;
                                                                                                        D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", String.valueOf(Gyx10a.eLbhX59K)), false, 1, null);
                                                                                                        mY3jR = this;
                                                                                                        bundle2 = bundle;
                                                                                                        mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                                                                                    } else {
                                                                                                        PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler = PaytmDebugDeeplinkHandler.eszJ2B0a;
                                                                                                        if (paytmDebugDeeplinkHandler.qLLw0g(context2, deepLinkData)) {
                                                                                                            JmXmcSi jmXmcSiC1pvtY = paytmDebugDeeplinkHandler.c1pvtY(context2, deepLinkData);
                                                                                                            Gyx10a.aXYSYCVY = jmXmcSiC1pvtY;
                                                                                                            Gyx10a.eLbhX59K = verticalId;
                                                                                                            D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", String.valueOf(Gyx10a.eLbhX59K)), false, 1, null);
                                                                                                            String str3 = jmXmcSiC1pvtY.aXYSYCVY() ? "Handled" : "Not Handled";
                                                                                                            mY3jR = this;
                                                                                                            bundle2 = bundle;
                                                                                                            mY3jR.bsO5Vo(deepLinkData, bundle2, context2, str3, String.valueOf(Gyx10a.eLbhX59K));
                                                                                                        } else {
                                                                                                            I1KGSb0S i1KGSb0S = I1KGSb0S.eszJ2B0a;
                                                                                                            if (i1KGSb0S.zDWsfFRp(context2, deepLinkData)) {
                                                                                                                Gyx10a.aXYSYCVY = i1KGSb0S.rjljd6i(context2, deepLinkData);
                                                                                                                Gyx10a.eLbhX59K = verticalId;
                                                                                                                D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", String.valueOf(Gyx10a.eLbhX59K)), false, 1, null);
                                                                                                                mY3jR = this;
                                                                                                                bundle2 = bundle;
                                                                                                                mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                                                                                            } else {
                                                                                                                PNhZ1c pNhZ1c = PNhZ1c.eszJ2B0a;
                                                                                                                if (pNhZ1c.eszJ2B0a(deepLinkData)) {
                                                                                                                    Gyx10a.aXYSYCVY = pNhZ1c.aXYSYCVY(context2, deepLinkData);
                                                                                                                    Gyx10a.eLbhX59K = CJRCommonNetworkCall.VerticalId.PAYTM_UPDATES;
                                                                                                                    D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", String.valueOf(Gyx10a.eLbhX59K)), false, 1, null);
                                                                                                                    mY3jR = this;
                                                                                                                    bundle2 = bundle;
                                                                                                                    mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                                                                                                } else {
                                                                                                                    ChatDeepLinkHandler chatDeepLinkHandler = ChatDeepLinkHandler.eszJ2B0a;
                                                                                                                    if (chatDeepLinkHandler.osx7Pl0E(deepLinkData)) {
                                                                                                                        if (bundle != null) {
                                                                                                                            deepLinkData.setMBundle(bundle);
                                                                                                                        }
                                                                                                                        Gyx10a.aXYSYCVY = chatDeepLinkHandler.eImdmIyv(context2, deepLinkData);
                                                                                                                        CJRCommonNetworkCall.VerticalId verticalId18 = CJRCommonNetworkCall.VerticalId.CHAT;
                                                                                                                        Gyx10a.eLbhX59K = verticalId18;
                                                                                                                        D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", verticalId18.toString()), false, 1, null);
                                                                                                                        String string9 = verticalId18.toString();
                                                                                                                        mY3jR = this;
                                                                                                                        mY3jR.bsO5Vo(deepLinkData, bundle, context2, "Handled", string9);
                                                                                                                    } else {
                                                                                                                        EY5bX eY5bX = EY5bX.eszJ2B0a;
                                                                                                                        if (eY5bX.eszJ2B0a(deepLinkData)) {
                                                                                                                            Gyx10a.aXYSYCVY = eY5bX.eLbhX59K(context2, deepLinkData);
                                                                                                                            Gyx10a.eLbhX59K = CJRCommonNetworkCall.VerticalId.INSURANCE;
                                                                                                                            D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", String.valueOf(Gyx10a.eLbhX59K)), false, 1, null);
                                                                                                                            mY3jR = this;
                                                                                                                            bundle2 = bundle;
                                                                                                                            mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                                                                                                        } else {
                                                                                                                            KpPYc30 kpPYc30 = KpPYc30.eszJ2B0a;
                                                                                                                            if (kpPYc30.eszJ2B0a(deepLinkData)) {
                                                                                                                                Gyx10a.aXYSYCVY = kpPYc30.aXYSYCVY(context2, deepLinkData);
                                                                                                                                CJRCommonNetworkCall.VerticalId verticalId19 = CJRCommonNetworkCall.VerticalId.PAYTM_FIRST;
                                                                                                                                Gyx10a.eLbhX59K = verticalId19;
                                                                                                                                D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", verticalId19.toString()), false, 1, null);
                                                                                                                                mY3jR = this;
                                                                                                                                bundle2 = bundle;
                                                                                                                                mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                                                                                                            } else {
                                                                                                                                FjjWA4N fjjWA4N = FjjWA4N.eszJ2B0a;
                                                                                                                                if (fjjWA4N.eszJ2B0a(deepLinkData)) {
                                                                                                                                    Gyx10a.aXYSYCVY = fjjWA4N.aXYSYCVY(context2, deepLinkData);
                                                                                                                                    CJRCommonNetworkCall.VerticalId verticalId20 = CJRCommonNetworkCall.VerticalId.SMS;
                                                                                                                                    Gyx10a.eLbhX59K = verticalId20;
                                                                                                                                    D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", verticalId20.toString()), false, 1, null);
                                                                                                                                    String string10 = verticalId20.toString();
                                                                                                                                    mY3jR = this;
                                                                                                                                    bundle2 = bundle;
                                                                                                                                    mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", string10);
                                                                                                                                } else {
                                                                                                                                    XbU7b xbU7b = XbU7b.eszJ2B0a;
                                                                                                                                    if (xbU7b.eszJ2B0a(deepLinkData)) {
                                                                                                                                        Gyx10a.aXYSYCVY = xbU7b.aXYSYCVY(context2, deepLinkData);
                                                                                                                                        Gyx10a.eLbhX59K = verticalId;
                                                                                                                                        D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", String.valueOf(Gyx10a.eLbhX59K)), false, 1, null);
                                                                                                                                        mY3jR = this;
                                                                                                                                        bundle2 = bundle;
                                                                                                                                        mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                                                                                                                    } else {
                                                                                                                                        ROakya rOakya = ROakya.eszJ2B0a;
                                                                                                                                        if (rOakya.eszJ2B0a(deepLinkData)) {
                                                                                                                                            JmXmcSi jmXmcSiDUI84 = rOakya.dUI84(context2, deepLinkData);
                                                                                                                                            Gyx10a.eLbhX59K = verticalId;
                                                                                                                                            Gyx10a.aXYSYCVY = jmXmcSiDUI84;
                                                                                                                                            String str4 = jmXmcSiDUI84.aXYSYCVY() ? "Handled" : "Not Handled";
                                                                                                                                            CJRCommonNetworkCall.VerticalId verticalId21 = Gyx10a.eLbhX59K;
                                                                                                                                            if (verticalId21 == null || (str2 = verticalId21.value) == null) {
                                                                                                                                                str2 = "";
                                                                                                                                            }
                                                                                                                                            bsO5Vo(deepLinkData, bundle, context2, str4, str2);
                                                                                                                                        } else {
                                                                                                                                            VaiTyLF vaiTyLF = VaiTyLF.eszJ2B0a;
                                                                                                                                            if (vaiTyLF.aXYSYCVY(deepLinkData)) {
                                                                                                                                                Gyx10a.aXYSYCVY = vaiTyLF.ivfTYNl(context2, deepLinkData);
                                                                                                                                                CJRCommonNetworkCall.VerticalId verticalId22 = CJRCommonNetworkCall.VerticalId.f809H5;
                                                                                                                                                Gyx10a.eLbhX59K = verticalId22;
                                                                                                                                                D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", verticalId22.toString()), false, 1, null);
                                                                                                                                                String string11 = verticalId22.toString();
                                                                                                                                                mY3jR = this;
                                                                                                                                                bundle2 = bundle;
                                                                                                                                                mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", string11);
                                                                                                                                            } else {
                                                                                                                                                GMtmhHQ gMtmhHQ = GMtmhHQ.eszJ2B0a;
                                                                                                                                                if (gMtmhHQ.zDWsfFRp(deepLinkData)) {
                                                                                                                                                    JmXmcSi jmXmcSiOsx7Pl0E = gMtmhHQ.osx7Pl0E(context2, deepLinkData, bundle);
                                                                                                                                                    Gyx10a.aXYSYCVY = jmXmcSiOsx7Pl0E;
                                                                                                                                                    Gyx10a.eLbhX59K = verticalId;
                                                                                                                                                    D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", String.valueOf(Gyx10a.eLbhX59K)), false, 1, null);
                                                                                                                                                    String str5 = jmXmcSiOsx7Pl0E.aXYSYCVY() ? "Handled" : "Not Handled";
                                                                                                                                                    mY3jR = this;
                                                                                                                                                    mY3jR.bsO5Vo(deepLinkData, bundle, context2, str5, String.valueOf(Gyx10a.eLbhX59K));
                                                                                                                                                } else {
                                                                                                                                                    BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                                                                                                                                                    if (bcXKTU.eszJ2B0a(deepLinkData)) {
                                                                                                                                                        JmXmcSi jmXmcSiAXYSYCVY = bcXKTU.aXYSYCVY(context2, deepLinkData);
                                                                                                                                                        Gyx10a.aXYSYCVY = jmXmcSiAXYSYCVY;
                                                                                                                                                        Gyx10a.eLbhX59K = CJRCommonNetworkCall.VerticalId.NOTIFICATION_SDK;
                                                                                                                                                        D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", String.valueOf(Gyx10a.eLbhX59K)), false, 1, null);
                                                                                                                                                        String str6 = jmXmcSiAXYSYCVY.aXYSYCVY() ? "Handled" : "Not Handled";
                                                                                                                                                        mY3jR = this;
                                                                                                                                                        bundle2 = bundle;
                                                                                                                                                        mY3jR.bsO5Vo(deepLinkData, bundle2, context2, str6, String.valueOf(Gyx10a.eLbhX59K));
                                                                                                                                                    } else {
                                                                                                                                                        Gyx10a.eLbhX59K = CJRCommonNetworkCall.VerticalId.PAYTM_UPDATES;
                                                                                                                                                        String strValueOf = String.valueOf(Gyx10a.eLbhX59K);
                                                                                                                                                        if (deepLinkData.getMDeepLinkUrl() != null && (mDeepLinkUrl3 = deepLinkData.getMDeepLinkUrl()) != null && mDeepLinkUrl3.length() != 0 && !"open".equals(deepLinkData.getMUrlType()) && !"p.paytm.me".equals(deepLinkData.getMUrlType()) && !"paytm.onelink.me".equals(deepLinkData.getMUrlType())) {
                                                                                                                                                            i1KGSb0S.zPJpxWz(context2);
                                                                                                                                                            Gyx10a.aXYSYCVY = new JmXmcSi.MY3jR("Play store update screen open");
                                                                                                                                                            mY3jR = this;
                                                                                                                                                            bundle2 = bundle;
                                                                                                                                                            mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", strValueOf);
                                                                                                                                                            context2 = context;
                                                                                                                                                        } else if (deepLinkData.getMDeepLinkUrl() == null || (mDeepLinkUrl2 = deepLinkData.getMDeepLinkUrl()) == null || mDeepLinkUrl2.length() == 0 || "p.paytm.me".equals(deepLinkData.getMUrlType()) || "paytm.onelink.me".equals(deepLinkData.getMUrlType())) {
                                                                                                                                                            mY3jR = this;
                                                                                                                                                            context2 = context;
                                                                                                                                                            bundle2 = bundle;
                                                                                                                                                        } else {
                                                                                                                                                            Gyx10a.aXYSYCVY = new JmXmcSi.MY3jR("Not handled by any vertical");
                                                                                                                                                            mY3jR = this;
                                                                                                                                                            context2 = context;
                                                                                                                                                            bundle2 = bundle;
                                                                                                                                                            mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Not-Handled", strValueOf);
                                                                                                                                                        }
                                                                                                                                                        D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", strValueOf), false, 1, null);
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            mY3jR.oyaOvpOs(context2, deepLinkData, bundle2, jg4Z0Io9);
                                                                                            return z10;
                                                                                        }
                                                                                        Gyx10a.aXYSYCVY = XR9Xco.zDWsfFRp(context2, deepLinkData);
                                                                                        Gyx10a.eLbhX59K = CJRCommonNetworkCall.VerticalId.EDUCATION;
                                                                                        D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", String.valueOf(Gyx10a.eLbhX59K)), false, 1, null);
                                                                                        mY3jR = this;
                                                                                        bundle2 = bundle;
                                                                                        mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", String.valueOf(Gyx10a.eLbhX59K));
                                                                                    }
                                                                                }
                                                                                bundle2 = bundle;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        if (GU39Hcg.eszJ2B0a.eszJ2B0a(context2, deepLinkData)) {
                                                            rfq3aa8ZDWsfFRp.osx7Pl0E();
                                                            return true;
                                                        }
                                                        Gyx10a.aXYSYCVY = ZIAa4n.eLbhX59K(context2, deepLinkData.getMDeepLinkUrl(), deepLinkData);
                                                        CJRCommonNetworkCall.VerticalId verticalId23 = CJRCommonNetworkCall.VerticalId.SCAN_AND_PAY;
                                                        Gyx10a.eLbhX59K = verticalId23;
                                                        D7.W7Cnq5.MY3jR.eszJ2B0a(rfq3aa8ZDWsfFRp.aXYSYCVY("webLink", deepLinkData.getMDeepLinkUrl()).aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, deepLinkData.getMUrlType()).aXYSYCVY("customType", verticalId23.toString()), false, 1, null);
                                                        String string12 = verticalId23.toString();
                                                        mY3jR = this;
                                                        bundle2 = bundle;
                                                        mY3jR.bsO5Vo(deepLinkData, bundle2, context2, "Handled", string12);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                net.one97.paytm.bank.appmanager.MY3jR.C1588MY3jR c1588MY3jR8 = net.one97.paytm.bank.appmanager.MY3jR.eszJ2B0a;
                                Function1 function8 = new Function1() { // from class: net.one97.paytm.deeplink.HicDZW
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Gyx10a.MY3jR.yxejkub(str, context, deepLinkData, rfq3aa8ZDWsfFRp, bundle, ((Boolean) obj).booleanValue());
                                    }
                                };
                                deepLinkData = deepLinkData;
                                context2 = context;
                                c1588MY3jR8.eLbhX59K(context2, function8);
                            }
                            mY3jR = this;
                            bundle2 = bundle;
                        }
                        context2 = context;
                    }
                }
            }
            z10 = true;
            mY3jR.oyaOvpOs(context2, deepLinkData, bundle2, jg4Z0Io9);
            return z10;
        }

        public MY3jR() {
        }

        public final boolean n84TFkA9(Bundle bundle) {
            Objects.toString(bundle);
            if (bundle == null) {
                return true;
            }
            if (bundle.containsKey(p497q7.SFMiYa.KEY_DEEPLINK_IS_INTERNAL) && !bundle.getBoolean(p497q7.SFMiYa.KEY_DEEPLINK_IS_INTERNAL)) {
                return false;
            }
            String str = COsHXoE.qni;
            if (bundle.containsKey(str) && bundle.getBoolean(str)) {
                return false;
            }
            if (!bundle.containsKey("isGalleryScan") || !bundle.getBoolean("isGalleryScan")) {
                return true;
            }
            return false;
        }
    }
}
