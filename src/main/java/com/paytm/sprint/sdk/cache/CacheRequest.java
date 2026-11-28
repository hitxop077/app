package com.paytm.sprint.sdk.cache;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytm.sprint.sdk.sdui.actions.DataConfig;
import com.paytm.sprint.sdk.sdui.actions.LayoutConfig;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006HÆ\u0003J5\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/paytm/sprint/sdk/cache/CacheRequest;", "", "url", "", Item.KEY_TAG, "metadata", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getUrl", "()Ljava/lang/String;", "getTag", "getMetadata", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CacheRequest {
    private final Map<String, Object> metadata;
    private final String tag;
    private final String url;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\fJ\u0018\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f¨\u0006\u000e"}, d2 = {"Lcom/paytm/sprint/sdk/cache/CacheRequest$Companion;", "", "<init>", "()V", "fromLayoutConfig", "Lcom/paytm/sprint/sdk/cache/CacheRequest;", "config", "Lcom/paytm/sprint/sdk/sdui/actions/LayoutConfig;", "fromDataConfig", "Lcom/paytm/sprint/sdk/sdui/actions/DataConfig;", "fromDataConfigWithTheme", OAuthDataProviderImpl.IS_DARK_MODE, "", "fromLayoutConfigWithTheme", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ CacheRequest fromDataConfigWithTheme$default(Companion companion, DataConfig dataConfig, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return companion.fromDataConfigWithTheme(dataConfig, z10);
        }

        public static /* synthetic */ CacheRequest fromLayoutConfigWithTheme$default(Companion companion, LayoutConfig layoutConfig, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return companion.fromLayoutConfigWithTheme(layoutConfig, z10);
        }

        public final CacheRequest fromDataConfig(DataConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            return new CacheRequest(config.getDataUrl(), config.getDataCacheTag(), config.getMetaCommands());
        }

        public final CacheRequest fromDataConfigWithTheme(DataConfig config, boolean isDarkMode) {
            Intrinsics.checkNotNullParameter(config, "config");
            String dataCacheTag = config.getDataCacheTag();
            if (dataCacheTag == null || StringsKt.isBlank(dataCacheTag)) {
                dataCacheTag = null;
            }
            if (dataCacheTag == null) {
                dataCacheTag = config.getDataUrl();
            }
            String str = isDarkMode ? "_dark" : "_light";
            return new CacheRequest(config.getDataUrl(), dataCacheTag + str, config.getMetaCommands());
        }

        public final CacheRequest fromLayoutConfig(LayoutConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            return new CacheRequest(config.getLayoutUrl(), config.getLayoutCacheTag(), config.getMetaCommands());
        }

        public final CacheRequest fromLayoutConfigWithTheme(LayoutConfig config, boolean isDarkMode) {
            Intrinsics.checkNotNullParameter(config, "config");
            String layoutCacheTag = config.getLayoutCacheTag();
            if (layoutCacheTag == null || StringsKt.isBlank(layoutCacheTag)) {
                layoutCacheTag = null;
            }
            if (layoutCacheTag == null) {
                layoutCacheTag = config.getLayoutUrl();
            }
            String str = isDarkMode ? "_dark" : "_light";
            return new CacheRequest(config.getLayoutUrl(), layoutCacheTag + str, config.getMetaCommands());
        }

        private Companion() {
        }
    }

    public CacheRequest(String url, String str, Map<String, ? extends Object> metadata) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.url = url;
        this.tag = str;
        this.metadata = metadata;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CacheRequest copy$default(CacheRequest cacheRequest, String str, String str2, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cacheRequest.url;
        }
        if ((i10 & 2) != 0) {
            str2 = cacheRequest.tag;
        }
        if ((i10 & 4) != 0) {
            map = cacheRequest.metadata;
        }
        return cacheRequest.copy(str, str2, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    public final Map<String, Object> component3() {
        return this.metadata;
    }

    public final CacheRequest copy(String url, String tag, Map<String, ? extends Object> metadata) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new CacheRequest(url, tag, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CacheRequest)) {
            return false;
        }
        CacheRequest cacheRequest = (CacheRequest) other;
        return Intrinsics.areEqual(this.url, cacheRequest.url) && Intrinsics.areEqual(this.tag, cacheRequest.tag) && Intrinsics.areEqual(this.metadata, cacheRequest.metadata);
    }

    public final Map<String, Object> getMetadata() {
        return this.metadata;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = this.url.hashCode() * 31;
        String str = this.tag;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.metadata.hashCode();
    }

    public String toString() {
        return "CacheRequest(url=" + this.url + ", tag=" + this.tag + ", metadata=" + this.metadata + ")";
    }

    public /* synthetic */ CacheRequest(String str, String str2, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? MapsKt.emptyMap() : map);
    }
}
