package com.paytm.sprint.sdk.platform;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005J\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/paytm/sprint/sdk/platform/PlatformContextHolder;", "", "<init>", "()V", "context", "Lcom/paytm/sprint/sdk/platform/PlatformContext;", "setContext", "", "getContext", "isInitialized", "", "clear", "requireContext", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlatformContextHolder {
    private static PlatformContext context;
    public static final PlatformContextHolder INSTANCE = new PlatformContextHolder();
    public static final int $stable = 8;

    private PlatformContextHolder() {
    }

    public final void clear() {
        context = null;
    }

    public final PlatformContext getContext() {
        return context;
    }

    public final boolean isInitialized() {
        return context != null;
    }

    public final PlatformContext requireContext() {
        PlatformContext platformContext = context;
        if (platformContext != null) {
            return platformContext;
        }
        throw new IllegalStateException("PlatformContext not initialized. Call SprintSDK.init(context, config) first.");
    }

    public final void setContext(PlatformContext context2) {
        Intrinsics.checkNotNullParameter(context2, "context");
        context = context2;
    }
}
