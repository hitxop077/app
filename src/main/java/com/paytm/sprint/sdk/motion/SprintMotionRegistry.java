package com.paytm.sprint.sdk.motion;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\tJ\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000e\u001a\u00020\tJ\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/paytm/sprint/sdk/motion/SprintMotionRegistry;", "", "<init>", "()V", "riveDelegate", "Lcom/paytm/sprint/sdk/motion/SprintRiveDelegate;", "lottieDelegate", "Lcom/paytm/sprint/sdk/motion/SprintLottieDelegate;", "installRive", "", "delegate", "uninstallRive", "currentRive", "installLottie", "uninstallLottie", "currentLottie", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintMotionRegistry {
    private static SprintLottieDelegate lottieDelegate;
    private static SprintRiveDelegate riveDelegate;
    public static final SprintMotionRegistry INSTANCE = new SprintMotionRegistry();
    public static final int $stable = 8;

    private SprintMotionRegistry() {
    }

    public final SprintLottieDelegate currentLottie() {
        return lottieDelegate;
    }

    public final SprintRiveDelegate currentRive() {
        return riveDelegate;
    }

    public final void installLottie(SprintLottieDelegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        lottieDelegate = delegate;
    }

    public final void installRive(SprintRiveDelegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        riveDelegate = delegate;
    }

    public final void uninstallLottie() {
        lottieDelegate = null;
    }

    public final void uninstallRive() {
        riveDelegate = null;
    }
}
