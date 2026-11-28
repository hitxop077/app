package net.one97.storefront.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5FireGAEventPlugin;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\r\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¨\u0006\u0012"}, d2 = {"Lnet/one97/storefront/utils/SFYoutubeWidgetUtils;", "", "<init>", "()V", "shouldOpenExternally", "", "url", "", "openUrlExternally", "", "context", "Landroid/content/Context;", "extractVideoIdFromUrl", "isYoutubeNocookieDomain", "showPlayButton", "jsInterface", "Lnet/one97/storefront/utils/SFYouTubeJSInterface;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFYoutubeWidgetUtils {
    public static final int $stable = 0;
    private static final String ABOUT_SCHEME = "about:";
    private static final long ANALYTICS_DELAY_MS = 50;
    private static final String AUTOPLAY_PARAM = "autoplay=1";
    private static final String BORDER_RADIUS_PLACEHOLDER = "{{BORDER_RADIUS}}";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DATA_SCHEME = "data:";
    private static final String DEFAULT_DURATION_FORMAT = "00:00";
    private static final String EMBED_VIDEO_ID_REGEX = "embed/([a-zA-Z0-9_-]+)";
    private static final String ENABLE_JS_API_PARAM = "enablejsapi=1";
    private static final String FULLSCREEN_DISABLED = "fs=0";
    private static final String FULLSCREEN_PARAM = "fs=";
    private static final String FULLSCREEN_PARAM_REGEX = "fs=\\d+";
    private static final String JAVASCRIPT_SCHEME = "javascript:";
    private static final String MUTE_ENABLED = "mute=1";
    private static final String MUTE_PARAM = "mute=";
    private static final String MUTE_PARAM_REGEX = "mute=\\d+";
    private static final String QUERY_PARAMS_REGEX = "\\?.*$";
    private static final String QUERY_SEPARATOR = "&";
    private static final String QUERY_START = "?";
    private static final String TAG = "SFYoutubeWidgetUtils";
    private static final String VIDEO_ACCESSIBILITY_PLACEHOLDER = "{{VIDEO_ACCESSIBILITY}}";
    private static final String VIDEO_URL_PLACEHOLDER = "{{VIDEO_URL}}";
    private static final String YOUTUBE_ALT_URL = "https://youtube.com";
    private static final String YOUTUBE_AT_PATH = "youtube.com/@";
    private static final String YOUTUBE_CHANNEL_PATH = "youtube.com/channel/";
    private static final String YOUTUBE_C_PATH = "youtube.com/c/";
    private static final String YOUTUBE_DOMAIN = "youtube.com";
    private static final String YOUTUBE_EMBED_FULL_PATH = "youtube.com/embed/";
    private static final String YOUTUBE_EMBED_PATH = "embed";
    private static final String YOUTUBE_IFRAME_API = "iframe_api";
    private static final String YOUTUBE_MAIN_URL = "https://www.youtube.com";
    private static final String YOUTUBE_MOBILE_URL = "https://m.youtube.com";
    private static final String YOUTUBE_NOCOOKIE_DOMAIN = "youtube-nocookie.com";
    private static final String YOUTUBE_NOCOOKIE_EMBED_PATH = "youtube-nocookie.com/embed/";
    private static final String YOUTUBE_NOCOOKIE_EMBED_REGEX = "youtube-nocookie\\.com/embed/([a-zA-Z0-9_-]+)";
    private static final String YOUTUBE_SHARE_PATH = "youtube.com/share";
    private static final String YOUTUBE_SHORT_URL = "youtu.be/";
    private static final String YOUTUBE_SUBSCRIPTION_PATH = "youtube.com/subscription_center";
    private static final String YOUTUBE_USER_PATH = "youtube.com/user/";
    private static final String YOUTUBE_WATCH_PATH = "youtube.com/watch";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b&\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u00052\b\u00102\u001a\u0004\u0018\u00010\u00052\u0006\u00103\u001a\u000204J\u0010\u00105\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0005H\u0002J\u0018\u00106\u001a\u00020\u00052\u0006\u0010.\u001a\u00020/2\u0006\u00103\u001a\u000204H\u0002J*\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u00052\u0006\u0010:\u001a\u00020\u00052\b\u0010;\u001a\u0004\u0018\u00010<2\u0006\u0010=\u001a\u000204J \u0010>\u001a\u00020\u00052\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u0002042\u0006\u0010?\u001a\u000204H\u0002J,\u0010@\u001a\u00020\u00052\u0006\u0010;\u001a\u00020<2\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010B2\u0006\u0010?\u001a\u000204H\u0002J\u0010\u0010C\u001a\u00020\u00052\b\u0010;\u001a\u0004\u0018\u00010<J\u0012\u0010D\u001a\u00020\u00052\b\u0010E\u001a\u0004\u0018\u00010\u0005H\u0002J\u0014\u0010F\u001a\u0004\u0018\u00010\u00052\b\u0010;\u001a\u0004\u0018\u00010<H\u0002J\u000e\u0010G\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082T¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lnet/one97/storefront/utils/SFYoutubeWidgetUtils$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "YOUTUBE_CHANNEL_PATH", "YOUTUBE_C_PATH", "YOUTUBE_USER_PATH", "YOUTUBE_AT_PATH", "YOUTUBE_WATCH_PATH", "YOUTUBE_EMBED_PATH", "YOUTUBE_SHORT_URL", "YOUTUBE_MAIN_URL", "YOUTUBE_ALT_URL", "YOUTUBE_MOBILE_URL", "YOUTUBE_IFRAME_API", "YOUTUBE_SHARE_PATH", "YOUTUBE_SUBSCRIPTION_PATH", "YOUTUBE_EMBED_FULL_PATH", "YOUTUBE_NOCOOKIE_EMBED_PATH", "YOUTUBE_NOCOOKIE_DOMAIN", "YOUTUBE_DOMAIN", "DATA_SCHEME", "ABOUT_SCHEME", "JAVASCRIPT_SCHEME", "ENABLE_JS_API_PARAM", "FULLSCREEN_PARAM", "FULLSCREEN_DISABLED", "AUTOPLAY_PARAM", "MUTE_PARAM", "MUTE_ENABLED", "QUERY_START", "QUERY_SEPARATOR", "DEFAULT_DURATION_FORMAT", "VIDEO_URL_PLACEHOLDER", "BORDER_RADIUS_PLACEHOLDER", "VIDEO_ACCESSIBILITY_PLACEHOLDER", "YOUTUBE_NOCOOKIE_EMBED_REGEX", "EMBED_VIDEO_ID_REGEX", "FULLSCREEN_PARAM_REGEX", "MUTE_PARAM_REGEX", "QUERY_PARAMS_REGEX", "ANALYTICS_DELAY_MS", "", "generateYoutubeIframeHtml", "context", "Landroid/content/Context;", "videoLink", "borderRadius", "accessibilityLabel", "rawResourceId", "", "enhanceYouTubeUrl", "loadHtmlFromRaw", "createAnalyticsMap", "", "eventLabel", "eventAction", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "getSlotPosition", "parentPosition", "getParentPosition", H5FireGAEventPlugin.KEY_GA_DATA, "", "getFormattedCurrentTime", "formatVideoDuration", "currentTime", "getCurrentVideoTime", "getBaseUrlForWebView", "videoUrl", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void createAnalyticsMap$lambda$2(Item item, HashMap map, String str, String str2, int i10) {
            if (item != null) {
                try {
                    map.put("eventName", item.getmName());
                    String verticalName = item.getVerticalName();
                    String str3 = "";
                    if (verticalName == null) {
                        verticalName = "";
                    }
                    map.put("vertical_name", verticalName);
                    String verticalName2 = item.getVerticalName();
                    if (verticalName2 == null) {
                        verticalName2 = "";
                    }
                    map.put("vertical_name", verticalName2);
                    String screenName = item.getScreenName();
                    if (screenName == null) {
                        screenName = "";
                    }
                    map.put("screenName", screenName);
                    Object parentId = item.getParentId();
                    if (parentId == null) {
                        parentId = 0;
                    }
                    map.put("view_id", parentId);
                    Object obj = item.getmId();
                    if (obj == null) {
                        obj = 0;
                    }
                    map.put("item_id", obj);
                    Object storefrontId = item.getStorefrontId();
                    if (storefrontId == null) {
                        storefrontId = 0;
                    }
                    map.put(GAUtil.STOREFRONT_ID, storefrontId);
                    map.put("item_pos", Integer.valueOf(item.getListPosition() + 1));
                    map.put("storefront_ui_type", item.getStorefrontUiType());
                    map.put("event_category", item.getParentType());
                    map.put("name", item.getmName());
                    map.put("view_pos", Integer.valueOf(i10));
                    Companion companion = SFYoutubeWidgetUtils.INSTANCE;
                    map.put("position", companion.getSlotPosition(item, i10, item.getParentBindPosition()));
                    map.put("event_label2", companion.getFormattedCurrentTime(item));
                    String videoUrl = item.getVideoUrl();
                    if (videoUrl != null) {
                        str3 = videoUrl;
                    }
                    map.put("event_label3", UrlUtils.constructNewUrl(Uri.parse(str3), new HashMap()));
                    if (item.getCtCampaignId() != null) {
                        map.put(GAUtil.CAMPAIGN_ID, item.getCtCampaignId());
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            map.put("event_action", str);
            if (str2 != null) {
                map.put("event_label", str2);
            }
            Objects.toString(map);
            SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
        }

        private final String enhanceYouTubeUrl(String videoLink) {
            String strReplace;
            if (!StringsKt.contains$default((CharSequence) videoLink, (CharSequence) SFYoutubeWidgetUtils.QUERY_START, false, 2, (Object) null)) {
                videoLink = videoLink + "?enablejsapi=1";
            } else if (!StringsKt.contains$default((CharSequence) videoLink, (CharSequence) SFYoutubeWidgetUtils.ENABLE_JS_API_PARAM, false, 2, (Object) null)) {
                videoLink = videoLink + "&enablejsapi=1";
            }
            if (StringsKt.contains$default((CharSequence) videoLink, (CharSequence) SFYoutubeWidgetUtils.FULLSCREEN_PARAM, false, 2, (Object) null)) {
                strReplace = new Regex(SFYoutubeWidgetUtils.FULLSCREEN_PARAM_REGEX).replace(videoLink, SFYoutubeWidgetUtils.FULLSCREEN_DISABLED);
            } else {
                strReplace = videoLink + "&fs=0";
            }
            if (!StringsKt.contains$default((CharSequence) strReplace, (CharSequence) SFYoutubeWidgetUtils.AUTOPLAY_PARAM, false, 2, (Object) null)) {
                return strReplace;
            }
            if (StringsKt.contains$default((CharSequence) strReplace, (CharSequence) SFYoutubeWidgetUtils.MUTE_PARAM, false, 2, (Object) null)) {
                return new Regex(SFYoutubeWidgetUtils.MUTE_PARAM_REGEX).replace(strReplace, SFYoutubeWidgetUtils.MUTE_ENABLED);
            }
            return strReplace + "&mute=1";
        }

        private final String formatVideoDuration(String currentTime) {
            double d10;
            if (currentTime != null) {
                try {
                    d10 = Double.parseDouble(currentTime);
                } catch (Exception e10) {
                    e10.getMessage();
                    return SFYoutubeWidgetUtils.DEFAULT_DURATION_FORMAT;
                }
            } else {
                d10 = 0.0d;
            }
            double d11 = 60;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.ROOT, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf((int) (d10 / d11)), Integer.valueOf((int) (d10 % d11))}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        private final String getCurrentVideoTime(Item item) {
            Object videoStateFromKey = item != null ? item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.VIDEO_CURRENT_POS) : null;
            if (videoStateFromKey instanceof String) {
                return (String) videoStateFromKey;
            }
            return null;
        }

        private final String getParentPosition(Item item, Map<String, ? extends Object> gaData, int parentPosition) {
            return (gaData.isEmpty() || !gaData.containsKey(GAUtil.KEY_PREV_WIDGET_POSITION)) ? String.valueOf(parentPosition + 1) : String.valueOf(gaData.get(GAUtil.KEY_PREV_WIDGET_POSITION));
        }

        private final String getSlotPosition(Item item, int position, int parentPosition) {
            Map<String, Object> gaData = item.getGaData();
            Intrinsics.checkNotNullExpressionValue(gaData, "getGaData(...)");
            return "slot_" + (position + 1) + "_" + getParentPosition(item, gaData, parentPosition) + "_" + item.getItemListSize();
        }

        private final String loadHtmlFromRaw(Context context, int rawResourceId) {
            try {
                InputStream inputStreamOpenRawResource = context.getResources().openRawResource(rawResourceId);
                Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8), 8192);
                String text = TextStreamsKt.readText(bufferedReader);
                bufferedReader.close();
                inputStreamOpenRawResource.close();
                return text;
            } catch (Exception e10) {
                e10.getMessage();
                return "";
            }
        }

        public final void createAnalyticsMap(final String eventLabel, final String eventAction, final Item item, final int position) {
            Intrinsics.checkNotNullParameter(eventAction, "eventAction");
            final HashMap map = new HashMap();
            new Handler().postDelayed(new Runnable() { // from class: net.one97.storefront.utils.ANa7XE
                @Override // java.lang.Runnable
                public final void run() {
                    SFYoutubeWidgetUtils.Companion.createAnalyticsMap$lambda$2(item, map, eventAction, eventLabel, position);
                }
            }, 50L);
        }

        public final String generateYoutubeIframeHtml(Context context, String videoLink, String borderRadius, String accessibilityLabel, int rawResourceId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(videoLink, "videoLink");
            Intrinsics.checkNotNullParameter(borderRadius, "borderRadius");
            return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(loadHtmlFromRaw(context, rawResourceId), SFYoutubeWidgetUtils.VIDEO_URL_PLACEHOLDER, enhanceYouTubeUrl(videoLink), false, 4, (Object) null), SFYoutubeWidgetUtils.BORDER_RADIUS_PLACEHOLDER, borderRadius, false, 4, (Object) null), SFYoutubeWidgetUtils.VIDEO_ACCESSIBILITY_PLACEHOLDER, accessibilityLabel == null ? "" : accessibilityLabel, false, 4, (Object) null);
        }

        public final String getFormattedCurrentTime(Item item) {
            return formatVideoDuration(getCurrentVideoTime(item));
        }

        private Companion() {
        }

        public final String getBaseUrlForWebView(String videoUrl) {
            Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
            try {
                Uri uri = Uri.parse(videoUrl);
                String scheme = uri.getScheme();
                if (scheme == null) {
                    scheme = "https";
                }
                String host = uri.getHost();
                if (host == null) {
                    host = "www.youtube-nocookie.com";
                }
                return scheme + "://" + host + "/";
            } catch (Exception e10) {
                e10.getMessage();
                return YXAkFhvmrjl.VpRqwvDcjfnrfRh;
            }
        }
    }

    public final String extractVideoIdFromUrl(String url) {
        MatchResult matchResultFind$default;
        List<String> groupValues;
        String str;
        List<String> groupValues2;
        String str2;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            if (!StringsKt.contains$default((CharSequence) url, (CharSequence) YOUTUBE_NOCOOKIE_EMBED_PATH, false, 2, (Object) null)) {
                return (!StringsKt.contains$default((CharSequence) url, (CharSequence) YOUTUBE_EMBED_FULL_PATH, false, 2, (Object) null) || (matchResultFind$default = Regex.find$default(new Regex(EMBED_VIDEO_ID_REGEX), url, 0, 2, null)) == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = groupValues.get(1)) == null) ? "" : str;
            }
            MatchResult matchResultFind$default2 = Regex.find$default(new Regex(YOUTUBE_NOCOOKIE_EMBED_REGEX), url, 0, 2, null);
            if (matchResultFind$default2 != null) {
                return matchResultFind$default2.getGroupValues().get(1);
            }
            MatchResult matchResultFind$default3 = Regex.find$default(new Regex(EMBED_VIDEO_ID_REGEX), url, 0, 2, null);
            return (matchResultFind$default3 == null || (groupValues2 = matchResultFind$default3.getGroupValues()) == null || (str2 = groupValues2.get(1)) == null) ? "" : str2;
        } catch (Exception e10) {
            e10.getMessage();
            return "";
        }
    }

    public final boolean isYoutubeNocookieDomain(String url) {
        if (url == null) {
            return false;
        }
        try {
            String host = Uri.parse(url).getHost();
            if (host == null) {
                host = "";
            }
            return StringsKt.contains$default((CharSequence) host, (CharSequence) YOUTUBE_NOCOOKIE_DOMAIN, false, 2, (Object) null);
        } catch (Exception e10) {
            e10.getMessage();
            return false;
        }
    }

    public final void openUrlExternally(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (url == null) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final boolean shouldOpenExternally(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt.contains$default((CharSequence) url, (CharSequence) YOUTUBE_CHANNEL_PATH, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) url, (CharSequence) YOUTUBE_C_PATH, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) url, (CharSequence) YOUTUBE_USER_PATH, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) url, (CharSequence) YOUTUBE_AT_PATH, false, 2, (Object) null)) {
            return true;
        }
        if (StringsKt.contains$default((CharSequence) url, (CharSequence) YOUTUBE_WATCH_PATH, false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) url, (CharSequence) "embed", false, 2, (Object) null)) {
            return true;
        }
        if ((StringsKt.contains$default((CharSequence) url, (CharSequence) YOUTUBE_SHORT_URL, false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) url, (CharSequence) "embed", false, 2, (Object) null)) || Intrinsics.areEqual(url, YOUTUBE_MAIN_URL) || Intrinsics.areEqual(url, YOUTUBE_ALT_URL) || Intrinsics.areEqual(url, YOUTUBE_MOBILE_URL)) {
            return true;
        }
        if ((StringsKt.contains$default((CharSequence) url, (CharSequence) YOUTUBE_DOMAIN, false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) url, (CharSequence) "embed", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) url, (CharSequence) YOUTUBE_IFRAME_API, false, 2, (Object) null)) || StringsKt.contains$default((CharSequence) url, (CharSequence) YOUTUBE_SHARE_PATH, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) url, (CharSequence) YOUTUBE_SUBSCRIPTION_PATH, false, 2, (Object) null)) {
            return true;
        }
        return (StringsKt.contains$default((CharSequence) url, (CharSequence) YOUTUBE_EMBED_FULL_PATH, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) url, (CharSequence) YOUTUBE_IFRAME_API, false, 2, (Object) null) || StringsKt.startsWith$default(url, DATA_SCHEME, false, 2, (Object) null) || StringsKt.startsWith$default(url, ABOUT_SCHEME, false, 2, (Object) null) || StringsKt.startsWith$default(url, JAVASCRIPT_SCHEME, false, 2, (Object) null)) ? false : true;
    }

    public final void showPlayButton(SFYouTubeJSInterface jsInterface) {
        if (jsInterface != null) {
            jsInterface.showPlayButton();
        }
    }
}
