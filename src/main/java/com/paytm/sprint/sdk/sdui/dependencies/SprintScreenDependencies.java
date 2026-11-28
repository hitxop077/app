package com.paytm.sprint.sdk.sdui.dependencies;

import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.sprint.sdk.SprintSDK;
import com.paytm.sprint.sdk.cache.CacheDataManager;
import com.paytm.sprint.sdk.cache.ComponentCache;
import com.paytm.sprint.sdk.debug.SprintDebugMode;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytm.sprint.sdk.network.SprintResponseInterceptor;
import com.paytm.sprint.sdk.sdui.engine.DefaultLayoutParser;
import com.paytm.sprint.sdk.sdui.network.HttpClientProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0001.BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003JU\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0001J\u0013\u0010(\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020-HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001dR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/dependencies/SprintScreenDependencies;", "", "config", "Lcom/paytm/sprint/sdk/SprintConfig;", "cacheService", "Lcom/paytm/sprint/sdk/sdui/dependencies/CacheService;", "componentCache", "Lcom/paytm/sprint/sdk/sdui/dependencies/ComponentCacheService;", "httpClient", "Lcom/paytm/sprint/sdk/sdui/dependencies/HttpClient;", "layoutParser", "Lcom/paytm/sprint/sdk/sdui/dependencies/LayoutParser;", "isDebugMode", "", "responseInterceptors", "", "Lcom/paytm/sprint/sdk/network/SprintResponseInterceptor;", "<init>", "(Lcom/paytm/sprint/sdk/SprintConfig;Lcom/paytm/sprint/sdk/sdui/dependencies/CacheService;Lcom/paytm/sprint/sdk/sdui/dependencies/ComponentCacheService;Lcom/paytm/sprint/sdk/sdui/dependencies/HttpClient;Lcom/paytm/sprint/sdk/sdui/dependencies/LayoutParser;ZLjava/util/List;)V", "getConfig", "()Lcom/paytm/sprint/sdk/SprintConfig;", "getCacheService", "()Lcom/paytm/sprint/sdk/sdui/dependencies/CacheService;", "getComponentCache", "()Lcom/paytm/sprint/sdk/sdui/dependencies/ComponentCacheService;", "getHttpClient", "()Lcom/paytm/sprint/sdk/sdui/dependencies/HttpClient;", "getLayoutParser", "()Lcom/paytm/sprint/sdk/sdui/dependencies/LayoutParser;", "()Z", "getResponseInterceptors", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SprintScreenDependencies {
    private final CacheService cacheService;
    private final ComponentCacheService componentCache;
    private final SprintConfig config;
    private final HttpClient httpClient;
    private final boolean isDebugMode;
    private final LayoutParser layoutParser;
    private final List<SprintResponseInterceptor> responseInterceptors;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/dependencies/SprintScreenDependencies$Companion;", "", "<init>", "()V", "default", "Lcom/paytm/sprint/sdk/sdui/dependencies/SprintScreenDependencies;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: default, reason: not valid java name */
        public final SprintScreenDependencies m357default() {
            SprintConfig config = SprintSDK.INSTANCE.getConfig();
            if (config == null) {
                config = SprintConfig.INSTANCE.m349default();
            }
            return new SprintScreenDependencies(config, CacheDataManager.INSTANCE, ComponentCache.INSTANCE, HttpClientProvider.INSTANCE, DefaultLayoutParser.INSTANCE, SprintDebugMode.INSTANCE.isEnabled(), null, 64, null);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SprintScreenDependencies(SprintConfig config, CacheService cacheService, ComponentCacheService componentCache, HttpClient httpClient, LayoutParser layoutParser, boolean z10, List<? extends SprintResponseInterceptor> responseInterceptors) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(cacheService, "cacheService");
        Intrinsics.checkNotNullParameter(componentCache, "componentCache");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(layoutParser, "layoutParser");
        Intrinsics.checkNotNullParameter(responseInterceptors, "responseInterceptors");
        this.config = config;
        this.cacheService = cacheService;
        this.componentCache = componentCache;
        this.httpClient = httpClient;
        this.layoutParser = layoutParser;
        this.isDebugMode = z10;
        this.responseInterceptors = responseInterceptors;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SprintScreenDependencies copy$default(SprintScreenDependencies sprintScreenDependencies, SprintConfig sprintConfig, CacheService cacheService, ComponentCacheService componentCacheService, HttpClient httpClient, LayoutParser layoutParser, boolean z10, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            sprintConfig = sprintScreenDependencies.config;
        }
        if ((i10 & 2) != 0) {
            cacheService = sprintScreenDependencies.cacheService;
        }
        if ((i10 & 4) != 0) {
            componentCacheService = sprintScreenDependencies.componentCache;
        }
        if ((i10 & 8) != 0) {
            httpClient = sprintScreenDependencies.httpClient;
        }
        if ((i10 & 16) != 0) {
            layoutParser = sprintScreenDependencies.layoutParser;
        }
        if ((i10 & 32) != 0) {
            z10 = sprintScreenDependencies.isDebugMode;
        }
        if ((i10 & 64) != 0) {
            list = sprintScreenDependencies.responseInterceptors;
        }
        boolean z11 = z10;
        List list2 = list;
        LayoutParser layoutParser2 = layoutParser;
        ComponentCacheService componentCacheService2 = componentCacheService;
        return sprintScreenDependencies.copy(sprintConfig, cacheService, componentCacheService2, httpClient, layoutParser2, z11, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SprintConfig getConfig() {
        return this.config;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CacheService getCacheService() {
        return this.cacheService;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ComponentCacheService getComponentCache() {
        return this.componentCache;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final HttpClient getHttpClient() {
        return this.httpClient;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LayoutParser getLayoutParser() {
        return this.layoutParser;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsDebugMode() {
        return this.isDebugMode;
    }

    public final List<SprintResponseInterceptor> component7() {
        return this.responseInterceptors;
    }

    public final SprintScreenDependencies copy(SprintConfig config, CacheService cacheService, ComponentCacheService componentCache, HttpClient httpClient, LayoutParser layoutParser, boolean isDebugMode, List<? extends SprintResponseInterceptor> responseInterceptors) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(cacheService, "cacheService");
        Intrinsics.checkNotNullParameter(componentCache, "componentCache");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(layoutParser, "layoutParser");
        Intrinsics.checkNotNullParameter(responseInterceptors, "responseInterceptors");
        return new SprintScreenDependencies(config, cacheService, componentCache, httpClient, layoutParser, isDebugMode, responseInterceptors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SprintScreenDependencies)) {
            return false;
        }
        SprintScreenDependencies sprintScreenDependencies = (SprintScreenDependencies) other;
        return Intrinsics.areEqual(this.config, sprintScreenDependencies.config) && Intrinsics.areEqual(this.cacheService, sprintScreenDependencies.cacheService) && Intrinsics.areEqual(this.componentCache, sprintScreenDependencies.componentCache) && Intrinsics.areEqual(this.httpClient, sprintScreenDependencies.httpClient) && Intrinsics.areEqual(this.layoutParser, sprintScreenDependencies.layoutParser) && this.isDebugMode == sprintScreenDependencies.isDebugMode && Intrinsics.areEqual(this.responseInterceptors, sprintScreenDependencies.responseInterceptors);
    }

    public final CacheService getCacheService() {
        return this.cacheService;
    }

    public final ComponentCacheService getComponentCache() {
        return this.componentCache;
    }

    public final SprintConfig getConfig() {
        return this.config;
    }

    public final HttpClient getHttpClient() {
        return this.httpClient;
    }

    public final LayoutParser getLayoutParser() {
        return this.layoutParser;
    }

    public final List<SprintResponseInterceptor> getResponseInterceptors() {
        return this.responseInterceptors;
    }

    public int hashCode() {
        return (((((((((((this.config.hashCode() * 31) + this.cacheService.hashCode()) * 31) + this.componentCache.hashCode()) * 31) + this.httpClient.hashCode()) * 31) + this.layoutParser.hashCode()) * 31) + Boolean.hashCode(this.isDebugMode)) * 31) + this.responseInterceptors.hashCode();
    }

    public final boolean isDebugMode() {
        return this.isDebugMode;
    }

    public String toString() {
        return "SprintScreenDependencies(config=" + this.config + ", cacheService=" + this.cacheService + ", componentCache=" + this.componentCache + ", httpClient=" + this.httpClient + ", layoutParser=" + this.layoutParser + ", isDebugMode=" + this.isDebugMode + ", responseInterceptors=" + this.responseInterceptors + ")";
    }

    public /* synthetic */ SprintScreenDependencies(SprintConfig sprintConfig, CacheService cacheService, ComponentCacheService componentCacheService, HttpClient httpClient, LayoutParser layoutParser, boolean z10, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(sprintConfig, (i10 & 2) != 0 ? CacheDataManager.INSTANCE : cacheService, (i10 & 4) != 0 ? ComponentCache.INSTANCE : componentCacheService, (i10 & 8) != 0 ? HttpClientProvider.INSTANCE : httpClient, (i10 & 16) != 0 ? DefaultLayoutParser.INSTANCE : layoutParser, (i10 & 32) != 0 ? SprintDebugMode.INSTANCE.isEnabled() : z10, (i10 & 64) != 0 ? CollectionsKt.emptyList() : list);
    }
}
