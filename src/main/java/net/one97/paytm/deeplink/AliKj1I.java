package net.one97.paytm.deeplink;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import com.google.gson.JsonObject;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.paymentsettings.paytmassist.view.ui.PaytmAssistSettingsActivity;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.AJRAppLockSettingsActivity;
import net.one97.paytm.AJRScanSettingsActivity;
import net.one97.paytm.AJRScreenRecordingActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageItemCTA;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.profilecard.activity.ProfileCardActivity;
import net.one97.paytm.recharge.automatic.activity.AJRAutomaticOptionListActivity;
import net.one97.paytm.savedPaymentItem.AJRSavedPaymentActivity;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.scanner.utils.ScanPayDeeplinkConstants;
import net.one97.paytm.searchv2.ui.AJRSearchActivityV2;
import net.one97.paytm.sflanding.activity.SFDeeplinkActivity;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.widget.oswidget.HomeOSWidgetActivity;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.view.activity.SFBrowseCategoryActivity;
import net.one97.storefront.view.activity.SFSliderActivity;
import net.one97.storefront.widgets.factory.SFWidgetFactory;
import org.json.JSONObject;
import paytm_first.PaytmFirstInitActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AliKj1I {
    public static final AliKj1I eszJ2B0a = new AliKj1I();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.deeplink.RkdvoZ
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(AliKj1I.uTIfLNK0());
        }
    });
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Jg4Z0Io9 {
        @Override // net.one97.paytm.deeplink.Jg4Z0Io9
        public void eszJ2B0a(String str, Bundle bundle, JmXmcSi deeplinkResult, CJRCommonNetworkCall.VerticalId verticalId) {
            Intrinsics.checkNotNullParameter(deeplinkResult, "deeplinkResult");
            Intrinsics.checkNotNullParameter(verticalId, "verticalId");
            LogUtils.d("HomeSFDeeplinkResultHandlerTest", "SFCommunicationListener ::: else URL_TYPE_MY_ORDER onResult status == " + deeplinkResult);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Jg4Z0Io9 {
        @Override // net.one97.paytm.deeplink.Jg4Z0Io9
        public void eszJ2B0a(String str, Bundle bundle, JmXmcSi deeplinkResult, CJRCommonNetworkCall.VerticalId verticalId) {
            Intrinsics.checkNotNullParameter(deeplinkResult, "deeplinkResult");
            Intrinsics.checkNotNullParameter(verticalId, "verticalId");
            LogUtils.d("HomeSFDeeplinkResultHandlerTest", "Called from HomeDeeplinkHandler :::URL_TYPE_UPGRADE_CERSAI::: onResult status == " + deeplinkResult);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Jg4Z0Io9 {
        @Override // net.one97.paytm.deeplink.Jg4Z0Io9
        public void eszJ2B0a(String str, Bundle bundle, JmXmcSi deeplinkResult, CJRCommonNetworkCall.VerticalId verticalId) {
            Intrinsics.checkNotNullParameter(deeplinkResult, "deeplinkResult");
            Intrinsics.checkNotNullParameter(verticalId, "verticalId");
            LogUtils.d("HomeSFDeeplinkResultHandlerTest", "SFCommunicationListener ::: URL_TYPE_MY_ORDER onResult status == " + deeplinkResult);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Jg4Z0Io9 {
        @Override // net.one97.paytm.deeplink.Jg4Z0Io9
        public void eszJ2B0a(String str, Bundle bundle, JmXmcSi deeplinkResult, CJRCommonNetworkCall.VerticalId verticalId) {
            Intrinsics.checkNotNullParameter(deeplinkResult, "deeplinkResult");
            Intrinsics.checkNotNullParameter(verticalId, "verticalId");
            LogUtils.d("HomeSFDeeplinkResultHandlerTest", "Called from HomeDeeplinkHandler onResult status == " + deeplinkResult);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Jg4Z0Io9 {
        @Override // net.one97.paytm.deeplink.Jg4Z0Io9
        public void eszJ2B0a(String str, Bundle bundle, JmXmcSi deeplinkResult, CJRCommonNetworkCall.VerticalId verticalId) {
            Intrinsics.checkNotNullParameter(deeplinkResult, "deeplinkResult");
            Intrinsics.checkNotNullParameter(verticalId, "verticalId");
            LogUtils.d("HomeSFDeeplinkResultHandlerTest", "Called from HomeDeeplinkHandler :::h5ProfileCardDeeplink::: onResult status == " + deeplinkResult);
        }
    }

    public static final void oyaOvpOs(String str, String str2, Integer num, String str3, String str4, Long l10, Long l11) {
        try {
            JsonObject jsonObject = new JsonObject();
            if (str != null) {
                jsonObject.addProperty("flowName", str);
            }
            if (str2 != null) {
                jsonObject.addProperty("customMessage", str2);
            }
            if (num != null) {
                jsonObject.addProperty("customValue", Integer.valueOf(num.intValue()));
            }
            if (str3 != null) {
                jsonObject.addProperty("customMessage1", str3);
            }
            if (str4 != null) {
                jsonObject.addProperty("customMessage2", str4);
            }
            if (l10 != null) {
                jsonObject.addProperty("requestWaitTime", Long.valueOf(l10.longValue()));
            }
            if (l11 != null) {
                jsonObject.addProperty("customValue1", Long.valueOf(l11.longValue()));
            }
            net.one97.paytm.storefront.RFQ3AA8.aXYSYCVY((PI2oT3rO.N1vNRFSd) SFGsonUtils.INSTANCE.getPojo(jsonObject.toString(), PI2oT3rO.N1vNRFSd.class, true), PI2oT3rO.RFQ3AA8.ApiLog);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0115  */
    /* JADX WARN: Code duplicated, block: B:30:0x0120  */
    /* JADX WARN: Code duplicated, block: B:33:0x012b  */
    public static final Unit q1ORKN(long j10, Context context, CJRHomePageItem cJRHomePageItem, String str, net.one97.paytm.pluginupi.GU39Hcg.MY3jR state) {
        String str2;
        String itemID;
        String viewId;
        String campaignId;
        Intrinsics.checkNotNullParameter(state, "state");
        long jCurrentTimeMillis = System.currentTimeMillis() - j10;
        state.name();
        state.ordinal();
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", "mt_callback");
        map.put("event_label", String.valueOf(state.ordinal()));
        map.put(GAUtil.EVENT, "custom_event");
        String itemID2 = cJRHomePageItem.getItemID();
        if (itemID2 == null) {
            itemID2 = "";
        }
        map.put("item_id", itemID2);
        String viewId2 = cJRHomePageItem.getViewId();
        if (viewId2 == null) {
            viewId2 = "";
        }
        map.put("view_id", viewId2);
        String campaignId2 = cJRHomePageItem.getCampaignId();
        if (campaignId2 == null) {
            campaignId2 = "";
        }
        map.put(GAUtil.CAMPAIGN_ID, campaignId2);
        map.put("vertical_name", "/");
        map.put("screenName", "/");
        map.put("event_category", SFWidgetFactory.TYPE_INTERSTITIAL_V2);
        Unit unit = Unit.INSTANCE;
        communicationListener.sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
        AliKj1I aliKj1I = eszJ2B0a;
        AJRMainActivity aJRMainActivity = (AJRMainActivity) context;
        if (!aliKj1I.uYRSwDm(aJRMainActivity) || net.one97.paytm.pluginupi.GU39Hcg.MY3jR.dontShow.equals(state)) {
            state.toString();
            if (aliKj1I.rJCQt16()) {
                rtsRj(aliKj1I, String.valueOf(state.ordinal()), -1, null, "activateVPA", str, Long.valueOf(jCurrentTimeMillis), 0L, 4, null);
            }
            String str3 = aliKj1I.uYRSwDm(aJRMainActivity) ? "homeActive" : "homeInactive";
            ISFCommunicationListener communicationListener2 = SFArtifact.getInstance().getCommunicationListener();
            HashMap<String, Object> map2 = new HashMap<>();
            map2.put("event_action", "h5-deeplink-not-fired");
            map2.put("event_label", String.valueOf(state.ordinal()));
            map2.put("event_value", str3);
            map2.put(GAUtil.EVENT, "custom_event");
            String itemID3 = cJRHomePageItem.getItemID();
            if (itemID3 == null) {
                itemID3 = "";
            }
            map2.put("item_id", itemID3);
            String viewId3 = cJRHomePageItem.getViewId();
            if (viewId3 == null) {
                viewId3 = "";
            }
            map2.put("view_id", viewId3);
            String campaignId3 = cJRHomePageItem.getCampaignId();
            if (campaignId3 == null) {
                campaignId3 = "";
            }
            map2.put(GAUtil.CAMPAIGN_ID, campaignId3);
            map2.put("vertical_name", "/");
            map2.put("screenName", "/");
            map2.put("event_category", SFWidgetFactory.TYPE_INTERSTITIAL_V2);
            communicationListener2.sendCustomEventWithMap("custom_event", map2, SFArtifact.getInstance().getContext());
        } else {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            String strZDWsfFRp = aliKj1I.zDWsfFRp(cJRHomePageItem, Integer.valueOf(state.ordinal()));
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
            if (aliKj1I.rJCQt16()) {
                rtsRj(aliKj1I, String.valueOf(state.ordinal()), null, null, "activateVPA", str, Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis3), 6, null);
            }
            if (strZDWsfFRp != null) {
                str2 = "event_category";
                String str4 = StringsKt.startsWith$default(strZDWsfFRp, "paytmmp://mini-app?", false, 2, (Object) null) ? "h5-deeplink-fired" : "non-h5-deeplink-fired";
                ISFCommunicationListener communicationListener3 = SFArtifact.getInstance().getCommunicationListener();
                HashMap<String, Object> map3 = new HashMap<>();
                map3.put("event_action", str4);
                map3.put("event_label", String.valueOf(state.ordinal()));
                map3.put(GAUtil.EVENT, "custom_event");
                itemID = cJRHomePageItem.getItemID();
                if (itemID == null) {
                    itemID = "";
                }
                map3.put("item_id", itemID);
                viewId = cJRHomePageItem.getViewId();
                if (viewId == null) {
                    viewId = "";
                }
                map3.put("view_id", viewId);
                campaignId = cJRHomePageItem.getCampaignId();
                if (campaignId == null) {
                    campaignId = "";
                }
                map3.put(GAUtil.CAMPAIGN_ID, campaignId);
                map3.put("vertical_name", "/");
                map3.put("screenName", "/");
                map3.put(str2, SFWidgetFactory.TYPE_INTERSTITIAL_V2);
                communicationListener3.sendCustomEventWithMap("custom_event", map3, SFArtifact.getInstance().getContext());
                Gyx10a.eszJ2B0a.zPJpxWz(context, strZDWsfFRp, null, new N1vNRFSd());
            } else {
                str2 = "event_category";
            }
            ISFCommunicationListener communicationListener4 = SFArtifact.getInstance().getCommunicationListener();
            HashMap<String, Object> map4 = new HashMap<>();
            map4.put("event_action", str4);
            map4.put("event_label", String.valueOf(state.ordinal()));
            map4.put(GAUtil.EVENT, "custom_event");
            itemID = cJRHomePageItem.getItemID();
            if (itemID == null) {
                itemID = "";
            }
            map4.put("item_id", itemID);
            viewId = cJRHomePageItem.getViewId();
            if (viewId == null) {
                viewId = "";
            }
            map4.put("view_id", viewId);
            campaignId = cJRHomePageItem.getCampaignId();
            if (campaignId == null) {
                campaignId = "";
            }
            map4.put(GAUtil.CAMPAIGN_ID, campaignId);
            map4.put("vertical_name", "/");
            map4.put("screenName", "/");
            map4.put(str2, SFWidgetFactory.TYPE_INTERSTITIAL_V2);
            communicationListener4.sendCustomEventWithMap("custom_event", map4, SFArtifact.getInstance().getContext());
            Gyx10a.eszJ2B0a.zPJpxWz(context, strZDWsfFRp, null, new N1vNRFSd());
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void rtsRj(AliKj1I aliKj1I, String str, Integer num, String str2, String str3, String str4, Long l10, Long l11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            num = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        if ((i10 & 32) != 0) {
            l10 = null;
        }
        if ((i10 & 64) != 0) {
            l11 = null;
        }
        aliKj1I.jAM6dcNA(str, num, str2, str3, str4, l10, l11);
    }

    public static final boolean uTIfLNK0() {
        return GTMLoader.pGHyP().mK94T("homeInvoke_hawk_log", false);
    }

    public final String dUI84(HashMap map, Integer num) {
        if (map == null) {
            return "state=" + num;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("state=" + num + "&");
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if ((value instanceof String) || (value instanceof Number) || (value instanceof Boolean)) {
                sb2.append(str + p497q7.SFMiYa.EQUAL_TO + value + "&");
            }
        }
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 1);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String ivfTYNl(String str, String str2) {
        return str + "?" + str2;
    }

    public final void jAM6dcNA(final String str, final Integer num, final String str2, final String str3, final String str4, final Long l10, final Long l11) {
        net.one97.paytm.homepage.utils.GU39Hcg.eszJ2B0a(new Runnable() { // from class: net.one97.paytm.deeplink.PGzD6265
            @Override // java.lang.Runnable
            public final void run() {
                AliKj1I.oyaOvpOs(str3, str, num, str2, str4, l10, l11);
            }
        });
    }

    public final boolean mTWLV() {
        return true;
    }

    public final boolean oZ7qYn() {
        return ((Boolean) aXYSYCVY.getValue()).booleanValue();
    }

    public final boolean osx7Pl0E(Context context, DeepLinkData deepLinkData) {
        String mDeepLinkUrl;
        String mDeepLinkUrl2;
        String mDeepLinkUrl3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        String strRjljd6i = rjljd6i(deepLinkData);
        net.one97.paytm.homepage.helper.Jg4Z0Io9 jg4Z0Io9 = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a;
        String mDeepLinkUrl4 = deepLinkData.getMDeepLinkUrl();
        if (mDeepLinkUrl4 == null) {
            mDeepLinkUrl4 = "";
        }
        if (jg4Z0Io9.m7KrVcu(mDeepLinkUrl4) != -1) {
            return true;
        }
        if (StringsKt.equals$default(strRjljd6i, p497q7.SFMiYa.URL_TYPE_PRIME_JOIN, false, 2, null) || StringsKt.equals$default(strRjljd6i, "hamburger", false, 2, null)) {
            return true;
        }
        if (StringsKt.equals$default(strRjljd6i, "external", false, 2, null) && (mDeepLinkUrl2 = deepLinkData.getMDeepLinkUrl()) != null && !StringsKt.isBlank(mDeepLinkUrl2) && (mDeepLinkUrl3 = deepLinkData.getMDeepLinkUrl()) != null && StringsKt.contains$default((CharSequence) mDeepLinkUrl3, (CharSequence) p497q7.SFMiYa.URL_TYPE_PRIME_JOIN, false, 2, (Object) null)) {
            return true;
        }
        if ((StringsKt.equals$default(strRjljd6i, "external", false, 2, null) && !TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl()) && (mDeepLinkUrl = deepLinkData.getMDeepLinkUrl()) != null && StringsKt.contains$default((CharSequence) mDeepLinkUrl, (CharSequence) p497q7.SFMiYa.URL_TYPE_SMART_RETAIL_LANDING, false, 2, (Object) null)) || StringsKt.equals$default(strRjljd6i, p497q7.SFMiYa.URL_TYPE_SMART_RETAIL_LANDING, false, 2, null) || StringsKt.equals$default(strRjljd6i, p497q7.SFMiYa.URL_TYPE_PRIMARY_HOMEPAGE, false, 2, null) || StringsKt.equals$default(strRjljd6i, "edit_cersai", false, 2, null) || StringsKt.equals$default(strRjljd6i, "home_upi_request", false, 2, null) || StringsKt.equals$default(strRjljd6i, "paytmmore", false, 2, null) || StringsKt.equals$default(strRjljd6i, "automatic_payment", false, 2, null) || StringsKt.equals$default(strRjljd6i, "screen_recording", false, 2, null) || StringsKt.equals$default(strRjljd6i, "security_shield", false, 2, null) || StringsKt.equals$default(strRjljd6i, "saved_card", false, 2, null) || StringsKt.equals$default(strRjljd6i, CJRConstants.PAYTM_ASSIST, false, 2, null) || StringsKt.equals$default(strRjljd6i, "remote_desktop", false, 2, null) || StringsKt.equals$default(strRjljd6i, "debug_setting", false, 2, null)) {
            return true;
        }
        if (("paytmupdate".equals(strRjljd6i) && "chat".equals(deepLinkData.getMFeatureType())) || "sflanding".equals(strRjljd6i) || "search".equals(strRjljd6i) || StringsKt.equals$default(strRjljd6i, "profile_card", false, 2, null)) {
            return true;
        }
        if (!StringsKt.equals$default(strRjljd6i, "my_orders", false, 2, null)) {
            if (StringsKt.equals$default(strRjljd6i, SFSliderActivity.URL_TYPE_SF_SLIDER, false, 2, null)) {
                String mDeepLinkUrl5 = deepLinkData.getMDeepLinkUrl();
                if (mDeepLinkUrl5 != null) {
                    String queryParameter = Uri.parse(mDeepLinkUrl5).getQueryParameter("screen");
                    return StringsKt.equals(queryParameter, "ToMobileNumber", true) || SFArtifact.getInstance().getCommunicationListener().getSliderFragmentProvider(queryParameter) != null;
                }
            } else if (StringsKt.equals$default(strRjljd6i, "homeInvoke", false, 2, null) || StringsKt.equals$default(strRjljd6i, "addoswidget", false, 2, null) || StringsKt.equals$default(strRjljd6i, "collect_request", false, 2, null)) {
                return true;
            }
            return false;
        }
        if (!TextUtils.isEmpty(GTMLoader.pGHyP().mO2eijT("myoder_h5page_url"))) {
            p745yi.MY3jR.eLbhX59K(context, GTMLoader.pGHyP().mO2eijT("myoder_h5page_url"), new AAnYcst());
            return true;
        }
        if (!TextUtils.isEmpty(net.one97.paytm.utils.O0DWnU.oZ7qYn(context))) {
            p745yi.MY3jR.eLbhX59K(context, GTMLoader.pGHyP().oZuW0(), new MY3jR());
            return true;
        }
        Intent intent = new Intent(context, (Class<?>) AJRAuthActivity.class);
        Bundle mBundle = deepLinkData.getMBundle();
        intent.putExtra(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, mBundle != null ? mBundle.getBoolean(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN) : false);
        Class clsOZ7qYn = p594te.MY3jR.oZ7qYn();
        intent.putExtra("resultant activity", clsOZ7qYn != null ? clsOZ7qYn.getName() : null);
        intent.addFlags(268435456);
        context.startActivity(intent);
        return true;
    }

    public final JmXmcSi qLLw0g(final Context context, DeepLinkData deepLinkData, final String str) {
        Objects.toString(context);
        if (!(context instanceof AJRMainActivity)) {
            return new JmXmcSi.MY3jR("Home: context is not of AJRMainActivity");
        }
        AJRMainActivity aJRMainActivity = (AJRMainActivity) context;
        aJRMainActivity.eeNMl();
        if (!uYRSwDm(aJRMainActivity) || deepLinkData.getMBundle() == null) {
            if (rJCQt16()) {
                rtsRj(this, "-1", null, null, "activateVPA", str, null, null, 102, null);
            }
            return new JmXmcSi.MY3jR("AJRMainActivity is not in RESUMED State or deepLinkData.mBundle is null");
        }
        Bundle mBundle = deepLinkData.getMBundle();
        Serializable serializable = mBundle != null ? mBundle.getSerializable("sf_item") : null;
        final CJRHomePageItem cJRHomePageItem = serializable instanceof CJRHomePageItem ? (CJRHomePageItem) serializable : null;
        if (cJRHomePageItem == null) {
            return new JmXmcSi.MY3jR("item is null");
        }
        cJRHomePageItem.getCta().getUrl();
        cJRHomePageItem.toString();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.wtGiK9b(context, new Function1() { // from class: net.one97.paytm.deeplink.IMpOqqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AliKj1I.q1ORKN(jCurrentTimeMillis, context, cJRHomePageItem, str, (net.one97.paytm.pluginupi.GU39Hcg.MY3jR) obj);
            }
        });
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final boolean rJCQt16() {
        return oZ7qYn();
    }

    public final String rjljd6i(DeepLinkData deepLinkData) {
        if (TextUtils.isEmpty(deepLinkData.getUrlType())) {
            return "paytmmp://".equals(deepLinkData.getMDeepLinkUrl()) ? Uri.parse(deepLinkData.getMDeepLinkUrl()).getHost() : "";
        }
        return deepLinkData.getUrlType();
    }

    public final boolean uYRSwDm(AJRMainActivity aJRMainActivity) {
        aJRMainActivity.eeNMl();
        aJRMainActivity.hTBFqFPh();
        qd.N1vNRFSd.MY3jR mY3jR = p502qd.N1vNRFSd.eszJ2B0a;
        mY3jR.aXYSYCVY();
        return aJRMainActivity.eeNMl() && !mY3jR.aXYSYCVY() && aJRMainActivity.hTBFqFPh();
    }

    public final boolean yxejkub(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return StringsKt.equals(SFSliderActivity.URL_TYPE_SF_SLIDER, deepLinkData.getUrlType(), true) && "true".equals(Uri.parse(deepLinkData.getMDeepLinkUrl()).getQueryParameter("login_required"));
    }

    public final String zDWsfFRp(CJRHomePageItem cJRHomePageItem, Integer num) {
        CJRHomePageItemCTA cta;
        String url = (cJRHomePageItem == null || (cta = cJRHomePageItem.getCta()) == null) ? null : cta.getUrl();
        String strDUI84 = dUI84(cJRHomePageItem != null ? cJRHomePageItem.getCustomProperties() : null, num);
        if (url == null || url.length() == 0) {
            return null;
        }
        if (!StringsKt.startsWith$default(url, "paytmmp://mini-app?", false, 2, (Object) null)) {
            return ivfTYNl(url, strDUI84);
        }
        Uri uri = Uri.parse(url);
        String queryParameter = uri.getQueryParameter("data");
        if (queryParameter == null) {
            return ivfTYNl(url, strDUI84);
        }
        byte[] bArrDecode = Base64.decode(queryParameter, 2);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        Charset charset = Charsets.UTF_8;
        try {
            JSONObject jSONObject = new JSONObject(new String(bArrDecode, charset));
            if (jSONObject.has("params")) {
                String string = jSONObject.getString("params");
                if (string == null) {
                    string = "";
                }
                jSONObject.put("params", StringsKt.isBlank(string) ? "?" + strDUI84 : string + "&" + strDUI84);
            } else {
                jSONObject.put("params", "?" + strDUI84);
            }
            String string2 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            byte[] bytes = StringsKt.replace$default(string2, "\\/", "/", false, 4, (Object) null).getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strEncodeToString = Base64.encodeToString(bytes, 0);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("paytmmp://mini-app?");
            for (String str : uri.getQueryParameterNames()) {
                sb2.append(str + p497q7.SFMiYa.EQUAL_TO + (StringsKt.equals("data", str, true) ? strEncodeToString : uri.getQueryParameter(str)) + "&");
            }
            if (sb2.length() > 0) {
                sb2.setLength(sb2.length() - 1);
            }
            return sb2.toString();
        } catch (Exception unused) {
            return ivfTYNl(url, strDUI84);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JmXmcSi zPJpxWz(Context context, DeepLinkData deepLinkData) {
        String str;
        String str2;
        Object objM429constructorimpl;
        String queryParameter;
        String queryParameter2;
        String mDeepLinkUrl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        rjljd6i(deepLinkData);
        net.one97.paytm.homepage.helper.Jg4Z0Io9 jg4Z0Io9 = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a;
        String mDeepLinkUrl2 = deepLinkData.getMDeepLinkUrl();
        if (mDeepLinkUrl2 == null) {
            mDeepLinkUrl2 = "";
        }
        int iM7KrVcu = jg4Z0Io9.m7KrVcu(mDeepLinkUrl2);
        Intent intent = new Intent();
        if (iM7KrVcu != -1) {
            intent = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(context);
            intent.putExtra("tab_type", deepLinkData.getMDeepLinkUrl());
            intent.putExtra("deeplink", deepLinkData.getMDeepLinkUrl());
        } else {
            if (StringsKt.equals$default(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_PRIME_JOIN, false, 2, null) && GTMLoader.pGHyP().rjEcYLh()) {
                intent.setClass(context, PaytmFirstInitActivity.class);
                intent.putExtra("deeplink", deepLinkData.getMDeepLinkUrl());
            } else if (StringsKt.equals$default(deepLinkData.getUrlType(), "external", false, 2, null) && !TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl()) && (mDeepLinkUrl = deepLinkData.getMDeepLinkUrl()) != null && StringsKt.contains$default((CharSequence) mDeepLinkUrl, (CharSequence) p497q7.SFMiYa.URL_TYPE_PRIME_JOIN, false, 2, (Object) null) && GTMLoader.pGHyP().rjEcYLh()) {
                Intent intent2 = new Intent();
                intent2.setClass(context, PaytmFirstInitActivity.class);
                intent2.putExtra("deeplink", deepLinkData.getMDeepLinkUrl());
            } else if (StringsKt.equals$default(deepLinkData.getUrlType(), p497q7.SFMiYa.URL_TYPE_PRIMARY_HOMEPAGE, false, 2, null)) {
                CJRJarvisApplication.INSTANCE.eLbhX59K().sMxPLer(true);
                intent = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(context);
                intent.putExtra("url_type", p497q7.SFMiYa.URL_TYPE_PRIMARY_HOMEPAGE);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Uri uri = Uri.parse(deepLinkData.getMDeepLinkUrl());
                    if (uri.getQueryParameterNames().contains("tab_type")) {
                        intent.putExtra("tab_type", uri.getQueryParameter("tab_type"));
                    }
                    Result.m429constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
            } else if ("paytmupdate".equals(deepLinkData.getUrlType()) && "chat".equals(deepLinkData.getMFeatureType())) {
                intent = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(context);
                intent.putExtra(p497q7.SFMiYa.EXTRA_OPEN_CHAT_FEED_TAB, true);
            } else {
                if (StringsKt.equals$default(deepLinkData.getUrlType(), "edit_cersai", false, 2, null)) {
                    if (TextUtils.isEmpty(net.one97.paytm.utils.O0DWnU.oZ7qYn(context))) {
                        return new JmXmcSi.MY3jR("URL_TYPE_UPGRADE_CERSAI -> User is not signed in");
                    }
                    p745yi.MY3jR.eLbhX59K(context, "paytmmp://common_bank?featuretype=without_pass&open_screen=kyc_details", new LNd998w());
                    return JmXmcSi.AAnYcst.eszJ2B0a;
                }
                if (StringsKt.equals$default(deepLinkData.getUrlType(), fsCaRAQgJwKsm.fEAtPtfP, false, 2, null)) {
                    intent.setClass(context, AJRAutomaticOptionListActivity.class);
                } else if (!StringsKt.equals$default(deepLinkData.getUrlType(), "debug_setting", false, 2, null)) {
                    if (StringsKt.equals$default(deepLinkData.getUrlType(), "screen_recording", false, 2, null)) {
                        intent.setClass(context, AJRScreenRecordingActivity.class);
                    } else if (StringsKt.equals$default(deepLinkData.getUrlType(), lOwuPvixBgDWa.iyATyxFf, false, 2, null)) {
                        intent.setClass(context, AJRAppLockSettingsActivity.class);
                    } else if (StringsKt.equals$default(deepLinkData.getUrlType(), "saved_card", false, 2, null)) {
                        PaytmSDK.setIsDarkModeEnabled(CJRJarvisApplication.INSTANCE.ivfTYNl());
                        intent.setClass(context, AJRSavedPaymentActivity.class);
                    } else if (StringsKt.equals$default(deepLinkData.getUrlType(), CJRConstants.PAYTM_ASSIST, false, 2, null)) {
                        intent.setClass(context, PaytmAssistSettingsActivity.class);
                    } else if (StringsKt.equals$default(deepLinkData.getUrlType(), "remote_desktop", false, 2, null)) {
                        intent.setClass(context, AJRScanSettingsActivity.class);
                    } else {
                        if (StringsKt.equals$default(deepLinkData.getUrlType(), "home_upi_request", false, 2, null)) {
                            Uri uri2 = Uri.parse(deepLinkData.getMDeepLinkUrl());
                            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = new net.one97.paytm.pluginupi.common.model.transaction.QChIE25g();
                            if (uri2 == null) {
                                return new JmXmcSi.MY3jR("HOME_UPI_REQUEST -> data is null");
                            }
                            if (uri2.getQueryParameter(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA) != null) {
                                qChIE25g.setPayerVa(String.valueOf(uri2.getQueryParameter(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA)));
                            }
                            if (uri2.getQueryParameter("amount") != null) {
                                qChIE25g.setAmount(String.valueOf(uri2.getQueryParameter("amount")));
                            }
                            if (uri2.getQueryParameter("payee_name") != null) {
                                qChIE25g.setPayeeName(String.valueOf(uri2.getQueryParameter("payee_name")));
                            }
                            if (uri2.getQueryParameter(p497q7.SFMiYa.TYPE_DIGITAL_GOLD_KEY_TXN_ID) != null) {
                                qChIE25g.setTxnId(String.valueOf(uri2.getQueryParameter(p497q7.SFMiYa.TYPE_DIGITAL_GOLD_KEY_TXN_ID)));
                            }
                            if (uri2.getQueryParameter("note") != null) {
                                qChIE25g.setNote(String.valueOf(uri2.getQueryParameter("note")));
                            }
                            if (uri2.getQueryParameter(SDKConstants.NATIVESDK_PAYEE_VPA) != null) {
                                qChIE25g.setPayeeVa(String.valueOf(uri2.getQueryParameter(SDKConstants.NATIVESDK_PAYEE_VPA)));
                            }
                            net.one97.paytm.upi.onboarding.helper.MY3jR.eszJ2B0a.oZ7qYn(qChIE25g, context, "homepage_widget");
                            return JmXmcSi.AAnYcst.eszJ2B0a;
                        }
                        if (StringsKt.equals$default(deepLinkData.getUrlType(), "hamburger", false, 2, null)) {
                            intent = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(context);
                            intent.putExtra("open_hamburger", true);
                        } else if (StringsKt.equals$default(deepLinkData.getUrlType(), "paytmmore", false, 2, null)) {
                            intent.setClass(context, SFBrowseCategoryActivity.class);
                            Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
                            if (mDeepLinkUri != null && (queryParameter2 = mDeepLinkUri.getQueryParameter("url")) != null) {
                                intent.putExtra("url", queryParameter2);
                            }
                            Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
                            if (mDeepLinkUri2 != null && (queryParameter = mDeepLinkUri2.getQueryParameter("category")) != null) {
                                intent.putExtra("category", queryParameter);
                            }
                        } else if (StringsKt.equals$default(deepLinkData.getUrlType(), ScanPayDeeplinkConstants.URL_TYPE_PAY_SCANQR, false, 2, null)) {
                            QrScanSessionLogger.getInstance().setTriggerPoint("Scan");
                            intent = net.one97.paytm.scanner.utils.GU39Hcg.eszJ2B0a.eszJ2B0a(context);
                            intent.putExtra("scan_only", true);
                            intent.putExtra("TRIGGER", "MIDDLE_SCAN");
                        } else if (StringsKt.equals$default(deepLinkData.getUrlType(), "sflanding", false, 2, null)) {
                            if (!p425np.RFQ3AA8.eszJ2B0a.qLLw0g("sflanding", deepLinkData.getMDeepLinkUrl())) {
                                return new JmXmcSi.MY3jR("Home: sflanding url is not on the SF host allowlist");
                            }
                            intent = new Intent(context, (Class<?>) SFDeeplinkActivity.class);
                            intent.putExtra("sf_deeplink", deepLinkData.getMDeepLinkUrl());
                        } else if (StringsKt.equals$default(deepLinkData.getUrlType(), "profile_card", false, 2, null)) {
                            if (p497q7.LNd998w.iQPti(context)) {
                                Uri uri3 = Uri.parse(deepLinkData.getMDeepLinkUrl());
                                String strMO2eijT = GTMLoader.pGHyP().mO2eijT("h5_p2pQR_deeplink");
                                if (uri3.getQueryParameter("redirect") != null && Intrinsics.areEqual(uri3.getQueryParameter("redirect"), "true") && strMO2eijT != null && !TextUtils.isEmpty(strMO2eijT)) {
                                    Gyx10a.eszJ2B0a.zPJpxWz(context, strMO2eijT, null, new RFQ3AA8());
                                    return JmXmcSi.AAnYcst.eszJ2B0a;
                                }
                                intent = new Intent(context, (Class<?>) ProfileCardActivity.class);
                                Intrinsics.checkNotNull(intent.putExtra("deeplink", deepLinkData.getMDeepLinkUrl()));
                            } else {
                                intent = new Intent(context, (Class<?>) AJRAuthActivity.class);
                                try {
                                    Intrinsics.checkNotNull(intent.putExtra("resultant activity", ProfileCardActivity.class.getName()));
                                } catch (ClassNotFoundException e10) {
                                    e10.getMessage();
                                    Unit unit = Unit.INSTANCE;
                                }
                            }
                        } else if ("search".equals(deepLinkData.getUrlType())) {
                            intent = new Intent(context, (Class<?>) AJRSearchActivityV2.class);
                            intent.putExtra("deeplink", deepLinkData.getMDeepLinkUrl());
                        } else if (Intrinsics.areEqual(SFSliderActivity.URL_TYPE_SF_SLIDER, deepLinkData.getUrlType())) {
                            if (!p425np.RFQ3AA8.eszJ2B0a.qLLw0g(SFSliderActivity.URL_TYPE_SF_SLIDER, deepLinkData.getMDeepLinkUrl())) {
                                return new JmXmcSi.MY3jR("Home: sflandingslider url is not on the SF host allowlist");
                            }
                            try {
                                Result.Companion companion3 = Result.INSTANCE;
                                String mDeepLinkUrl3 = deepLinkData.getMDeepLinkUrl();
                                objM429constructorimpl = Result.m429constructorimpl(mDeepLinkUrl3 != null ? Uri.parse(mDeepLinkUrl3).getQueryParameter("screen") : null);
                            } catch (Throwable th3) {
                                Result.Companion companion4 = Result.INSTANCE;
                                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th3));
                            }
                            if (StringsKt.equals((String) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl), "ToMobileNumber", true)) {
                                return PDDeeplinkHandler.eszJ2B0a.mK94T(context, deepLinkData.getMDeepLinkUrl()) ? JmXmcSi.AAnYcst.eszJ2B0a : new JmXmcSi.MY3jR("Home: To Mobile slider redirect is unavailable");
                            }
                            intent = new Intent(context, (Class<?>) SFSliderActivity.class);
                            intent.putExtra("deeplink", deepLinkData.getMDeepLinkUrl());
                        } else if (Intrinsics.areEqual("addoswidget", deepLinkData.getUrlType())) {
                            intent = new Intent(context, (Class<?>) HomeOSWidgetActivity.class);
                            intent.putExtra("deeplink", deepLinkData.getMDeepLinkUrl());
                        } else {
                            if (StringsKt.equals("homeInvoke", deepLinkData.getUrlType(), true)) {
                                deepLinkData.getMFormattedUrl();
                                if (deepLinkData.getMFormattedUrl() == null) {
                                    return new JmXmcSi.MY3jR("mFormattedUrl is null");
                                }
                                Bundle mBundle = deepLinkData.getMBundle();
                                Serializable serializable = mBundle != null ? mBundle.getSerializable("sf_item") : null;
                                CJRHomePageItem cJRHomePageItem = serializable instanceof CJRHomePageItem ? (CJRHomePageItem) serializable : null;
                                if (cJRHomePageItem == null) {
                                    return new JmXmcSi.MY3jR("item is null");
                                }
                                Map<String, Object> sourceInfo = cJRHomePageItem.getSourceInfo();
                                if (sourceInfo != null) {
                                    if (eszJ2B0a.mTWLV()) {
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault());
                                        Object obj = sourceInfo.get("sf_request_id");
                                        String str3 = obj instanceof String ? (String) obj : null;
                                        Object obj2 = sourceInfo.get(GAUtil.SERVER_TIME);
                                        String str4 = obj2 instanceof String ? (String) obj2 : null;
                                        str2 = "Req ID : " + str3 + ", API Time : " + str4 + ", Current Time : " + simpleDateFormat.format(new Date(jCurrentTimeMillis));
                                    } else {
                                        Object obj3 = sourceInfo.get("sf_request_id");
                                        String str5 = obj3 instanceof String ? (String) obj3 : null;
                                        Object obj4 = sourceInfo.get(GAUtil.SERVER_TIME);
                                        str2 = "Req ID : " + str5 + ", API Time : " + (obj4 instanceof String ? (String) obj4 : null);
                                    }
                                    str = str2;
                                } else {
                                    str = null;
                                }
                                try {
                                    Uri uri4 = Uri.parse(deepLinkData.getMFormattedUrl());
                                    String queryParameter3 = uri4 != null ? uri4.getQueryParameter("func") : null;
                                    if (mTWLV()) {
                                        rtsRj(this, queryParameter3, null, "HOME_INVOKE is called with funcValue as " + queryParameter3, "homeInvoke", str, null, null, 98, null);
                                    }
                                    if (queryParameter3 == 0) {
                                        return new JmXmcSi.MY3jR("QUERY_FUNC is null");
                                    }
                                    if (Intrinsics.areEqual(queryParameter3, "activateVPA")) {
                                        return qLLw0g(context, deepLinkData, str);
                                    }
                                    return new JmXmcSi.MY3jR("no handling found for funcValue = " + queryParameter3);
                                } catch (Exception e11) {
                                    if (mTWLV()) {
                                        rtsRj(this, null, null, "Exception : " + e11, "homeInvoke", str, null, null, 99, null);
                                    }
                                    e11.toString();
                                    return new JmXmcSi.MY3jR("Exception : " + e11);
                                }
                            }
                            if (Intrinsics.areEqual("collect_request", deepLinkData.getUrlType())) {
                                if (deepLinkData.getMDeepLinkUrl() == null) {
                                    return new JmXmcSi.MY3jR("no mDeepLinkUrl found for LOCAL_COLLECT_REQUEST_PAY");
                                }
                                deepLinkData.getMDeepLinkUrl();
                                String queryParameter4 = Uri.parse(deepLinkData.getMDeepLinkUrl()).getQueryParameter("unique_data");
                                if (queryParameter4 == null) {
                                    return new JmXmcSi.MY3jR("no mtjJson found in LOCAL_COLLECT_REQUEST_PAY");
                                }
                                net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl().bzHsCEa(context, queryParameter4, dp.MY3jR.RFQ3AA8.PAY, null);
                                return JmXmcSi.AAnYcst.eszJ2B0a;
                            }
                        }
                    }
                }
            }
        }
        try {
            if (!(context instanceof Activity)) {
                intent.setFlags(268435456);
                context.startActivity(intent);
            } else {
                if (((Activity) context).isFinishing()) {
                    return new JmXmcSi.MY3jR(context + " Activity is finishing");
                }
                ((Activity) context).startActivity(intent);
            }
            return JmXmcSi.AAnYcst.eszJ2B0a;
        } catch (ActivityNotFoundException e12) {
            e12.getMessage();
            return new JmXmcSi.MY3jR(context + " Activity Not found exception");
        } catch (NullPointerException e13) {
            intent.getPackage();
            e13.getMessage();
            return new JmXmcSi.MY3jR(context + " NPE");
        }
    }
}
