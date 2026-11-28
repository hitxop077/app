package net.one97.storefront.utils;

import android.view.Choreographer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00162\b\b\u0002\u0010\u001e\u001a\u00020\u0016J\b\u0010\u001f\u001a\u00020\u001cH\u0002J\u0006\u0010 \u001a\u00020\u001cJ\u0006\u0010!\u001a\u00020\u001cJ\u0006\u0010\"\u001a\u00020\u001cJ\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010#\u001a\u00020\u001cJ\u0006\u0010$\u001a\u00020\u0013J\u0006\u0010%\u001a\u00020\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lnet/one97/storefront/utils/SFMarqueeAnimator;", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "scrollListener", "Lnet/one97/storefront/utils/MarqueeScrollListener;", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;Lnet/one97/storefront/utils/MarqueeScrollListener;)V", "speedPxPerSec", "", "getSpeedPxPerSec", "()F", "choreographer", "Landroid/view/Choreographer;", "kotlin.jvm.PlatformType", "Landroid/view/Choreographer;", "frameCallback", "Landroid/view/Choreographer$FrameCallback;", "isPaused", "", "isRunning", "maxLoops", "", "currentLoops", "lastFrameTimeNanos", "", "scrollAccumulator", "startAnimation", "", "maxLoopCount", "startFromLoop", "startScrollLoop", "notifyLoopCompleted", "pause", "resume", "stopAnimation", "isAnimating", AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET, "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFMarqueeAnimator {
    private static final float SCROLL_SPEED_DP_PER_SEC = 30.0f;
    private static final String TAG = "SFMarqueeAnimator";
    private final Choreographer choreographer;
    private int currentLoops;
    private Choreographer.FrameCallback frameCallback;
    private volatile boolean isPaused;
    private volatile boolean isRunning;
    private long lastFrameTimeNanos;
    private int maxLoops;
    private final RecyclerView recyclerView;
    private float scrollAccumulator;
    private final MarqueeScrollListener scrollListener;
    private final float speedPxPerSec;
    public static final int $stable = 8;

    public SFMarqueeAnimator(RecyclerView recyclerView, MarqueeScrollListener marqueeScrollListener) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.recyclerView = recyclerView;
        this.scrollListener = marqueeScrollListener;
        this.speedPxPerSec = recyclerView.getResources().getDisplayMetrics().density * SCROLL_SPEED_DP_PER_SEC;
        this.choreographer = Choreographer.getInstance();
        this.maxLoops = IntCompanionObject.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyLoopCompleted$lambda$3(SFMarqueeAnimator sFMarqueeAnimator) {
        MarqueeScrollListener marqueeScrollListener = sFMarqueeAnimator.scrollListener;
        if (marqueeScrollListener != null) {
            marqueeScrollListener.onAnimationStopped(sFMarqueeAnimator.currentLoops);
        }
    }

    public static /* synthetic */ void startAnimation$default(SFMarqueeAnimator sFMarqueeAnimator, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        sFMarqueeAnimator.startAnimation(i10, i11);
    }

    private final void startScrollLoop() {
        Choreographer.FrameCallback frameCallback = new Choreographer.FrameCallback() { // from class: net.one97.storefront.utils.DrXCNOo9
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                SFMarqueeAnimator.startScrollLoop$lambda$2(this.njNibPNp, j10);
            }
        };
        this.frameCallback = frameCallback;
        this.choreographer.postFrameCallback(frameCallback);
        MarqueeScrollListener marqueeScrollListener = this.scrollListener;
        if (marqueeScrollListener != null) {
            marqueeScrollListener.onScrollPositionChanged(0, this.recyclerView.getWidth());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startScrollLoop$lambda$2(SFMarqueeAnimator sFMarqueeAnimator, long j10) {
        Choreographer.FrameCallback frameCallback;
        Choreographer.FrameCallback frameCallback2;
        if (!sFMarqueeAnimator.isRunning || sFMarqueeAnimator.isPaused) {
            return;
        }
        long j11 = sFMarqueeAnimator.lastFrameTimeNanos;
        long j12 = j11 > 0 ? j10 - j11 : 0L;
        sFMarqueeAnimator.lastFrameTimeNanos = j10;
        if (j12 > 0) {
            sFMarqueeAnimator.scrollAccumulator += sFMarqueeAnimator.speedPxPerSec * (j12 / 1.0E9f);
        } else {
            sFMarqueeAnimator.scrollAccumulator += 1.0f;
        }
        float f10 = sFMarqueeAnimator.scrollAccumulator;
        int i10 = (int) f10;
        if (i10 <= 0) {
            if (!sFMarqueeAnimator.isRunning || sFMarqueeAnimator.isPaused || (frameCallback2 = sFMarqueeAnimator.frameCallback) == null) {
                return;
            }
            sFMarqueeAnimator.choreographer.postFrameCallback(frameCallback2);
            return;
        }
        sFMarqueeAnimator.scrollAccumulator = f10 - i10;
        sFMarqueeAnimator.recyclerView.scrollBy(i10, 0);
        MarqueeScrollListener marqueeScrollListener = sFMarqueeAnimator.scrollListener;
        if (marqueeScrollListener != null) {
            marqueeScrollListener.onScrollPositionChanged(0, sFMarqueeAnimator.recyclerView.getWidth());
        }
        if (!sFMarqueeAnimator.isRunning || sFMarqueeAnimator.isPaused || (frameCallback = sFMarqueeAnimator.frameCallback) == null) {
            return;
        }
        sFMarqueeAnimator.choreographer.postFrameCallback(frameCallback);
    }

    public final float getSpeedPxPerSec() {
        return this.speedPxPerSec;
    }

    public final boolean isAnimating() {
        return this.isRunning && !this.isPaused;
    }

    /* JADX INFO: renamed from: isPaused, reason: from getter */
    public final boolean getIsPaused() {
        return this.isPaused;
    }

    public final void notifyLoopCompleted() {
        if (this.isRunning) {
            int i10 = this.currentLoops + 1;
            this.currentLoops = i10;
            MarqueeScrollListener marqueeScrollListener = this.scrollListener;
            if (marqueeScrollListener != null) {
                marqueeScrollListener.onLoopCompleted(i10);
            }
            if (this.currentLoops >= this.maxLoops) {
                stopAnimation();
                this.recyclerView.post(new Runnable() { // from class: net.one97.storefront.utils.B7egvu
                    @Override // java.lang.Runnable
                    public final void run() {
                        SFMarqueeAnimator.notifyLoopCompleted$lambda$3(this.njNibPNp);
                    }
                });
            }
        }
    }

    public final void pause() {
        if (this.isPaused || !this.isRunning) {
            return;
        }
        this.isPaused = true;
        this.lastFrameTimeNanos = 0L;
        Choreographer.FrameCallback frameCallback = this.frameCallback;
        if (frameCallback != null) {
            this.choreographer.removeFrameCallback(frameCallback);
        }
    }

    public final void reset() {
        stopAnimation();
        this.currentLoops = 0;
        RecyclerView.VI3TfJlk layoutManager = this.recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(0, 0);
        }
    }

    public final void resume() {
        if (this.isPaused && this.isRunning) {
            this.isPaused = false;
            this.lastFrameTimeNanos = 0L;
            Choreographer.FrameCallback frameCallback = this.frameCallback;
            if (frameCallback != null) {
                this.choreographer.postFrameCallback(frameCallback);
            }
        }
    }

    public final void startAnimation(int maxLoopCount, int startFromLoop) {
        stopAnimation();
        if (maxLoopCount <= 0) {
            maxLoopCount = IntCompanionObject.MAX_VALUE;
        }
        this.maxLoops = maxLoopCount;
        this.currentLoops = startFromLoop;
        this.scrollAccumulator = 0.0f;
        this.lastFrameTimeNanos = 0L;
        this.isPaused = false;
        this.isRunning = true;
        RecyclerView.VI3TfJlk layoutManager = this.recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(0, 0);
        }
        startScrollLoop();
    }

    public final void stopAnimation() {
        this.isRunning = false;
        this.isPaused = false;
        this.lastFrameTimeNanos = 0L;
        this.scrollAccumulator = 0.0f;
        Choreographer.FrameCallback frameCallback = this.frameCallback;
        if (frameCallback != null) {
            this.choreographer.removeFrameCallback(frameCallback);
        }
        this.frameCallback = null;
    }

    public /* synthetic */ SFMarqueeAnimator(RecyclerView recyclerView, MarqueeScrollListener marqueeScrollListener, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(recyclerView, (i10 & 2) != 0 ? null : marqueeScrollListener);
    }
}
