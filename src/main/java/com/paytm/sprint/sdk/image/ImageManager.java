package com.paytm.sprint.sdk.image;

import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\u0005J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/paytm/sprint/sdk/image/ImageManager;", "", "<init>", "()V", "delegate", "Lcom/paytm/sprint/sdk/image/SprintImageDelegate;", "config", "Lcom/paytm/sprint/sdk/SprintConfig;", "isInitialized", "", "initialize", "", AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET, "hasCustomDelegate", "getDelegate", "log", "message", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImageManager {
    private static SprintConfig config;
    private static boolean isInitialized;
    public static final ImageManager INSTANCE = new ImageManager();
    private static SprintImageDelegate delegate = DefaultSprintImageDelegate_androidKt.defaultSprintImageDelegate();
    public static final int $stable = 8;

    private ImageManager() {
    }

    private final void log(String message) {
        SprintLogger.INSTANCE.d("SprintImage", message);
    }

    public final SprintImageDelegate getDelegate() {
        return delegate;
    }

    public final boolean hasCustomDelegate() {
        SprintConfig sprintConfig = config;
        return sprintConfig != null && sprintConfig.hasCustomImageDelegate();
    }

    public final void initialize(SprintConfig config2) {
        Intrinsics.checkNotNullParameter(config2, "config");
        config = config2;
        delegate = config2.getImageDelegate();
        isInitialized = true;
        log("ImageManager initialized with delegate: " + (config2.hasCustomImageDelegate() ? "custom" : "default"));
    }

    public final boolean isInitialized() {
        return isInitialized;
    }

    public final void reset() {
        delegate = DefaultSprintImageDelegate_androidKt.defaultSprintImageDelegate();
        config = null;
        isInitialized = false;
    }
}
