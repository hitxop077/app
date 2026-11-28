package net.one97.storefront.utils;

import android.content.Context;
import com.google.gson.JsonObject;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.threading.Task;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.providers.BaseWidgetProvider;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u001e\u0010\u000f\u001a\u00020\u00072\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0011j\b\u0012\u0004\u0012\u00020\t`\u0012J.\u0010\u0013\u001a\u00020\u00072&\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0016J\u0018\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u0005J$\u0010\u001b\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005JT\u0010\u001e\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0015j\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001`\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0005J,\u0010!\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0015j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001`\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u0019J6\u0010#\u001a\u00020\u00072\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0005J\u0018\u0010(\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010)\u001a\u00020\u0005J\"\u0010*\u001a\u00020\u00052\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00052\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0005J\u0006\u0010-\u001a\u00020\u0005Jb\u00104\u001a\u00020\u00072\"\u00105\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020706j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u000207`826\u00109\u001a2\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010;0:\u0018\u00010\u0011j\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010;0:\u0018\u0001`\u0012J\u0012\u0010<\u001a\u0004\u0018\u00010\u00052\b\u0010=\u001a\u0004\u0018\u00010\u0005J\u0016\u0010>\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010?\u001a\u00020\tJ\u0016\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020AJ\u0010\u0010D\u001a\u00020E2\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0012\u0010F\u001a\u0004\u0018\u00010\u00052\b\u0010G\u001a\u0004\u0018\u00010AR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010.\u001a\u00020/8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b0\u00101¨\u0006H"}, d2 = {"Lnet/one97/storefront/utils/SFAnalyticsHelper;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "handleGAImpressionImpl", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "", "igaHandlerListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "path", "fireFilteredItemImpressionImpl", "items", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "sendCustomEventForCrashImpl", "hashMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "fireConfigWidgetDeletedTrackingImpl", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "triggerReason", "fireCustomEventForSFPopupImpl", "eventAction", "reason", "getCustomEventMapForPDSPopupImpl", "viewType", "eventValue", "getCustomTraceMapImpl", "sfPopupView", "logInterstitialStateOnHawkeyeImpl", "customMessage", "customMessage1", "customMessage2", "eventDescription", "logEventToHawkeyeImpl", "detail", "getDetailsImpl", "requestId", "itemId", "getCurrentTimeImpl", "homeHawkeyeLogging", "", "getHomeHawkeyeLogging", "()Z", "homeHawkeyeLogging$delegate", "Lkotlin/Lazy;", "setObstructionViewForTooltipsImpl", "sfWidgets", "Ljava/util/LinkedHashMap;", "Lnet/one97/storefront/widgets/blueprints/IWidgetProvider;", "Lkotlin/collections/LinkedHashMap;", "obstructionViewList", "Lkotlin/Pair;", "Landroid/view/View;", "handleCommasImpl", "itemTitle", "mergeDisplayMetadataImpl", "programmaticItem", "mergeJsonObjectsImpl", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "baseJson", "overrideJson", "checkBannerCaseImpl", "Lnet/one97/storefront/utils/SFConstants$BANNER_CASE;", "getVpaFromMetaImpl", "metaData", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFAnalyticsHelper {
    public static final String TAG = "SFAnalyticsHelper";
    public static final SFAnalyticsHelper INSTANCE = new SFAnalyticsHelper();

    /* JADX INFO: renamed from: homeHawkeyeLogging$delegate, reason: from kotlin metadata */
    private static final Lazy homeHawkeyeLogging = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.UvR31Td
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(SFAnalyticsHelper.homeHawkeyeLogging_delegate$lambda$20());
        }
    });
    public static final int $stable = 8;

    private SFAnalyticsHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fireCustomEventForSFPopupImpl$lambda$7(Item item, String str, String str2) {
        HashMap<String, Object> customEventMapForPDSPopupImpl = INSTANCE.getCustomEventMapForPDSPopupImpl(item != null ? item.getParentType() : null, item, str, str2);
        if (customEventMapForPDSPopupImpl != null) {
            customEventMapForPDSPopupImpl.put("vertical_name", item != null ? item.getVerticalName() : null);
        }
        if (customEventMapForPDSPopupImpl != null) {
            customEventMapForPDSPopupImpl.put("screenName", item != null ? item.getScreenName() : null);
        }
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", customEventMapForPDSPopupImpl, SFArtifact.getInstance().getContext());
    }

    public static /* synthetic */ HashMap getCustomEventMapForPDSPopupImpl$default(SFAnalyticsHelper sFAnalyticsHelper, String str, Item item, String str2, String str3, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        return sFAnalyticsHelper.getCustomEventMapForPDSPopupImpl(str, item, str2, str3);
    }

    public static /* synthetic */ String getDetailsImpl$default(SFAnalyticsHelper sFAnalyticsHelper, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return sFAnalyticsHelper.getDetailsImpl(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean homeHawkeyeLogging_delegate$lambda$20() {
        return SFArtifact.getInstance().getCommunicationListener().getGTMBoolean("homeHawkeyeLogging", false);
    }

    public static /* synthetic */ void logInterstitialStateOnHawkeyeImpl$default(SFAnalyticsHelper sFAnalyticsHelper, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        sFAnalyticsHelper.logInterstitialStateOnHawkeyeImpl(str, str2, str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void logInterstitialStateOnHawkeyeImpl$lambda$19(String str, String str2, String str3, String str4) {
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("flowName", SFConstants.SF_POPUP_JOURNEY);
            if (str != null) {
                jsonObject.addProperty("customMessage", str);
            }
            if (str2 != null) {
                jsonObject.addProperty("customMessage1", str2);
            }
            if (str3 != null) {
                jsonObject.addProperty("customMessage2", str3);
            }
            if (str4 != null) {
                jsonObject.addProperty("eventDescription", str4);
            }
            jsonObject.toString();
            SFArtifact.getInstance().getCommunicationListener().logPayloadOnKibana(jsonObject.toString(), SDKConstants.EventType.ApiLog);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0070, code lost:
    
        if (r0.equals("HTML") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0079, code lost:
    
        if (r0.equals("JS") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007e, code lost:
    
        return net.one97.storefront.utils.SFConstants.BANNER_CASE.PROGRAMMATIC_ADS;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final net.one97.storefront.utils.SFConstants.BANNER_CASE checkBannerCaseImpl(net.one97.storefront.modal.sfcommon.Item r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L5
            net.one97.storefront.utils.SFConstants$BANNER_CASE r4 = net.one97.storefront.utils.SFConstants.BANNER_CASE.NORMAL
            return r4
        L5:
            boolean r0 = r4.getFetchProgrammatic()
            if (r0 == 0) goto L24
            java.util.HashMap r4 = r4.getStateMap()
            java.lang.String r0 = "is_config_present"
            java.lang.Object r4 = r4.get(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r4 == 0) goto L21
            net.one97.storefront.utils.SFConstants$BANNER_CASE r4 = net.one97.storefront.utils.SFConstants.BANNER_CASE.PROGRAMMATIC_ADS
            return r4
        L21:
            net.one97.storefront.utils.SFConstants$BANNER_CASE r4 = net.one97.storefront.utils.SFConstants.BANNER_CASE.NORMAL
            return r4
        L24:
            r4.getAdType()
            java.lang.String r0 = r4.getAdType()
            if (r0 == 0) goto L3a
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toUpperCase(r1)
            java.lang.String r1 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            goto L3b
        L3a:
            r0 = 0
        L3b:
            if (r0 == 0) goto L8b
            int r1 = r0.hashCode()
            r2 = -2137885020(0xffffffff809276a4, float:-1.3450543E-38)
            if (r1 == r2) goto L7f
            r2 = 2377(0x949, float:3.331E-42)
            if (r1 == r2) goto L73
            r2 = 2228139(0x21ffab, float:3.122288E-39)
            if (r1 == r2) goto L6a
            r2 = 81665115(0x4de1c5b, float:5.221799E-36)
            if (r1 == r2) goto L55
            goto L8b
        L55:
            java.lang.String r1 = "VIDEO"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5e
            goto L8b
        L5e:
            boolean r4 = r4.isValidVideo()
            if (r4 == 0) goto L67
            net.one97.storefront.utils.SFConstants$BANNER_CASE r4 = net.one97.storefront.utils.SFConstants.BANNER_CASE.VIDEO_ADS
            return r4
        L67:
            net.one97.storefront.utils.SFConstants$BANNER_CASE r4 = net.one97.storefront.utils.SFConstants.BANNER_CASE.NORMAL
            return r4
        L6a:
            java.lang.String r4 = "HTML"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L7c
            goto L8b
        L73:
            java.lang.String r4 = "JS"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L7c
            goto L8b
        L7c:
            net.one97.storefront.utils.SFConstants$BANNER_CASE r4 = net.one97.storefront.utils.SFConstants.BANNER_CASE.PROGRAMMATIC_ADS
            return r4
        L7f:
            java.lang.String r4 = "IFRAME"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L88
            goto L8b
        L88:
            net.one97.storefront.utils.SFConstants$BANNER_CASE r4 = net.one97.storefront.utils.SFConstants.BANNER_CASE.HOCKEY_CURVE
            return r4
        L8b:
            net.one97.storefront.utils.SFConstants$BANNER_CASE r4 = net.one97.storefront.utils.SFConstants.BANNER_CASE.NORMAL
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.utils.SFAnalyticsHelper.checkBannerCaseImpl(net.one97.storefront.modal.sfcommon.Item):net.one97.storefront.utils.SFConstants$BANNER_CASE");
    }

    public final void fireConfigWidgetDeletedTrackingImpl(View view, String triggerReason) {
        SFJsonObject propertiesMap;
        Intrinsics.checkNotNullParameter(triggerReason, "triggerReason");
        if (view == null || (propertiesMap = view.getPropertiesMap()) == null || !propertiesMap.getBooleanWithDefValue(SFConstants.CONFIG_TRACKING_ENABLED, false)) {
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put(GAUtil.EVENT, "custom_event");
        map.put("event_category", SFConstants.STOREFRONT_CONFIG_TRACKING);
        map.put("event_action", SFConstants.CONFIG_WIDGET_DELETED);
        String type = view.getType();
        if (type == null) {
            type = "";
        }
        map.put("event_label", type);
        map.put("event_label2", view.getId());
        map.put("event_label3", triggerReason);
        String verticalName = view.getVerticalName();
        if (verticalName != null) {
            map.put("vertical_name", verticalName);
        }
        String gaKey = view.getGaKey();
        if (gaKey != null) {
            map.put("screenName", gaKey);
        }
        String storefrontId = view.getStorefrontId();
        if (storefrontId != null) {
            map.put(GAUtil.STOREFRONT_ID, storefrontId);
        }
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public final void fireCustomEventForSFPopupImpl(final Item item, final String eventAction, final String reason) {
        try {
            Task.runOnIOThread(new Runnable() { // from class: net.one97.storefront.utils.QLaNltKD
                @Override // java.lang.Runnable
                public final void run() {
                    SFAnalyticsHelper.fireCustomEventForSFPopupImpl$lambda$7(item, eventAction, reason);
                }
            });
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void fireFilteredItemImpressionImpl(ArrayList<Item> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        for (Item item : items) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("vertical_name", "/");
            map.put(GAUtil.EVENT, "custom_event");
            map.put("event_action", GAUtil.EVENT_PROMOTION_ITEM_FILTERED);
            map.put("event_category", GAUtil.EVENT_PROMOTION_ITEM_FILTERED);
            String uniqueId = item.getUniqueId();
            if (uniqueId != null) {
                map.put("event_label", uniqueId);
            }
            String str = item.getmId();
            if (str != null) {
                map.put("event_label2", str);
            }
            String adRequestId = item.getAdRequestId();
            if (adRequestId != null) {
                map.put("request_id", adRequestId);
            }
            SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap(GAUtil.EVENT_PROMOTION_ITEM_FILTERED, map, SFArtifact.getInstance().getContext());
        }
    }

    public final String getCurrentTimeImpl() {
        return String.valueOf(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault()).format(new Date(System.currentTimeMillis())));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        if (r7.equals(net.one97.storefront.widgets.factory.SFWidgetFactory.TYPE_INTERSTETIAL) == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        if (r7.equals(net.one97.storefront.widgets.factory.SFWidgetFactory.TYPE_INTERSTITIAL_V2) == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        if (r7.equals(net.one97.storefront.widgets.factory.SFWidgetFactory.TYPE_BLOCKING_INTERSTITIAL) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
    
        r1 = new java.util.HashMap<>();
        r1.put("event_action", r9);
        r1.put(net.one97.storefront.utils.GAUtil.EVENT, "custom_event");
        r9 = r8.getmId();
        r2 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
    
        if (r9 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        r9 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
    
        r1.put("id", r9);
        r9 = r8.getParentId();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        if (r9 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
    
        r9 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        r1.put("view_id", r9);
        r9 = r8.getCtCampaignId();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        if (r9 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006c, code lost:
    
        if (r9.length() != 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        r1.put("event_label", r8.getCtCampaignId());
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0077, code lost:
    
        r1.put("event_label", r8.getParentId() + "_" + r8.getmId());
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0096, code lost:
    
        r1.put("vertical_name", "/");
        r1.put("screenName", "/");
        r1.put("event_category", r7);
        r7 = r8.getStorefrontId();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ad, code lost:
    
        if (r7 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b0, code lost:
    
        r2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b1, code lost:
    
        r1.put(net.one97.storefront.utils.GAUtil.STOREFRONT_ID, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b7, code lost:
    
        if (r10 == null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00bd, code lost:
    
        if (r10.length() != 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c0, code lost:
    
        r1.put("event_value", r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c5, code lost:
    
        r7 = net.one97.storefront.common.SFArtifact.getInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c9, code lost:
    
        if (r7 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00cb, code lost:
    
        r7 = r7.getCommunicationListener();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00cf, code lost:
    
        if (r7 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d1, code lost:
    
        r8 = net.one97.storefront.common.SFArtifact.getInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d5, code lost:
    
        if (r8 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d7, code lost:
    
        r0 = r8.getContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00db, code lost:
    
        r0 = java.lang.Boolean.valueOf(r7.isDarkThemeEnabled(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e3, code lost:
    
        r1.put("is_dark", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e9, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0014, code lost:
    
        if (r7.equals(net.one97.storefront.widgets.factory.SFWidgetFactory.TYPE_INTERSTITIAL_FLOATING) == false) goto L52;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.HashMap<java.lang.String, java.lang.Object> getCustomEventMapForPDSPopupImpl(java.lang.String r7, net.one97.storefront.modal.sfcommon.Item r8, java.lang.String r9, java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.utils.SFAnalyticsHelper.getCustomEventMapForPDSPopupImpl(java.lang.String, net.one97.storefront.modal.sfcommon.Item, java.lang.String, java.lang.String):java.util.HashMap");
    }

    public final HashMap<String, Object> getCustomTraceMapImpl(View sfPopupView) {
        Context context;
        String userId;
        String adRequestId;
        Long id2;
        String gaKey;
        String verticalName;
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", "sfFolder_Journey");
        if (sfPopupView != null && (verticalName = sfPopupView.getVerticalName()) != null) {
            map.put("vertical_name", verticalName);
        }
        if (sfPopupView != null && (gaKey = sfPopupView.getGaKey()) != null) {
            map.put("screenName", gaKey);
        }
        if (sfPopupView != null && (id2 = sfPopupView.getId()) != null) {
            map.put("event_category", Long.valueOf(id2.longValue()));
        }
        if (sfPopupView != null && (adRequestId = sfPopupView.getAdRequestId()) != null) {
            map.put("event_label2", adRequestId);
        }
        if (sfPopupView != null) {
            map.put("event_label3", Boolean.valueOf(sfPopupView.isCacheResponse()));
        }
        SFArtifact sFArtifact = SFArtifact.getInstance();
        if (sFArtifact != null && (context = sFArtifact.getContext()) != null && (userId = SFArtifact.getInstance().getCommunicationListener().getUserId(context)) != null) {
            map.put("event_value", userId);
        }
        return map;
    }

    public final String getDetailsImpl(String detail, String requestId, String itemId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        if (detail == null) {
            return "requestId = " + requestId + " | itemId = " + itemId + " | time = " + getCurrentTimeImpl();
        }
        return detail + " | requestId = " + requestId + " | itemId = " + itemId + " | time =" + getCurrentTimeImpl();
    }

    public final boolean getHomeHawkeyeLogging() {
        return ((Boolean) homeHawkeyeLogging.getValue()).booleanValue();
    }

    public final String getVpaFromMetaImpl(SFJsonObject metaData) {
        SFJsonObject jsonObject;
        String string;
        if (metaData == null) {
            return null;
        }
        try {
            SFJsonObject jsonObject2 = metaData.getJsonObject("personalized_data");
            if (jsonObject2 == null || (jsonObject = jsonObject2.getJsonObject("user_account")) == null || (string = jsonObject.getString("default_vpa")) == null || string.length() == 0) {
                return null;
            }
            return string;
        } catch (Exception e10) {
            LogUtils.d(vCeOCsg.Ocz, "getVpaFromMeta: Exception: " + e10.getMessage());
        }
    }

    public final String handleCommasImpl(String itemTitle) {
        String string;
        List listEmptyList;
        List listEmptyList2;
        if (itemTitle != null) {
            try {
                if (itemTitle.length() > 0) {
                    DecimalFormat decimalFormat = new DecimalFormat("0.00");
                    decimalFormat.setRoundingMode(RoundingMode.HALF_DOWN);
                    List<String> listSplit = new Regex("\\.").split(itemTitle, 0);
                    if (!listSplit.isEmpty()) {
                        ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                        while (true) {
                            if (!listIterator.hasPrevious()) {
                                listEmptyList = CollectionsKt.emptyList();
                                break;
                            }
                            if (listIterator.previous().length() != 0) {
                                listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                                break;
                            }
                        }
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                        break;
                    }
                    string = ((String[]) listEmptyList.toArray(new String[0]))[0];
                    String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(string, ",", "", false, 4, (Object) null), "₹", "", false, 4, (Object) null);
                    if (strReplace$default.length() > 5) {
                        String str = decimalFormat.format(Double.parseDouble(strReplace$default) / ((double) 100000));
                        Intrinsics.checkNotNull(str);
                        List<String> listSplit2 = new Regex("\\.").split(str, 0);
                        if (!listSplit2.isEmpty()) {
                            ListIterator<String> listIterator2 = listSplit2.listIterator(listSplit2.size());
                            while (true) {
                                if (!listIterator2.hasPrevious()) {
                                    listEmptyList2 = CollectionsKt.emptyList();
                                    break;
                                }
                                if (listIterator2.previous().length() != 0) {
                                    listEmptyList2 = CollectionsKt.take(listSplit2, listIterator2.nextIndex() + 1);
                                    break;
                                }
                            }
                        } else {
                            listEmptyList2 = CollectionsKt.emptyList();
                            break;
                        }
                        String[] strArr = (String[]) listEmptyList2.toArray(new String[0]);
                        if (!StringUtils.isEmpty(strArr[1]) && StringsKt.equals("00", strArr[1], true)) {
                            str = strArr[0];
                        }
                        Context context = SFArtifact.getInstance().getContext();
                        string = context.getString(R.string.cashback_placeholder_lakhs, str);
                        if (StringsKt.contains$default((CharSequence) itemTitle, (CharSequence) "₹", false, 2, (Object) null)) {
                            string = context.getString(R.string.rupee_string, string);
                        }
                    }
                } else {
                    string = null;
                }
                if (string != null) {
                    return string;
                }
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
                return itemTitle;
            }
        }
        return null;
    }

    public final void handleGAImpressionImpl(Item item, int position, IGAHandlerListener igaHandlerListener, String path) {
        if (!(item != null ? item.isGACompliant() : false)) {
            SFConstants.logMsg("handleGAImpression not gaCompliant " + SFConstants.getItemDetails(item));
            SFUtils.logPulseJourney("Not GA compliant!! message-path " + path, item);
            return;
        }
        SFUtils.logPulseJourney("Ga compliance pass, message-path -> " + path + "  Note:[DID NOT CHECK ID Yet!! see futher logs/api call if GA is actually fired]", item);
        if (igaHandlerListener != null) {
            SFConstants.logMsg(igaHandlerListener + " called for " + SFConstants.getItemDetails(item));
            igaHandlerListener.fireImpression(item, position);
            return;
        }
        if (!SFBaseViewHolder.isSfImplementationAvailable()) {
            SFConstants.logMsg("SF listner unavaialble, something is wrong. Check the implementation " + SFConstants.getItemDetails(item));
            return;
        }
        SFConstants.logMsg("ga listner is null, calling pulse via SF Central API  " + SFConstants.getItemDetails(item));
        GaHandler.getInstance().fireImpression(item, position);
    }

    public final void logEventToHawkeyeImpl(Item item, String detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        Long l10 = item != null ? item.getmItemId() : 0L;
        String adRequestId = item != null ? item.getAdRequestId() : "";
        String parentType = item != null ? item.getParentType() : "NA";
        Intrinsics.checkNotNull(adRequestId);
        logInterstitialStateOnHawkeyeImpl(SFConstants.POPUP_NOT_SHOWN, parentType, getDetailsImpl(detail, adRequestId, l10.toString()), null);
    }

    public final void logInterstitialStateOnHawkeyeImpl(final String customMessage, final String customMessage1, final String customMessage2, final String eventDescription) {
        Task.runOnIOThread(new Runnable() { // from class: net.one97.storefront.utils.O0DWnU
            @Override // java.lang.Runnable
            public final void run() {
                SFAnalyticsHelper.logInterstitialStateOnHawkeyeImpl$lambda$19(customMessage, customMessage1, customMessage2, eventDescription);
            }
        });
    }

    public final void mergeDisplayMetadataImpl(Item item, Item programmaticItem) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(programmaticItem, "programmaticItem");
        try {
            SFJsonObject mdisplaymetadata = item.getMdisplaymetadata();
            SFJsonObject mdisplaymetadata2 = programmaticItem.getMdisplaymetadata();
            if (mdisplaymetadata2 != null) {
                if (mdisplaymetadata == null) {
                    item.setMdisplaymetadata(mdisplaymetadata2);
                } else {
                    item.setMdisplaymetadata(mergeJsonObjectsImpl(mdisplaymetadata, mdisplaymetadata2));
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final SFJsonObject mergeJsonObjectsImpl(SFJsonObject baseJson, SFJsonObject overrideJson) {
        Intrinsics.checkNotNullParameter(baseJson, "baseJson");
        Intrinsics.checkNotNullParameter(overrideJson, "overrideJson");
        SFJsonObject sFJsonObject = new SFJsonObject();
        try {
            Set<String> setKeySet = baseJson.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            for (String str : setKeySet) {
                Object obj = baseJson.get((Object) str);
                if (obj != null) {
                    sFJsonObject.put(str, obj);
                }
            }
            Set<String> setKeySet2 = overrideJson.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
            for (String str2 : setKeySet2) {
                Object obj2 = overrideJson.get((Object) str2);
                if (obj2 != null) {
                    sFJsonObject.put(str2, obj2);
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return sFJsonObject;
    }

    public final void sendCustomEventForCrashImpl(HashMap<String, Object> hashMap) {
        if (hashMap != null) {
            Context context = SFArtifact.getInstance().getContext();
            hashMap.put("vertical_name", "StoreFront");
            hashMap.put("event_action", "Crash_log");
            hashMap.put(GAUtil.EVENT, "custom_event");
            SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", hashMap, context);
        }
    }

    public final void setObstructionViewForTooltipsImpl(LinkedHashMap<Integer, IWidgetProvider> sfWidgets, ArrayList<Pair<Integer, android.view.View>> obstructionViewList) {
        ArrayList<Item> arrayList;
        ArrayList<Item> arrayList2;
        Intrinsics.checkNotNullParameter(sfWidgets, "sfWidgets");
        if (obstructionViewList != null) {
            Iterator<T> it2 = obstructionViewList.iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                int iIntValue = ((Number) pair.getFirst()).intValue();
                android.view.View view = (android.view.View) pair.getSecond();
                if (sfWidgets.containsKey(Integer.valueOf(iIntValue)) && view != null) {
                    IWidgetProvider iWidgetProvider = sfWidgets.get(Integer.valueOf(iIntValue));
                    if (iWidgetProvider instanceof BaseWidgetProvider) {
                        BaseWidgetProvider baseWidgetProvider = (BaseWidgetProvider) iWidgetProvider;
                        List<Item> items = baseWidgetProvider.getView().getItems();
                        if (items != null && !items.isEmpty()) {
                            Map<String, ArrayList<Item>> tooltipMap = baseWidgetProvider.getView().getTooltipMap();
                            if (tooltipMap == null || tooltipMap.isEmpty() || (arrayList2 = baseWidgetProvider.getView().getTooltipMap().get("walkthrough")) == null || arrayList2.isEmpty()) {
                                Object obj = baseWidgetProvider.getView().getStateMap().get(SFConstants.VIEW_WALKTHROUGH_INDEX_LIST);
                                List list = obj instanceof List ? (List) obj : null;
                                if (list != null && !list.isEmpty()) {
                                    for (Item item : baseWidgetProvider.getView().getItems()) {
                                        HashMap<String, ArrayList<Item>> tooltipMap2 = item.getTooltipMap();
                                        if (tooltipMap2 != null && !tooltipMap2.isEmpty()) {
                                            HashMap<Object, Object> stateMap = item.getStateMap();
                                            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                                            stateMap.put(SFConstants.PARENT_OBSTRUCTION_VIEW, view);
                                        }
                                    }
                                } else if (iIntValue == 110) {
                                    for (Item item2 : baseWidgetProvider.getView().getItems()) {
                                        HashMap<String, ArrayList<Item>> tooltipMap3 = item2.getTooltipMap();
                                        if (tooltipMap3 != null && !tooltipMap3.isEmpty() && (arrayList = item2.getTooltipMap().get("auto")) != null && !arrayList.isEmpty()) {
                                            item2.getmName();
                                            item2.getmId();
                                            HashMap<Object, Object> stateMap2 = item2.getStateMap();
                                            Intrinsics.checkNotNullExpressionValue(stateMap2, "getStateMap(...)");
                                            stateMap2.put(SFConstants.PARENT_OBSTRUCTION_VIEW, view);
                                        }
                                    }
                                }
                            } else {
                                HashMap<Object, Object> stateMap3 = baseWidgetProvider.getView().getStateMap();
                                Intrinsics.checkNotNullExpressionValue(stateMap3, "getStateMap(...)");
                                stateMap3.put(SFConstants.PARENT_OBSTRUCTION_VIEW, view);
                            }
                        }
                    }
                }
            }
        }
    }
}
