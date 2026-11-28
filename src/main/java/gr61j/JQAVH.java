package gr61j;

import android.os.Handler;
import android.os.HandlerThread;
import android.view.FrameMetrics;
import android.view.View;
import android.view.Window;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class JQAVH extends GU39Hcg {
    public static final MY3jR mTWLV = new MY3jR(null);
    public static Handler rJCQt16;
    public long q1ORKN;
    public long qLLw0g;
    public long uTIfLNK0;
    public final LNd998w uYRSwDm;
    public final Window.OnFrameMetricsAvailableListener yxejkub;
    public final Window zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JQAVH(final XbU7b jankStats, View view, Window window) {
        super(jankStats, view);
        Intrinsics.checkNotNullParameter(jankStats, "jankStats");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(window, "window");
        this.zPJpxWz = window;
        this.uYRSwDm = new LNd998w(0L, 0L, 0L, false, oZ7qYn());
        this.yxejkub = new Window.OnFrameMetricsAvailableListener() { // from class: gr61j.HicDZW
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public final void onFrameMetricsAvailable(Window window2, FrameMetrics frameMetrics, int i10) {
                JQAVH.zPJpxWz(this.eszJ2B0a, jankStats, window2, frameMetrics, i10);
            }
        };
    }

    public static final void zPJpxWz(JQAVH this$0, XbU7b jankStats, Window window, FrameMetrics frameMetrics, int i10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(jankStats, "$jankStats");
        Intrinsics.checkNotNullExpressionValue(frameMetrics, "frameMetrics");
        long jMax = Math.max(this$0.uTIfLNK0(frameMetrics), this$0.uTIfLNK0);
        if (jMax < this$0.q1ORKN || jMax == this$0.qLLw0g) {
            return;
        }
        jankStats.aXYSYCVY(this$0.q1ORKN(jMax, (long) (this$0.qLLw0g(frameMetrics) * jankStats.eszJ2B0a()), frameMetrics));
        this$0.qLLw0g = jMax;
    }

    @Override // gr61j.VVpVRy
    public void eLbhX59K(boolean z10) {
        synchronized (this.zPJpxWz) {
            try {
                if (!z10) {
                    mTWLV(this.zPJpxWz, this.yxejkub);
                    this.q1ORKN = 0L;
                } else if (this.q1ORKN == 0) {
                    uYRSwDm(this.zPJpxWz).eszJ2B0a(this.yxejkub);
                    this.q1ORKN = System.nanoTime();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void mTWLV(Window window, Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener) {
        gr61j.MY3jR mY3jR = (gr61j.MY3jR) window.getDecorView().getTag(VI3TfJlk.metricsDelegator);
        if (mY3jR != null) {
            mY3jR.aXYSYCVY(onFrameMetricsAvailableListener, window);
        }
    }

    public LNd998w q1ORKN(long j10, long j11, FrameMetrics frameMetrics) {
        Intrinsics.checkNotNullParameter(frameMetrics, "frameMetrics");
        long metric = frameMetrics.getMetric(0) + frameMetrics.getMetric(1) + frameMetrics.getMetric(2) + frameMetrics.getMetric(3) + frameMetrics.getMetric(4) + frameMetrics.getMetric(5);
        this.uTIfLNK0 = j10 + metric;
        U080F u080fEszJ2B0a = dUI84().eszJ2B0a();
        if (u080fEszJ2B0a != null) {
            u080fEszJ2B0a.eLbhX59K(j10, this.uTIfLNK0, oZ7qYn());
        }
        this.uYRSwDm.oZ7qYn(j10, metric, frameMetrics.getMetric(8), metric > j11);
        return this.uYRSwDm;
    }

    public long qLLw0g(FrameMetrics metrics) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        return ivfTYNl((View) zDWsfFRp().get());
    }

    public final void rJCQt16(long j10) {
        this.uTIfLNK0 = j10;
    }

    public long uTIfLNK0(FrameMetrics frameMetrics) {
        Intrinsics.checkNotNullParameter(frameMetrics, "frameMetrics");
        return osx7Pl0E();
    }

    public final gr61j.MY3jR uYRSwDm(Window window) {
        View decorView = window.getDecorView();
        int i10 = VI3TfJlk.metricsDelegator;
        gr61j.MY3jR mY3jR = (gr61j.MY3jR) decorView.getTag(i10);
        if (mY3jR != null) {
            return mY3jR;
        }
        gr61j.MY3jR mY3jR2 = new gr61j.MY3jR(new ArrayList());
        if (rJCQt16 == null) {
            HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
            handlerThread.start();
            rJCQt16 = new Handler(handlerThread.getLooper());
        }
        window.addOnFrameMetricsAvailableListener(mY3jR2, rJCQt16);
        window.getDecorView().setTag(i10, mY3jR2);
        return mY3jR2;
    }

    public final long yxejkub() {
        return this.uTIfLNK0;
    }
}
