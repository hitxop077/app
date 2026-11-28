package net.one97.storefront.ads.utils;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.ads.AdsSDK;
import net.one97.storefront.ads.modal.AdsEntity;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lnet/one97/storefront/ads/utils/AdsSignalEventLogger;", "", "<init>", "()V", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdsSignalEventLogger {
    public static final int $stable = 0;
    public static final String ADS_SELECTION_ID = "ads_selection_id";
    public static final String AD_SDK = "AD_SDK";
    public static final String BANNER_ID = "bannerId";
    public static final int CLICK_PIXEL = 2;
    public static final String CUSTOM_EVENT = "custom_event";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EVENT_ACTION = "event_action";
    public static final String EVENT_CATEGORY = "event_category";
    public static final String EVENT_CATEGORY_VALUE = "sf_ads_sdk";
    public static final String EVENT_LABEL = "event_label";
    public static final String EVENT_LABEL_2 = "event_label2";
    public static final String EVENT_LABEL_3 = "event_label3";
    public static final String EVENT_LABEL_4 = "event_label4";
    public static final String EVENT_LABEL_5 = "event_label5";
    public static final String FAILED_ = "_failed";
    public static final int IMPRESSION_PIXEL = 1;
    public static final String ITEM_ID = "item_id";
    public static final String ITEM_POSITION = "item_pos";
    public static final String OM_AD_EVENT_CREATION_FAILED = "om_ad_event_created_failed";
    public static final String OM_MEDIA_EVENT_AD_USER_INTERACTION_FAILED = "om_media_event_ad_user_interaction_failed";
    public static final String OM_MEDIA_EVENT_BUFFER_FINISH_FAILED = "om_media_event_buffer_finish_failed";
    public static final String OM_MEDIA_EVENT_BUFFER_START_FAILED = "om_media_event_buffer_start_failed";
    public static final String OM_MEDIA_EVENT_CREATION_FAILED = "om_media_event_created_failed";
    public static final String OM_MEDIA_EVENT_PAUSE_FAILED = "om_media_event_pause_failed";
    public static final String OM_MEDIA_EVENT_RESUME_FAILED = "om_media_event_resume_failed";
    public static final String OM_MEDIA_EVENT_START_FAILED = "om_media_event_start_failed";
    public static final String OM_MEDIA_EVENT_VOLUME_CHANGE_FAILED = "om_media_event_volume_change_failed";
    public static final String OM_SDK_VERSION_INCOMPATIBLE = "om_sdk_version_incompatible";
    public static final String OM_SESSION_CREATION_FAILED = "om_session_created_failed";
    public static final String OM_SESSION_ERROR = "om_session_error";
    public static final String OM_SESSION_FINISH = "om_session_finish";
    public static final String OM_SESSION_IMPRESSION_FAILED = "om_session_impression_failed";
    public static final String OM_SESSION_IMPRESSION_REGISTERED = "om_session_impression_registered";
    public static final String OM_SESSION_OBSTRUCTION_LOAD_FAILED = "om_session_obstruction_load_failed";
    public static final String OM_SESSION_REGISTERING_VIEW_ERROR = "om_session_registered_failed";
    public static final String OM_SESSION_START = "om_session_start";
    public static final String OM_SESSION_START_FAILED = "om_session_start_failed";
    public static final String PIXEL_ = "pixel_";
    public static final int QUARTILE = 3;
    public static final String SCREEN_NAME = "screenName";
    public static final String SF_ADS = "sf_ads";
    public static final String SF_CLICK_PIXEL_FIRE = "sf_click_pixel_fire";
    public static final String SF_CLICK_PIXEL_FIRE_STATUS = "sf_click_pixel_fire_status";
    public static final String SF_IMPRESSION_PIXEL_FIRE = "sf_impression_pixel_fire";
    public static final String SF_IMPRESSION_PIXEL_FIRE_STATUS = "sf_impression_pixel_fire_status";
    public static final String SF_QUARTILE_FIRE = "sf_quartile_fire";
    public static final String SF_QUARTILE_FIRE_STATUS = "sf_quartile_fire_status";
    public static final String VERTICAL_NAME = "vertical_name";
    public static final String VIEWABLE_IMPRESSION = "viewable_impression";
    public static final int VIEWABLE_IMPRESSION_PERCENTAGE = 50;
    public static final long VIEWABLE_IMPRESSION_TIME = 1000;
    public static final long VIEWABLE_IMPRESSION_TIME_VIDEO = 2000;
    public static final String VIEW_ID = "view_id";
    public static final String VIEW_POSITION = "view_pos";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b-\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0002STB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013JA\u0010\u0017\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001aR\u0014\u0010 \u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u001aR\u0014\u0010!\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u0014\u0010\"\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u001aR\u0014\u0010#\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u001aR\u0014\u0010$\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u001aR\u0014\u0010%\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u001aR\u0014\u0010&\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u001aR\u0014\u0010'\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u001aR\u0014\u0010(\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\u001aR\u0014\u0010)\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010\u001aR\u0014\u0010*\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010\u001aR\u0014\u0010+\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\u001aR\u0014\u0010,\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010\u001aR\u0014\u0010-\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010\u001aR\u0014\u0010.\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010\u001aR\u0014\u0010/\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010\u001aR\u0014\u00100\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010\u001aR\u0014\u00101\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010\u001aR\u0014\u00102\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b2\u0010\u001aR\u0014\u00103\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u0010\u001aR\u0014\u00104\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b4\u0010\u001aR\u0014\u00105\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u0010\u001aR\u0014\u00106\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b6\u0010\u001aR\u0014\u00107\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u0010\u001aR\u0014\u00108\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b8\u0010\u001aR\u0014\u00109\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u0010\u001aR\u0014\u0010:\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u0010\u001aR\u0014\u0010;\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u0010\u001aR\u0014\u0010<\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u0010\u001aR\u0014\u0010=\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b=\u0010\u001aR\u0014\u0010?\u001a\u00020>8\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010A\u001a\u00020>8\u0006X\u0086T¢\u0006\u0006\n\u0004\bA\u0010@R\u0014\u0010B\u001a\u00020>8\u0006X\u0086T¢\u0006\u0006\n\u0004\bB\u0010@R\u0014\u0010C\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bC\u0010\u001aR\u0014\u0010D\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010\u001aR\u0014\u0010E\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bE\u0010\u001aR\u0014\u0010F\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bF\u0010\u001aR\u0014\u0010G\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bG\u0010\u001aR\u0014\u0010H\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u0010\u001aR\u0014\u0010I\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bI\u0010\u001aR\u0014\u0010J\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bJ\u0010\u001aR\u0014\u0010K\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bK\u0010\u001aR\u0014\u0010L\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bL\u0010\u001aR\u0014\u0010M\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bM\u0010\u001aR\u0014\u0010O\u001a\u00020N8\u0006X\u0086T¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010Q\u001a\u00020N8\u0006X\u0086T¢\u0006\u0006\n\u0004\bQ\u0010PR\u0014\u0010R\u001a\u00020>8\u0006X\u0086T¢\u0006\u0006\n\u0004\bR\u0010@¨\u0006U"}, d2 = {"Lnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion;", "", "<init>", "()V", "Lnet/one97/storefront/ads/modal/AdsEntity;", "sfAdEntity", "LC1/AAnYcst;", "adSession", "", "", "getCommonMapDetails", "(Lnet/one97/storefront/ads/modal/AdsEntity;LC1/AAnYcst;)Ljava/util/Map;", "msg", "", "logMsg", "(Ljava/lang/String;)V", "", "signalEvents", "logEvents", "(Ljava/util/Map;)V", "eventAction", "eventLabel2", "eventLabel5", "fireSignalEvents", "(Lnet/one97/storefront/ads/modal/AdsEntity;LC1/AAnYcst;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "VIEW_ID", "Ljava/lang/String;", "ITEM_ID", "BANNER_ID", "ADS_SELECTION_ID", "VIEW_POSITION", "ITEM_POSITION", "EVENT_ACTION", "VERTICAL_NAME", "SCREEN_NAME", "EVENT_CATEGORY", "EVENT_CATEGORY_VALUE", "EVENT_LABEL", "EVENT_LABEL_2", "EVENT_LABEL_3", "EVENT_LABEL_4", "EVENT_LABEL_5", "CUSTOM_EVENT", "OM_SESSION_IMPRESSION_REGISTERED", "OM_SESSION_START", "OM_SESSION_FINISH", "OM_SESSION_ERROR", "OM_SDK_VERSION_INCOMPATIBLE", "OM_SESSION_CREATION_FAILED", "OM_SESSION_REGISTERING_VIEW_ERROR", "OM_SESSION_START_FAILED", "OM_SESSION_OBSTRUCTION_LOAD_FAILED", "OM_SESSION_IMPRESSION_FAILED", "OM_AD_EVENT_CREATION_FAILED", "OM_MEDIA_EVENT_CREATION_FAILED", "OM_MEDIA_EVENT_VOLUME_CHANGE_FAILED", "OM_MEDIA_EVENT_START_FAILED", "OM_MEDIA_EVENT_PAUSE_FAILED", "OM_MEDIA_EVENT_RESUME_FAILED", "OM_MEDIA_EVENT_BUFFER_START_FAILED", "OM_MEDIA_EVENT_BUFFER_FINISH_FAILED", "OM_MEDIA_EVENT_AD_USER_INTERACTION_FAILED", "", "IMPRESSION_PIXEL", "I", "CLICK_PIXEL", "QUARTILE", "FAILED_", "PIXEL_", "SF_ADS", AdsSignalEventLogger.AD_SDK, "SF_IMPRESSION_PIXEL_FIRE", "SF_CLICK_PIXEL_FIRE", "SF_QUARTILE_FIRE", "SF_IMPRESSION_PIXEL_FIRE_STATUS", "SF_CLICK_PIXEL_FIRE_STATUS", "SF_QUARTILE_FIRE_STATUS", "VIEWABLE_IMPRESSION", "", "VIEWABLE_IMPRESSION_TIME", "J", "VIEWABLE_IMPRESSION_TIME_VIDEO", "VIEWABLE_IMPRESSION_PERCENTAGE", "VideoWidgetQuartile", "SfImpressionType", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion$SfImpressionType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "BANNER", "VIDEO", "HTML_DISPLAY", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public enum SfImpressionType {
            BANNER(SFConstants.BANNER_TYPE),
            VIDEO("video"),
            HTML_DISPLAY("html_display");

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
            private final String value;

            SfImpressionType(String str) {
                this.value = str;
            }

            public static EnumEntries<SfImpressionType> getEntries() {
                return $ENTRIES;
            }

            public final String getValue() {
                return this.value;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion$VideoWidgetQuartile;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "QUARTILE_25", "QUARTILE_50", "QUARTILE_75", "QUARTILE_100", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public enum VideoWidgetQuartile {
            QUARTILE_25(SFConstants.QUARTILE_25),
            QUARTILE_50(SFConstants.QUARTILE_50),
            QUARTILE_75(SFConstants.QUARTILE_75),
            QUARTILE_100(SFConstants.QUARTILE_100);

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
            private final String value;

            VideoWidgetQuartile(String str) {
                this.value = str;
            }

            public static EnumEntries<VideoWidgetQuartile> getEntries() {
                return $ENTRIES;
            }

            public final String getValue() {
                return this.value;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void fireSignalEvents$default(Companion companion, AdsEntity adsEntity, C1.AAnYcst aAnYcst, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                str2 = null;
            }
            if ((i10 & 16) != 0) {
                str3 = null;
            }
            companion.fireSignalEvents(adsEntity, aAnYcst, str, str2, str3);
        }

        private final Map<String, Object> getCommonMapDetails(AdsEntity sfAdEntity, C1.AAnYcst adSession) {
            String value;
            SfImpressionType sfImpressionType;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("screenName", String.valueOf(sfAdEntity != null ? sfAdEntity.getScreenName() : null));
            linkedHashMap.put("vertical_name", String.valueOf(sfAdEntity != null ? sfAdEntity.getVerticalName() : null));
            linkedHashMap.put("view_id", String.valueOf(sfAdEntity != null ? sfAdEntity.getViewId() : null));
            linkedHashMap.put("item_id", String.valueOf(sfAdEntity != null ? sfAdEntity.getId() : null));
            linkedHashMap.put("bannerId", String.valueOf(sfAdEntity != null ? sfAdEntity.getId() : null));
            linkedHashMap.put("ads_selection_id", String.valueOf(sfAdEntity != null ? sfAdEntity.getAdsSelectionId() : null));
            linkedHashMap.put("event_label3", String.valueOf(sfAdEntity != null ? sfAdEntity.getAdsSelectionId() : null));
            if (sfAdEntity == null || (sfImpressionType = sfAdEntity.getSfImpressionType()) == null || (value = sfImpressionType.getValue()) == null) {
                value = "";
            }
            linkedHashMap.put("event_label4", value);
            linkedHashMap.put("view_pos", String.valueOf(sfAdEntity != null ? sfAdEntity.getListPosition() : null));
            linkedHashMap.put("item_pos", String.valueOf(sfAdEntity != null ? sfAdEntity.getItemPosition() : null));
            linkedHashMap.put("event_label", String.valueOf(sfAdEntity != null ? sfAdEntity.getAdId() : null));
            logMsg("getCommonMapDetails: " + linkedHashMap);
            return linkedHashMap;
        }

        public final void fireSignalEvents(AdsEntity sfAdEntity, C1.AAnYcst adSession, String eventAction, String eventLabel2, String eventLabel5) {
            Intrinsics.checkNotNullParameter(eventAction, "eventAction");
            logMsg("fireSignalEvents: " + eventAction);
            HashMap map = new HashMap();
            map.put("event_action", eventAction);
            if (eventLabel2 != null) {
                map.put("event_label2", eventLabel2);
            }
            if (eventLabel5 != null) {
                map.put("event_label5", eventLabel5);
            }
            map.put("event_category", "sf_ads_sdk");
            map.putAll(getCommonMapDetails(sfAdEntity, adSession));
            if ((sfAdEntity != null ? sfAdEntity.getSfImpressionType() : null) != SfImpressionType.VIDEO || !Intrinsics.areEqual(eventAction, AdsSignalEventLogger.OM_SESSION_FINISH)) {
                logEvents(map);
                return;
            }
            logMsg("✅✅✅✅✅ Signal Data Fired For Work Manager ✅✅✅✅✅ : " + eventAction);
            AdsSDK.INSTANCE.receiveSignalEventDataForWorkManager(map);
        }

        @JvmStatic
        public final void logEvents(Map<String, Object> signalEvents) {
            Intrinsics.checkNotNullParameter(signalEvents, "signalEvents");
            logMsg("✅✅✅✅✅ Signal Data Fired ✅✅✅✅✅ : " + signalEvents);
            AdsSDK.INSTANCE.receiveSignalEventData(signalEvents);
        }

        public final void logMsg(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            Thread.currentThread().getName();
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final void logEvents(Map<String, Object> map) {
        INSTANCE.logEvents(map);
    }
}
