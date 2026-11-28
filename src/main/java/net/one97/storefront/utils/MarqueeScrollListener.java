package net.one97.storefront.utils;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H\u0016¨\u0006\u000b"}, d2 = {"Lnet/one97/storefront/utils/MarqueeScrollListener;", "", "onScrollPositionChanged", "", "scrollX", "", "viewportWidth", "onLoopCompleted", "currentLoop", "onAnimationStopped", "completedLoops", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MarqueeScrollListener {
    void onAnimationStopped(int completedLoops);

    void onLoopCompleted(int currentLoop);

    void onScrollPositionChanged(int scrollX, int viewportWidth);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onAnimationStopped(MarqueeScrollListener marqueeScrollListener, int i10) {
        }

        public static void onLoopCompleted(MarqueeScrollListener marqueeScrollListener, int i10) {
        }
    }
}
