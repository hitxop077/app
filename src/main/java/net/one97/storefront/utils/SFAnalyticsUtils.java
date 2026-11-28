package net.one97.storefront.utils;

import android.content.Context;
import androidx.navigation.internal.BX.meAnPBps;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.JsonObject;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.client.internal.SFRVObserver;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.threading.Task;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0017\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006J \u0010\u0019\u001a\u00020\u000f2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007J\u001e\u0010\u001b\u001a\u00020\u000f2\u0016\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u001dj\b\u0012\u0004\u0012\u00020\u0011`\u001eJ¥\u0001\u0010\u001f\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020#2O\b\u0002\u0010$\u001aI\u0012\u0013\u0012\u00110#¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u000f\u0018\u00010%2:\b\u0002\u0010*\u001a4\u0012\u0013\u0012\u00110#¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u000f\u0018\u00010+J0\u0010-\u001a\u00020\u000f2&\u0010.\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010/j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u0001`0H\u0007J6\u00101\u001a\u00020\u000f2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0006J\u0018\u00106\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u00107\u001a\u00020\u0006J\"\u00108\u001a\u00020\u00062\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00062\u0006\u00109\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\u0006J\u0006\u0010;\u001a\u00020\u0006J\u0006\u0010<\u001a\u00020\tJ,\u0010=\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010/j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001`02\b\u0010>\u001a\u0004\u0018\u00010?J$\u0010@\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010A\u001a\u0004\u0018\u00010\u00062\b\u0010B\u001a\u0004\u0018\u00010\u0006JT\u0010C\u001a&\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010/j\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001`02\b\u0010D\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010A\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u0006R\u001e\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006F"}, d2 = {"Lnet/one97/storefront/utils/SFAnalyticsUtils;", "", "<init>", "()V", "pulseComplianceList", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "homeHawkeyeLogging", "", "getHomeHawkeyeLogging", "()Z", "homeHawkeyeLogging$delegate", "Lkotlin/Lazy;", "handleGAImpression", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "", "igaHandlerListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "path", "isWidgetWhitelistedForPulseCompliance", "type", "logPulseJourney", "string", "fireFilteredItemImpression", "items", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "setScrollObserverForImpression", "action", "Lnet/one97/storefront/widgets/callback/CustomAction;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "onScrolledListener", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "dx", "dy", "onScrollStateChangedListener", "Lkotlin/Function2;", "newState", "sendCustomEventForCrash", "hashMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "logInterstitialStateOnHawkeye", "customMessage", "customMessage1", "customMessage2", "eventDescription", "logEventToHawkeye", "detail", "getDetails", "requestId", "itemId", "getCurrentTime", "logHomeHawkeyeLogging", "getCustomTraceMap", "sfPopupView", "Lnet/one97/storefront/modal/sfcommon/View;", "fireCustomEventForSFPopup", "eventAction", "reason", "getCustomEventMapForPDSPopup", "viewType", "eventValue", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFAnalyticsUtils {
    public static final int $stable;
    public static final SFAnalyticsUtils INSTANCE = new SFAnalyticsUtils();

    /* JADX INFO: renamed from: homeHawkeyeLogging$delegate, reason: from kotlin metadata */
    private static final Lazy homeHawkeyeLogging;
    private static final HashSet<String> pulseComplianceList;

    static {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add(ViewHolderFactory.TYPE_BANNER_2);
        hashSet.add(ViewHolderFactory.TYPE_BANNER_3);
        hashSet.add(ViewHolderFactory.TYPE_THIN_SMALL_BANNER);
        hashSet.add(ViewHolderFactory.TYPE_PORTRAIT_3XN);
        pulseComplianceList = hashSet;
        homeHawkeyeLogging = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.CWlPQz9u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(SFAnalyticsUtils.homeHawkeyeLogging_delegate$lambda$1());
            }
        });
        $stable = 8;
    }

    private SFAnalyticsUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fireCustomEventForSFPopup$lambda$12(Item item, String str, String str2) {
        HashMap<String, Object> customEventMapForPDSPopup = INSTANCE.getCustomEventMapForPDSPopup(item != null ? item.getParentType() : null, item, str, str2);
        if (customEventMapForPDSPopup != null) {
            customEventMapForPDSPopup.put("vertical_name", item != null ? item.getVerticalName() : null);
        }
        if (customEventMapForPDSPopup != null) {
            customEventMapForPDSPopup.put("screenName", item != null ? item.getScreenName() : null);
        }
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", customEventMapForPDSPopup, SFArtifact.getInstance().getContext());
    }

    public static /* synthetic */ HashMap getCustomEventMapForPDSPopup$default(SFAnalyticsUtils sFAnalyticsUtils, String str, Item item, String str2, String str3, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        return sFAnalyticsUtils.getCustomEventMapForPDSPopup(str, item, str2, str3);
    }

    public static /* synthetic */ String getDetails$default(SFAnalyticsUtils sFAnalyticsUtils, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return sFAnalyticsUtils.getDetails(str, str2, str3);
    }

    private final boolean getHomeHawkeyeLogging() {
        return ((Boolean) homeHawkeyeLogging.getValue()).booleanValue();
    }

    public static /* synthetic */ void handleGAImpression$default(SFAnalyticsUtils sFAnalyticsUtils, Item item, int i10, IGAHandlerListener iGAHandlerListener, String str, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str = null;
        }
        sFAnalyticsUtils.handleGAImpression(item, i10, iGAHandlerListener, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean homeHawkeyeLogging_delegate$lambda$1() {
        return SFArtifact.getInstance().getCommunicationListener().getGTMBoolean("homeHawkeyeLogging", false);
    }

    public static /* synthetic */ void logInterstitialStateOnHawkeye$default(SFAnalyticsUtils sFAnalyticsUtils, String str, String str2, String str3, String str4, int i10, Object obj) {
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
        sFAnalyticsUtils.logInterstitialStateOnHawkeye(str, str2, str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void logInterstitialStateOnHawkeye$lambda$10(String str, String str2, String str3, String str4) {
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

    public static /* synthetic */ void logPulseJourney$default(String str, Item item, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            item = null;
        }
        logPulseJourney(str, item);
    }

    @JvmStatic
    public static final void sendCustomEventForCrash(HashMap<String, Object> hashMap) {
        if (hashMap != null) {
            Context context = SFArtifact.getInstance().getContext();
            hashMap.put("vertical_name", "StoreFront");
            hashMap.put("event_action", "Crash_log");
            hashMap.put(GAUtil.EVENT, "custom_event");
            SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", hashMap, context);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setScrollObserverForImpression$default(SFAnalyticsUtils sFAnalyticsUtils, CustomAction customAction, RecyclerView recyclerView, Function3 function3, Function2 function2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function3 = null;
        }
        if ((i10 & 8) != 0) {
            function2 = null;
        }
        sFAnalyticsUtils.setScrollObserverForImpression(customAction, recyclerView, function3, function2);
    }

    public final void fireCustomEventForSFPopup(final Item item, final String eventAction, final String reason) {
        try {
            Task.runOnIOThread(new Runnable() { // from class: net.one97.storefront.utils.BgOcqi
                @Override // java.lang.Runnable
                public final void run() {
                    SFAnalyticsUtils.fireCustomEventForSFPopup$lambda$12(item, eventAction, reason);
                }
            });
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void fireFilteredItemImpression(ArrayList<Item> items) {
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

    public final String getCurrentTime() {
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
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
    
        if (r9 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
    
        if (r9.length() != 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006e, code lost:
    
        r1.put("event_label", r8.getCtCampaignId());
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
    
        r1.put("event_label", r8.getParentId() + "_" + r8.getmId());
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0095, code lost:
    
        r1.put("vertical_name", "/");
        r1.put("screenName", "/");
        r1.put("event_category", r7);
        r7 = r8.getStorefrontId();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00aa, code lost:
    
        if (r7 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ad, code lost:
    
        r2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ae, code lost:
    
        r1.put(net.one97.storefront.utils.GAUtil.STOREFRONT_ID, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b3, code lost:
    
        if (r10 == null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b9, code lost:
    
        if (r10.length() != 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00bc, code lost:
    
        r1.put("event_value", r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c1, code lost:
    
        r7 = net.one97.storefront.common.SFArtifact.getInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c5, code lost:
    
        if (r7 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c7, code lost:
    
        r7 = r7.getCommunicationListener();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00cb, code lost:
    
        if (r7 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00cd, code lost:
    
        r8 = net.one97.storefront.common.SFArtifact.getInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d1, code lost:
    
        if (r8 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d3, code lost:
    
        r0 = r8.getContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d7, code lost:
    
        r0 = java.lang.Boolean.valueOf(r7.isDarkThemeEnabled(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00df, code lost:
    
        r1.put("is_dark", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e4, code lost:
    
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
    public final java.util.HashMap<java.lang.String, java.lang.Object> getCustomEventMapForPDSPopup(java.lang.String r7, net.one97.storefront.modal.sfcommon.Item r8, java.lang.String r9, java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.utils.SFAnalyticsUtils.getCustomEventMapForPDSPopup(java.lang.String, net.one97.storefront.modal.sfcommon.Item, java.lang.String, java.lang.String):java.util.HashMap");
    }

    public final String getDetails(String detail, String requestId, String itemId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        if (detail == null) {
            return "requestId = " + requestId + " | itemId = " + itemId + " | time = " + getCurrentTime();
        }
        return detail + " | requestId = " + requestId + " | itemId = " + itemId + " | time =" + getCurrentTime();
    }

    public final void handleGAImpression(Item item, int position, IGAHandlerListener igaHandlerListener, String path) {
        if (!(item != null ? item.isGACompliant() : false)) {
            SFConstants.logMsg("handleGAImpression not gaCompliant " + SFConstants.getItemDetails(item));
            logPulseJourney("Not GA compliant!! message-path " + path, item);
            return;
        }
        logPulseJourney("Ga compliance pass, message-path -> " + path + "  Note:[DID NOT CHECK ID Yet!! see futher logs/api call if GA is actually fired]", item);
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

    public final boolean isWidgetWhitelistedForPulseCompliance(String type) {
        return CollectionsKt.contains(pulseComplianceList, type);
    }

    public final void logEventToHawkeye(Item item, String detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        Long l10 = item != null ? item.getmItemId() : 0L;
        String adRequestId = item != null ? item.getAdRequestId() : "";
        String parentType = item != null ? item.getParentType() : "NA";
        Intrinsics.checkNotNull(adRequestId);
        logInterstitialStateOnHawkeye(SFConstants.POPUP_NOT_SHOWN, parentType, getDetails(detail, adRequestId, l10.toString()), null);
    }

    public final boolean logHomeHawkeyeLogging() {
        return getHomeHawkeyeLogging();
    }

    public final void logInterstitialStateOnHawkeye(final String customMessage, final String customMessage1, final String customMessage2, final String eventDescription) {
        Task.runOnIOThread(new Runnable() { // from class: net.one97.storefront.utils.YcaGN
            @Override // java.lang.Runnable
            public final void run() {
                SFAnalyticsUtils.logInterstitialStateOnHawkeye$lambda$10(customMessage, customMessage1, customMessage2, eventDescription);
            }
        });
    }

    public final void setScrollObserverForImpression(CustomAction action, RecyclerView recyclerView, final Function3<? super RecyclerView, ? super Integer, ? super Integer, Unit> onScrolledListener, final Function2<? super RecyclerView, ? super Integer, Unit> onScrollStateChangedListener) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        final SFRVObserver hostRVObserver = CustomActionHelper.INSTANCE.getHostRVObserver(action);
        recyclerView.addOnScrollListener(new RecyclerView.AXWzg4r() { // from class: net.one97.storefront.utils.SFAnalyticsUtils.setScrollObserverForImpression.1
            @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
            public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                RecyclerView.AXWzg4r scrollListener;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, newState);
                SFRVObserver sFRVObserver = hostRVObserver;
                if (sFRVObserver != null && (scrollListener = sFRVObserver.getScrollListener()) != null) {
                    scrollListener.onScrollStateChanged(recyclerView2, newState);
                }
                Function2<RecyclerView, Integer, Unit> function2 = onScrollStateChangedListener;
                if (function2 != null) {
                    function2.invoke(recyclerView2, Integer.valueOf(newState));
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                RecyclerView.AXWzg4r scrollListener;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                SFRVObserver sFRVObserver = hostRVObserver;
                if (sFRVObserver != null && (scrollListener = sFRVObserver.getScrollListener()) != null) {
                    scrollListener.onScrolled(recyclerView2, dx, dy);
                }
                Function3<RecyclerView, Integer, Integer, Unit> function3 = onScrolledListener;
                if (function3 != null) {
                    function3.invoke(recyclerView2, Integer.valueOf(dx), Integer.valueOf(dy));
                }
            }
        });
    }

    public final HashMap<String, Object> getCustomTraceMap(View sfPopupView) {
        Context context;
        String userId;
        String adRequestId;
        Object id2;
        String gaKey;
        String verticalName;
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", meAnPBps.KRe);
        String str = "/";
        if ((sfPopupView != null ? sfPopupView.getVerticalName() : null) != null) {
            if (sfPopupView == null || (verticalName = sfPopupView.getVerticalName()) == null) {
                verticalName = "/";
            }
            map.put("vertical_name", verticalName);
        }
        if ((sfPopupView != null ? sfPopupView.getGaKey() : null) != null) {
            if (sfPopupView != null && (gaKey = sfPopupView.getGaKey()) != null) {
                str = gaKey;
            }
            map.put("screenName", str);
        }
        String str2 = " ";
        if ((sfPopupView != null ? sfPopupView.getId() : null) != null) {
            if (sfPopupView == null || (id2 = sfPopupView.getId()) == null) {
                id2 = " ";
            }
            map.put("event_category", id2);
        }
        if ((sfPopupView != null ? sfPopupView.getAdRequestId() : null) != null) {
            if (sfPopupView != null && (adRequestId = sfPopupView.getAdRequestId()) != null) {
                str2 = adRequestId;
            }
            map.put("event_label2", str2);
        }
        if ((sfPopupView != null ? Boolean.valueOf(sfPopupView.isCacheResponse()) : null) != null) {
            map.put("event_label3", Boolean.valueOf(sfPopupView != null ? sfPopupView.isCacheResponse() : false));
        }
        SFArtifact sFArtifact = SFArtifact.getInstance();
        if (sFArtifact != null && (context = sFArtifact.getContext()) != null && (userId = SFArtifact.getInstance().getCommunicationListener().getUserId(context)) != null) {
            map.put("event_value", userId);
        }
        return map;
    }

    @JvmStatic
    public static final void logPulseJourney(String string, Item item) {
    }
}
