package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.cache.CacheDataManager;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.delegates.CustomActionRegistry;
import com.paytm.sprint.sdk.delegates.DataProviderRegistry;
import com.paytm.sprint.sdk.delegates.SprintCustomActionables;
import com.paytm.sprint.sdk.delegates.SprintDataProvider;
import com.paytm.sprint.sdk.gtm.SprintGTMDelegate;
import com.paytm.sprint.sdk.image.ImageManager;
import com.paytm.sprint.sdk.network.NetworkManager;
import com.paytm.sprint.sdk.platform.PlatformContext;
import com.paytm.sprint.sdk.platform.PlatformContextHolder;
import com.paytm.sprint.sdk.platform.PlatformContext_androidKt;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import com.paytm.sprint.sdk.sdui.engine.LayoutComponent;
import com.paytm.sprint.sdk.sdui.engine.LayoutParser;
import com.paytm.sprint.sdk.template.BundleConfig;
import com.paytm.sprint.sdk.template.TemplateBundleRegistry;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\u0010\u001a\u00020\u000bJ\u0006\u0010\u0011\u001a\u00020\u000bJ\b\u0010\u0012\u001a\u0004\u0018\u00010\tJ\u0006\u0010\u0013\u001a\u00020\u000bJ\u000e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\rJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u0007J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0007J\u0016\u0010!\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u0007J\u0016\u0010#\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%J\u0016\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0007J\u0016\u0010)\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u000bJ\u0016\u0010*\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/paytm/sprint/sdk/SprintSDK;", "", "<init>", "()V", "VERSION", "", "COMMIT_SHA", "", "config", "Lcom/paytm/sprint/sdk/SprintConfig;", "initialized", "", "init", "", "context", "Lcom/paytm/sprint/sdk/platform/PlatformContext;", "isInitialized", "hasPlatformContext", "getConfig", "hasCustomNetworkDelegate", "registerCustomActionable", "actionable", "Lcom/paytm/sprint/sdk/delegates/SprintCustomActionables;", "registerDataProvider", "provider", "Lcom/paytm/sprint/sdk/delegates/SprintDataProvider;", AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET, "parseLayout", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "layoutJson", "createBindsValue", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "dataJson", "handleDeeplink", "deeplinkUrl", "openSprint", "model", "Lcom/paytm/sprint/sdk/SprintModel;", "getGTMString", "key", "defaultValue", "getGTMBoolean", "getGTMInt", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintSDK {
    public static final String COMMIT_SHA = "";
    public static final int VERSION = 2;
    private static SprintConfig config;
    private static boolean initialized;
    public static final SprintSDK INSTANCE = new SprintSDK();
    public static final int $stable = 8;

    private SprintSDK() {
    }

    public final BindsValue createBindsValue(String dataJson) {
        Intrinsics.checkNotNullParameter(dataJson, "dataJson");
        BindsValue bindsValue = new BindsValue(null, null, null, null, null, null, 63, null);
        BindsValue.setJsonData$default(bindsValue, dataJson, false, false, 6, (Object) null);
        return bindsValue;
    }

    public final SprintConfig getConfig() {
        return config;
    }

    public final boolean getGTMBoolean(String key, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            SprintConfig config2 = getConfig();
            SprintGTMDelegate gtmDelegate = config2 != null ? config2.getGtmDelegate() : null;
            if (gtmDelegate != null) {
                return gtmDelegate.getBoolean(key, defaultValue);
            }
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.DEBUG;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "SprintSDK", "GTM delegate not configured, returning default value for key: " + key);
                return defaultValue;
            }
            return defaultValue;
        } catch (Exception e10) {
            SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
            SprintLogger.Level level2 = SprintLogger.Level.ERROR;
            if (sprintLogger2.isEnabled(level2)) {
                sprintLogger2.log(level2, "SprintSDK", "Error fetching GTM boolean for key '" + key + "': " + e10.getMessage());
            }
        }
    }

    public final int getGTMInt(String key, int defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            SprintConfig config2 = getConfig();
            SprintGTMDelegate gtmDelegate = config2 != null ? config2.getGtmDelegate() : null;
            if (gtmDelegate != null) {
                return gtmDelegate.getInt(key, defaultValue);
            }
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.DEBUG;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "SprintSDK", "GTM delegate not configured, returning default value for key: " + key);
                return defaultValue;
            }
            return defaultValue;
        } catch (Exception e10) {
            SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
            SprintLogger.Level level2 = SprintLogger.Level.ERROR;
            if (sprintLogger2.isEnabled(level2)) {
                sprintLogger2.log(level2, "SprintSDK", "Error fetching GTM int for key '" + key + "': " + e10.getMessage());
            }
        }
    }

    public final String getGTMString(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        try {
            SprintConfig config2 = getConfig();
            SprintGTMDelegate gtmDelegate = config2 != null ? config2.getGtmDelegate() : null;
            if (gtmDelegate != null) {
                return gtmDelegate.getString(key, defaultValue);
            }
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.DEBUG;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "SprintSDK", "GTM delegate not configured, returning default value for key: " + key);
                return defaultValue;
            }
            return defaultValue;
        } catch (Exception e10) {
            SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
            SprintLogger.Level level2 = SprintLogger.Level.ERROR;
            if (sprintLogger2.isEnabled(level2)) {
                sprintLogger2.log(level2, "SprintSDK", "Error fetching GTM string for key '" + key + "': " + e10.getMessage());
            }
        }
    }

    public final boolean handleDeeplink(PlatformContext context, String deeplinkUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        return SprintDeeplinkHandlerKt.handleDeeplink(context, deeplinkUrl);
    }

    public final boolean hasCustomNetworkDelegate() {
        SprintConfig sprintConfig = config;
        return sprintConfig != null && sprintConfig.hasCustomNetworkDelegate();
    }

    public final boolean hasPlatformContext() {
        return PlatformContextHolder.INSTANCE.isInitialized();
    }

    public final void init(PlatformContext context, SprintConfig config2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config2, "config");
        PlatformContextHolder.INSTANCE.setContext(context);
        PlatformContext_androidKt.initializePlatformComponents(context);
        config = config2;
        NetworkManager.INSTANCE.initialize(config2);
        ImageManager.INSTANCE.initialize(config2);
        CacheDataManager.INSTANCE.initialize(config2);
        Iterator<T> it2 = config2.getCustomActionables().iterator();
        while (it2.hasNext()) {
            CustomActionRegistry.INSTANCE.register((SprintCustomActionables) it2.next());
        }
        Iterator<T> it3 = config2.getDataProviders().iterator();
        while (it3.hasNext()) {
            DataProviderRegistry.INSTANCE.register((SprintDataProvider) it3.next());
        }
        for (Map.Entry<String, BundleConfig> entry : config2.getBundles().entrySet()) {
            TemplateBundleRegistry.INSTANCE.declare$sprint_sdk_release(entry.getKey(), entry.getValue());
        }
        initialized = true;
        SprintLogger sprintLogger = SprintLogger.INSTANCE;
        sprintLogger.init(config2.getEnableLogging());
        SprintLogger.Level level = SprintLogger.Level.INFO;
        if (sprintLogger.isEnabled(level)) {
            sprintLogger.log(level, "SprintSDK", "Initialized v2");
        }
        if (sprintLogger.isEnabled(level)) {
            sprintLogger.log(level, "SprintSDK", "Config: " + config2);
        }
    }

    public final boolean isInitialized() {
        return initialized;
    }

    public final boolean openSprint(PlatformContext context, SprintModel model) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        try {
            SprintDeeplinkHandlerKt.presentModel(context, model);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final LayoutComponent parseLayout(String layoutJson) {
        Intrinsics.checkNotNullParameter(layoutJson, "layoutJson");
        return LayoutParser.INSTANCE.createLayoutComponent(layoutJson);
    }

    public final void registerCustomActionable(SprintCustomActionables actionable) {
        Intrinsics.checkNotNullParameter(actionable, "actionable");
        CustomActionRegistry.INSTANCE.register(actionable);
    }

    public final void registerDataProvider(SprintDataProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        DataProviderRegistry.INSTANCE.register(provider);
    }

    public final void reset() {
        config = null;
        initialized = false;
        NetworkManager.INSTANCE.reset();
        ImageManager.INSTANCE.reset();
        CacheDataManager.INSTANCE.reset();
        PlatformContextHolder.INSTANCE.clear();
        CustomActionRegistry.INSTANCE.clear();
        DataProviderRegistry.INSTANCE.clear();
    }
}
