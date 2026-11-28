package net.one97.storefront.utils;

import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lnet/one97/storefront/utils/SFViewUtils;", "", "<init>", "()V", "sfRecentCacheItemSupportFamily", "", "", "isSFCacheManagerConfig", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "isSFVerticalDataFetchingConfig", "isSFCacheItemConfig", "isSFRecentCacheItemSupportedFamily", "type", "shouldIgnoreCacheResponse", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFViewUtils {
    public static final SFViewUtils INSTANCE = new SFViewUtils();
    private static final Set<String> sfRecentCacheItemSupportFamily = SetsKt.setOf((Object[]) new String[]{ViewHolderFactory.TYPE_SMART_ICON_SCROLL_4XN_V2, ViewHolderFactory.TYPE_SMART_ICON_SCROLL_4XN, ViewHolderFactory.TYPE_SMART_ICON_INPUT_4XN, ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN, ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID});
    public static final int $stable = 8;

    private SFViewUtils() {
    }

    public final boolean isSFCacheItemConfig(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!isSFVerticalDataFetchingConfig(view)) {
            return false;
        }
        Object externalConfig = view.getExternalConfig();
        Intrinsics.checkNotNull(externalConfig, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        return StringsKt.equals(SFConstants.SF_CACHE_ITEM, (String) ((Map) externalConfig).get("method"), true);
    }

    public final boolean isSFCacheManagerConfig(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getExternalConfig() == null || !(view.getExternalConfig() instanceof Map)) {
            return false;
        }
        Object externalConfig = view.getExternalConfig();
        Intrinsics.checkNotNull(externalConfig, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        if (!StringsKt.equals(SFAsyncDataSourceManager.SF_CACHE_MANAGER, (String) ((Map) externalConfig).get(SFConstants.EXTERNAL_DATA_SOURCE_TYPE), true)) {
            return false;
        }
        Object externalConfig2 = view.getExternalConfig();
        Intrinsics.checkNotNull(externalConfig2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        return StringsKt.equals("items", (String) ((Map) externalConfig2).get(SFConstants.DESTINATION_FIELD), true);
    }

    public final boolean isSFRecentCacheItemSupportedFamily(String type) {
        if (type == null || type.length() == 0) {
            return false;
        }
        return sfRecentCacheItemSupportFamily.contains(type);
    }

    public final boolean isSFVerticalDataFetchingConfig(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getExternalConfig() == null || !(view.getExternalConfig() instanceof Map)) {
            return false;
        }
        Object externalConfig = view.getExternalConfig();
        Intrinsics.checkNotNull(externalConfig, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        if (!StringsKt.equals(SFAsyncDataSourceManager.CONFIG_VERTICAL_FETCHING, (String) ((Map) externalConfig).get(SFConstants.EXTERNAL_DATA_SOURCE_TYPE), true)) {
            return false;
        }
        Object externalConfig2 = view.getExternalConfig();
        Intrinsics.checkNotNull(externalConfig2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        return StringsKt.equals("items", (String) ((Map) externalConfig2).get(SFConstants.DESTINATION_FIELD), true);
    }

    public final boolean shouldIgnoreCacheResponse(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!view.isCacheResponse()) {
            return false;
        }
        SFJsonObject propertiesMap = view.getPropertiesMap();
        if (!TypeIntrinsics.isMutableMap(propertiesMap)) {
            propertiesMap = null;
        }
        if (propertiesMap == null || !propertiesMap.containsKey(SFConstants.IGNORE_CACHE_CONFIG)) {
            return false;
        }
        boolean object = SFUtils.INSTANCE.parseObject(propertiesMap.get(SFConstants.IGNORE_CACHE_CONFIG));
        LogUtils.e("SFViewUtils", "Cache rendering with ignore_cache_config: " + object);
        return object;
    }
}
