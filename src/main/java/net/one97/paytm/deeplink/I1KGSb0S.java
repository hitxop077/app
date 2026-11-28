package net.one97.paytm.deeplink;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.paytm.network.CJRCommonNetworkCall;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.AJREmbedWebView;
import net.one97.paytm.AJROrderSummaryActivity;
import net.one97.paytm.AJRUpdateMessage;
import net.one97.paytm.AJRWebViewActivity;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.dynamic.module.h5sdk.PaytmH5GtmDataLoader;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;
import net.one97.paytm.quickpay.activity.PaymentReminderCreationActivity;
import net.one97.paytm.quickpay.activity.QuickPayDeeplinkActivity;
import net.one97.paytm.quickpay.activity.QuickViewAll;
import net.one97.paytm.savedPaymentItem.AJRBiometricCardPaymentsActivity;
import net.one97.paytm.savedPaymentItem.AJRSavedPaymentActivity;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;
import net.one97.paytm.utils.KPH7ZX6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class I1KGSb0S {
    public static final I1KGSb0S eszJ2B0a = new I1KGSb0S();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements qe.HicDZW.AAnYcst {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ Context eszJ2B0a;
        public final /* synthetic */ String zDWsfFRp;

        public AAnYcst(Context context, boolean z10, String str, String str2) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = z10;
            this.eLbhX59K = str;
            this.zDWsfFRp = str2;
        }

        @Override // qe.HicDZW.AAnYcst
        public void eszJ2B0a(boolean z10) {
            if (!z10) {
                I1KGSb0S.eszJ2B0a.q1ORKN(this.eszJ2B0a, "lang_change_failed", this.eLbhX59K, this.zDWsfFRp);
                return;
            }
            p563se.GU39Hcg.eszJ2B0a.aXYSYCVY();
            Thread.currentThread().getName();
            this.eszJ2B0a.getClass();
            if (this.aXYSYCVY) {
                Context context = this.eszJ2B0a;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context).recreate();
            }
            I1KGSb0S.eszJ2B0a.q1ORKN(this.eszJ2B0a, "lang_change_successful", this.eLbhX59K, this.zDWsfFRp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ClickableSpan {
        public final /* synthetic */ DeepLinkData njNibPNp;
        public final /* synthetic */ Context vo5p9AUA;

        public MY3jR(DeepLinkData deepLinkData, Context context) {
            this.njNibPNp = deepLinkData;
            this.vo5p9AUA = context;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            this.vo5p9AUA.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.njNibPNp.getMFormattedUrl())));
        }
    }

    public static final void ivfTYNl(net.one97.paytm.design.element.VaiTyLF vaiTyLF, Context context, String str, DeepLinkData deepLinkData, View view) {
        String str2 = vaiTyLF.getIsCheckboxChecked() ? "always" : "";
        I1KGSb0S i1KGSb0S = eszJ2B0a;
        i1KGSb0S.qLLw0g(context, "embedded_consent_dialog", "url_permission_screen", p497q7.SFMiYa.PUSH_GOLD_PROCEED, str2, str, "");
        if (vaiTyLF.getIsCheckboxChecked()) {
            i1KGSb0S.yxejkub(context, true);
        }
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(deepLinkData.getMFormattedUrl())));
        vaiTyLF.dismiss();
    }

    public static final void osx7Pl0E(Context context, String str, net.one97.paytm.design.element.VaiTyLF vaiTyLF, View view) {
        eszJ2B0a.qLLw0g(context, "embedded_consent_dialog", "url_permission_screen", DirectFormItemType.CANCEL, "", str, "");
        vaiTyLF.dismiss();
    }

    public final boolean dUI84(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C6.AAnYcst.aXYSYCVY.osx7Pl0E(context, CJRCommonNetworkCall.VerticalId.JARVIS).qLLw0g(p497q7.SFMiYa.ONE_TIME_DIALOGUE_CHECKED_FOR_EMBEDDED_DEEPLINK, false, true);
    }

    public final String oZ7qYn(String str) {
        return str == null ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : str;
    }

    public final void q1ORKN(Context context, String eventAction, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        try {
            qLLw0g(context, ((Activity) context).getClass().getSimpleName(), "instant_lang_update", eventAction, str == null ? "" : str, "", str2 == null ? "" : str2);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void qLLw0g(Context context, String screenName, String eventCategory, String eventAction, String eventLabel, String eventLabel1, String eventLabel2) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        Intrinsics.checkNotNullParameter(eventLabel1, "eventLabel1");
        Intrinsics.checkNotNullParameter(eventLabel2, "eventLabel2");
        HashMap map = new HashMap();
        map.put("event_category", eventCategory);
        map.put("event_action", eventAction);
        map.put("event_label", eventLabel);
        map.put(SDKConstants.EVENT_KEY_EVENT_LABEL1, eventLabel1);
        map.put("event_label2", eventLabel2);
        net.one97.paytm.gtm.LNd998w.qTUhfZ(context, "custom_event", screenName, map, "JARVIS");
    }

    public final JmXmcSi rjljd6i(Context context, DeepLinkData deepLinkData) {
        String deeplink;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        String utmSource = null;
        if (StringsKt.equals$default(deepLinkData.getUrlType(), "external", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "embed", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_WEEX_OFFER, false, 2, null)) {
            if (p480pl.MY3jR.zPJpxWz() || !(StringsKt.contains$default((CharSequence) String.valueOf(deepLinkData.getMDeepLinkUrl()), (CharSequence) "paytmmp://pay-scanqr", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) String.valueOf(deepLinkData.getMDeepLinkUrl()), (CharSequence) "paytmmp://cash_wallet", false, 2, (Object) null))) {
                return new JmXmcSi.MY3jR("Call from : JarvisDeeplinkhandler, URL Type is external, embed, weexoffer:" + oZ7qYn(deepLinkData.getUrlType()));
            }
            throw new IllegalStateException("This is an intentional crash, please reach out to CORE Team member, with reproducible steps: " + oZ7qYn(deepLinkData.getUrlType()));
        }
        CJRHomePageItem cJRHomePageItemIvfTYNl = net.one97.paytm.utils.XbU7b.ivfTYNl(context, deepLinkData.getMDeepLinkUrl());
        if (StringsKt.equals$default(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_INTERNAL, false, 2, null) && StringsKt.equals$default(deepLinkData.getMFeatureType(), p497q7.SFMiYa.FEATURE_TYPE_FORCE_APP_UPDATE, false, 2, null)) {
            Intent intent = new Intent(context, (Class<?>) AJRUpdateMessage.class);
            intent.setFlags(268435456);
            context.startActivity(new Intent(intent));
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_CHANGE_LANGUAGE, true)) {
            p745yi.MY3jR.aXYSYCVY(context, "paytmmp://mini-app?aId=940542f833d04ec0a712172bb1ca6ea2&data=eyJwYXJhbXMiOiI/bGFuZGluZz10cnVlIiwicGF0aCI6Ii9oNXNldHRpbmdzL3YxL2luZGV4Lmh0bWwjL3NldHRpbmdzL3ByZWZlcnJlZC1sYW5ndWFnZSJ9");
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_PAYMENT_REMINDER, true)) {
            context.startActivity(new Intent(new Intent(context, (Class<?>) QuickViewAll.class)));
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals$default(deepLinkData.getUrlType(), "embed", false, 2, null)) {
            return new JmXmcSi.MY3jR("URL type embed");
        }
        if (StringsKt.equals$default(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_MP_EMBED, false, 2, null)) {
            Intent intent2 = new Intent(context, (Class<?>) AJRWebViewActivity.class);
            intent2.setFlags(268435456);
            context.startActivity(new Intent(intent2));
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals$default(deepLinkData.getUrlType(), "order_summary", false, 2, null)) {
            if (TextUtils.isEmpty(net.one97.paytm.utils.O0DWnU.oZ7qYn(context))) {
                return new JmXmcSi.MY3jR("Empty sso token");
            }
            Intent intent3 = new Intent(context, (Class<?>) AJROrderSummaryActivity.class);
            intent3.setFlags(268435456);
            context.startActivity(new Intent(intent3));
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals$default(deepLinkData.getUrlType(), "saved_card", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_ADD_CARD, false, 2, null)) {
            if (TextUtils.isEmpty(net.one97.paytm.utils.O0DWnU.oZ7qYn(context))) {
                return new JmXmcSi.MY3jR("Empty sso token");
            }
            PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
            Intent intent4 = new Intent(context, (Class<?>) AJRSavedPaymentActivity.class);
            intent4.setFlags(268435456);
            context.startActivity(new Intent(intent4));
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals$default(deepLinkData.getUrlType(), "biometric_settings", false, 2, null)) {
            if (TextUtils.isEmpty(net.one97.paytm.utils.O0DWnU.oZ7qYn(context))) {
                return new JmXmcSi.MY3jR("Empty sso token");
            }
            PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
            Intent intent5 = new Intent(context, (Class<?>) AJRBiometricCardPaymentsActivity.class);
            intent5.setFlags(268435456);
            context.startActivity(new Intent(intent5));
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals$default(deepLinkData.getUrlType(), "myprofile", false, 2, null)) {
            p745yi.MY3jR.aXYSYCVY(context, p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(context, "myprofileMiniAppDeeplinkUrl"));
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals$default(deepLinkData.getUrlType(), "profile", false, 2, null)) {
            if (TextUtils.isEmpty(net.one97.paytm.utils.O0DWnU.oZ7qYn(context))) {
                return new JmXmcSi.MY3jR("Empty sso token");
            }
            p745yi.MY3jR.aXYSYCVY(context, "paytmmp://mini-app?aId=c16ff022b4bd1378ca02214ec26e41250ed5b542&data=eyJwYXJhbXMiOiIiLCJwYXRoIjoiL2g1LXNldHRpbmdzdnVlL3YyL2luZGV4Lmh0bWwjL2g1LXNldHRpbmdzL3Byb2ZpbGUtcGFnZSIsInNwYXJhbXMiOnsic2hvd1RpdGxlQmFyIjp0cnVlLCJkZWZhdWx0VGl0bGUiOiJQcm9maWxlIn19&url=https://webappsstatic.paytm.com");
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals$default(deepLinkData.getUrlType(), "mall", false, 2, null)) {
            context.startActivity(new Intent(context, (Class<?>) AJRWebViewActivity.class));
            Intent intentELbhX59K = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(context);
            intentELbhX59K.setFlags(268435456);
            intentELbhX59K.putExtra("resultant fragment type", "mall");
            context.startActivity(intentELbhX59K);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals$default(deepLinkData.getUrlType(), "ae_embed", false, 2, null)) {
            context.startActivity(new Intent(context, (Class<?>) AJREmbedWebView.class));
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals(deepLinkData.getUrlType(), "signin_profile", true)) {
            Intent intent6 = new Intent(context, (Class<?>) AJRAuthActivity.class);
            Bundle mBundle = deepLinkData.getMBundle();
            intent6.putExtra(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, mBundle != null ? mBundle.getBoolean(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN) : false);
            intent6.putExtra("redirectVertical", "login_signup");
            if (cJRHomePageItemIvfTYNl != null && !TextUtils.isEmpty(cJRHomePageItemIvfTYNl.getUtmSource())) {
                utmSource = cJRHomePageItemIvfTYNl.getUtmSource();
            }
            intent6.putExtra("utmsource", utmSource);
            context.startActivity(intent6);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals(deepLinkData.getUrlType(), "payment_bank", true)) {
            Intent intentELbhX59K2 = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(context);
            Bundle bundle = new Bundle();
            bundle.putSerializable("extra_home_data", cJRHomePageItemIvfTYNl);
            bundle.putString("origin", "deeplinking");
            intentELbhX59K2.putExtra("is_deep_linking_data", true);
            intentELbhX59K2.putExtra("resultant activity_bundle", bundle);
            context.startActivity(intentELbhX59K2);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_EDC, true)) {
            String stringFromGTM = p454op.AAnYcst.zDWsfFRp().getStringFromGTM(ScanPayGtmKeys.KEY_MT_EDCPOS_AID, "acc9f3a784734bb2aafddc4c0b00a379");
            String stringFromGTM2 = p454op.AAnYcst.zDWsfFRp().getStringFromGTM(ScanPayGtmKeys.KEY_MT_EDCPOS_STATIC_URL, "https://staticpg.paytm.in/edc-reward-qr/");
            Uri uri = Uri.parse(deepLinkData.getMDeepLinkUrl());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            Bundle bundle2 = new Bundle();
            bundle2.putString(p497q7.SFMiYa.EDC_ACQUIRMENT_ID, uri.getQueryParameter(p497q7.SFMiYa.EDC_ACQUIRMENT_ID));
            bundle2.putString(p497q7.SFMiYa.EDC_TID, uri.getQueryParameter(p497q7.SFMiYa.EDC_TID));
            bundle2.putString("mid", uri.getQueryParameter("mid"));
            bundle2.putString("dsn", uri.getQueryParameter("dsn"));
            bundle2.putBoolean("showTitleBar", false);
            bundle2.putBoolean("showBackButton", false);
            p454op.AAnYcst.zDWsfFRp().launchH5Page(context, stringFromGTM, stringFromGTM2, bundle2);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_PAYMENT_REMINDER, true)) {
            context.startActivity(new Intent(context, (Class<?>) PaymentReminderCreationActivity.class));
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_QUICK_PAY, true)) {
            Intent intent7 = new Intent(context, (Class<?>) QuickPayDeeplinkActivity.class);
            intent7.putExtra("id", cJRHomePageItemIvfTYNl != null ? cJRHomePageItemIvfTYNl.getSsId() : null);
            intent7.setFlags(268435456);
            context.startActivity(intent7);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_FLYOUT, true)) {
            if (cJRHomePageItemIvfTYNl == null || (deeplink = cJRHomePageItemIvfTYNl.getDeeplink()) == null || !StringsKt.contains$default((CharSequence) deeplink, (CharSequence) "targetPage=home", false, 2, (Object) null)) {
                return new JmXmcSi.MY3jR("Unsupported flyout deeplink");
            }
            Intent intentELbhX59K3 = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(context);
            intentELbhX59K3.putExtra(p497q7.SFMiYa.INTENT_EXTRA_KEY_ACTION, p497q7.SFMiYa.INTENT_EXTRA_OPEN_DRAWER);
            context.startActivity(intentELbhX59K3);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (!StringsKt.equals$default(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_P4B_MERCHANT_LOAN, false, 2, null) && !StringsKt.startsWith$default(String.valueOf(deepLinkData.getMDeepLinkUri()), "paytmba", false, 2, (Object) null)) {
            if (StringsKt.equals$default(deepLinkData.getUrlType(), "debug_setting_query_param", false, 2, null)) {
                Jc.AAnYcst.eszJ2B0a.eszJ2B0a(deepLinkData.getMDeepLinkUrl(), context);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (!StringsKt.equals$default(deepLinkData.getUrlType(), "set_language", false, 2, null)) {
                return StringsKt.equals$default(deepLinkData.getUrlType(), "open", false, 2, null) ? new JmXmcSi.MY3jR("URL type branch open") : new JmXmcSi.MY3jR("Unknown deeplink url type");
            }
            uTIfLNK0(context, deepLinkData.getMDeepLinkUri());
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        Intent intent8 = new Intent("android.intent.action.VIEW", deepLinkData.getMDeepLinkUri());
        if (intent8.resolveActivity(context.getPackageManager()) != null) {
            intent8.addFlags(268435456);
            context.startActivity(intent8);
        } else {
            Intent intent9 = new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/apps/details?id=com.paytm.business"));
            intent9.addFlags(268435456);
            context.startActivity(intent9);
        }
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    public final void uTIfLNK0(Context context, Uri uri) {
        String str;
        if (uri != null) {
            try {
                List<String> queryParameters = uri.getQueryParameters("locale");
                if (queryParameters != null) {
                    str = (String) CollectionsKt.lastOrNull((List) queryParameters);
                } else {
                    str = null;
                }
            } catch (Exception unused) {
                return;
            }
        } else {
            str = null;
        }
        String queryParameter = uri != null ? uri.getQueryParameter("page_refresh") : null;
        boolean z10 = queryParameter != null ? Boolean.parseBoolean(queryParameter) : true;
        String strELbhX59K = p497q7.BgOcqi.eLbhX59K(context);
        if (!TextUtils.isEmpty(str) && !StringsKt.equals(strELbhX59K, str, true) && p497q7.BgOcqi.oZ7qYn(str)) {
            AAnYcst aAnYcst = new AAnYcst(context, z10, str, strELbhX59K);
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            p503qe.HicDZW hicDZW = new p503qe.HicDZW(aAnYcst, (Activity) context, new p503qe.JQAVH() { // from class: net.one97.paytm.deeplink.RNKsLmd
                @Override // p503qe.JQAVH
                public final void eszJ2B0a(boolean z11, boolean z12) {
                    I1KGSb0S.uYRSwDm(z11, z12);
                }
            });
            hicDZW.jdF33N(((FragmentActivity) context).getSupportFragmentManager());
            hicDZW.fk0tr(str);
            q1ORKN(context, "lang_change_initiated", str, strELbhX59K);
        }
    }

    public final void yxejkub(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        C6.AAnYcst.aXYSYCVY.osx7Pl0E(context, CJRCommonNetworkCall.VerticalId.JARVIS).eImdmIyv(p497q7.SFMiYa.ONE_TIME_DIALOGUE_CHECKED_FOR_EMBEDDED_DEEPLINK, z10, true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean zDWsfFRp(final Context context, final DeepLinkData deepLinkData) throws UnsupportedEncodingException {
        TextView textView;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        deepLinkData.getMUrlType();
        deepLinkData.getMFormattedUrlType();
        deepLinkData.getMFormattedUrl();
        String mUrlType = deepLinkData.getMUrlType();
        if (mUrlType != null) {
            switch (mUrlType.hashCode()) {
                case -2037733451:
                    if (mUrlType.equals("order_summary")) {
                        return true;
                    }
                    break;
                case -1987651947:
                    if (mUrlType.equals("set_language")) {
                        return true;
                    }
                    break;
                case -1820761141:
                    if (mUrlType.equals("external")) {
                        NUIvmoc nUIvmoc = NUIvmoc.eszJ2B0a;
                        nUIvmoc.rjljd6i(context, deepLinkData);
                        if (TextUtils.isEmpty(deepLinkData.getMFormattedUrl()) && TextUtils.isEmpty(deepLinkData.getMFormattedDeeplink())) {
                            return false;
                        }
                        deepLinkData.getMFormattedUrlType();
                        deepLinkData.getMFormattedUrl();
                        try {
                            if (StringsKt.equals$default(deepLinkData.getMFormattedUrlType(), "external", false, 2, null)) {
                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(deepLinkData.getMFormattedUrl()));
                                intent.addFlags(268435456);
                                context.startActivity(intent);
                            } else {
                                String mOriginalUrl = deepLinkData.getMOriginalUrl();
                                Gyx10a.MY3jR.qLLw0g(Gyx10a.eszJ2B0a, context, deepLinkData.getMFormattedDeeplink(), mOriginalUrl != null ? nUIvmoc.osx7Pl0E(mOriginalUrl) : null, null, 8, null);
                            }
                        } catch (Exception e10) {
                            e10.getMessage();
                        }
                        return true;
                    }
                    break;
                case -1498372469:
                    if (mUrlType.equals(p497q7.SFMiYa.URL_TYPE_PAYMENT_REMINDER)) {
                        return true;
                    }
                    break;
                case -1271338501:
                    if (mUrlType.equals(p497q7.SFMiYa.URL_TYPE_FLYOUT)) {
                        return true;
                    }
                    break;
                case -1236338706:
                    if (mUrlType.equals(p497q7.SFMiYa.URL_TYPE_ADD_CARD)) {
                        return true;
                    }
                    break;
                case -1094525428:
                    if (mUrlType.equals("signin_profile")) {
                        return true;
                    }
                    break;
                case -1077105972:
                    if (mUrlType.equals(p497q7.SFMiYa.URL_TYPE_QUICK_PAY)) {
                        return true;
                    }
                    break;
                case -763938680:
                    if (mUrlType.equals(p497q7.SFMiYa.URL_TYPE_MP_EMBED)) {
                        return true;
                    }
                    break;
                case -497491755:
                    if (mUrlType.equals("payment_bank")) {
                        return true;
                    }
                    break;
                case -486141186:
                    if (mUrlType.equals("ae_embed")) {
                        return true;
                    }
                    break;
                case -397987894:
                    if (mUrlType.equals("biometric_settings")) {
                        return true;
                    }
                    break;
                case -309425751:
                    if (mUrlType.equals("profile")) {
                        return true;
                    }
                    break;
                case -155866469:
                    if (mUrlType.equals(p497q7.SFMiYa.URL_TYPE_LUCKY_LIFAFA)) {
                        return true;
                    }
                    break;
                case 3343892:
                    if (mUrlType.equals("mall")) {
                        return true;
                    }
                    break;
                case 3417674:
                    if (mUrlType.equals("open")) {
                        return true;
                    }
                    break;
                case 96620249:
                    if (mUrlType.equals("embed")) {
                        NUIvmoc.eszJ2B0a.rjljd6i(context, deepLinkData);
                        if (TextUtils.isEmpty(deepLinkData.getMFormattedUrl())) {
                            return false;
                        }
                        if (!KPH7ZX6.eszJ2B0a(deepLinkData.getMFormattedUrl(), "JarvisDeepLinkHandler : 84", deepLinkData)) {
                            return true;
                        }
                        final String mFormattedUrl = deepLinkData.getMFormattedUrl();
                        if (mFormattedUrl == null) {
                            return false;
                        }
                        if (p497q7.Lx1jI.lJEvO(mFormattedUrl, PaytmH5GtmDataLoader.getInstance().getAppManagerData("intEmbed"), PaytmH5GtmDataLoader.getInstance().getAppManagerData("extEmbed"))) {
                            Intent intent2 = new Intent(context, (Class<?>) AJREmbedWebView.class);
                            intent2.setFlags(268435456);
                            try {
                                Intrinsics.checkNotNull(intent2.putExtra("title", Uri.parse(mFormattedUrl).getQueryParameter("title")));
                            } catch (Exception e11) {
                                e11.getMessage();
                            }
                            intent2.putExtra("url", mFormattedUrl);
                            context.startActivity(intent2);
                            break;
                        } else {
                            I1KGSb0S i1KGSb0S = eszJ2B0a;
                            if (i1KGSb0S.dUI84(context)) {
                                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(deepLinkData.getMFormattedUrl())));
                            } else {
                                i1KGSb0S.qLLw0g(context, "embedded_consent_dialog", "url_permission_screen", "url_navigation_permission_shown", "", mFormattedUrl, "");
                                String strQCP0O = p497q7.Lx1jI.qCP0O(mFormattedUrl);
                                if (strQCP0O == null) {
                                    strQCP0O = "";
                                }
                                String str = strQCP0O;
                                SpannableString spannableString = new SpannableString(str + " " + context.getString(R.string.message_will_open_in_an_external_browser));
                                MY3jR mY3jR = new MY3jR(deepLinkData, context);
                                Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) spannableString, str, 0, false, 6, (Object) null));
                                if (numValueOf.intValue() < 0) {
                                    numValueOf = null;
                                }
                                int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                                Integer numValueOf2 = iIntValue >= 0 ? Integer.valueOf(str.length() + iIntValue) : null;
                                int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 0;
                                spannableString.setSpan(mY3jR, iIntValue, iIntValue2, 33);
                                spannableString.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.color_00b8f5)), iIntValue, iIntValue2, 33);
                                boolean zMK94T = GTMLoader.pGHyP().mK94T("embed_bs_cbox", true);
                                final net.one97.paytm.design.element.VaiTyLF vaiTyLF = new net.one97.paytm.design.element.VaiTyLF();
                                String string = context.getString(R.string.title_you_are_leaving_paytm);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                vaiTyLF.nZA6mbkU(string);
                                vaiTyLF.zQo6G(spannableString);
                                if (zMK94T) {
                                    String string2 = context.getString(R.string.on_time_confirmation_checkbox);
                                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                    vaiTyLF.tGEOvI2(string2);
                                }
                                String string3 = context.getString(R.string.f3883ok);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                vaiTyLF.eKMa02P(string3, new View.OnClickListener() { // from class: net.one97.paytm.deeplink.Qq2TyU2J
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        I1KGSb0S.ivfTYNl(vaiTyLF, context, mFormattedUrl, deepLinkData, view);
                                    }
                                });
                                String string4 = context.getString(R.string.cancel);
                                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                vaiTyLF.ncaY0ovd(string4, new View.OnClickListener() { // from class: net.one97.paytm.deeplink.AfGFIA
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        I1KGSb0S.osx7Pl0E(context, mFormattedUrl, vaiTyLF, view);
                                    }
                                });
                                View view = vaiTyLF.getView();
                                if (view != null && (textView = (TextView) view.findViewById(R.id.paytm_alert_dialog_message)) != null) {
                                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                                }
                                FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                                vaiTyLF.show(supportFragmentManager, vaiTyLF.getTag());
                            }
                        }
                        return true;
                    }
                    break;
                case 489368233:
                    if (mUrlType.equals(p497q7.SFMiYa.URL_TYPE_DElIVERY_ADDRESS)) {
                        return true;
                    }
                    break;
                case 505665287:
                    if (mUrlType.equals(p497q7.SFMiYa.URL_TYPE_CHANGE_LANGUAGE)) {
                        return true;
                    }
                    break;
                case 570410685:
                    if (mUrlType.equals(p497q7.SFMiYa.URL_TYPE_INTERNAL)) {
                        return true;
                    }
                    break;
                case 576675254:
                    if (mUrlType.equals(p497q7.SFMiYa.URL_TYPE_ACTIVE_SUBSCRIPTION)) {
                        return true;
                    }
                    break;
                case 673186429:
                    if (mUrlType.equals("myprofile")) {
                        return true;
                    }
                    break;
                case 794300155:
                    mUrlType.equals("debug_setting_query_param");
                    break;
                case 1216389502:
                    if (mUrlType.equals("passcode")) {
                        return true;
                    }
                    break;
                case 1266450626:
                    if (mUrlType.equals(p497q7.SFMiYa.URL_TYPE_SELLER_STORE)) {
                        return true;
                    }
                    break;
                case 1316207773:
                    if (mUrlType.equals(p497q7.SFMiYa.URL_TYPE_EDC)) {
                        return true;
                    }
                    break;
                case 1392888250:
                    if (mUrlType.equals(p497q7.SFMiYa.URL_TYPE_BRAND_STORE)) {
                        return true;
                    }
                    break;
                case 1536803272:
                    if (mUrlType.equals("saved_card")) {
                        return true;
                    }
                    break;
                case 1874165940:
                    if (mUrlType.equals(p497q7.SFMiYa.URL_TYPE_PAYMENT_PREFERENCE)) {
                        return true;
                    }
                    break;
                case 2026502613:
                    if (mUrlType.equals(p497q7.SFMiYa.URL_TYPE_P4B_MERCHANT_LOAN)) {
                        return true;
                    }
                    break;
            }
        }
        return false;
    }

    public final void zPJpxWz(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) AJRUpdateMessage.class);
        intent.setFlags(268435456);
        context.startActivity(new Intent(intent));
    }

    public static final void uYRSwDm(boolean z10, boolean z11) {
    }
}
