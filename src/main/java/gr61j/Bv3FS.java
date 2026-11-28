package gr61j;

import android.view.FrameMetrics;
import android.view.View;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS extends Lx1jI {
    public final N1vNRFSd jAM6dcNA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bv3FS(XbU7b jankStats, View view, Window window) {
        super(jankStats, view, window);
        Intrinsics.checkNotNullParameter(jankStats, "jankStats");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(window, "window");
        this.jAM6dcNA = new N1vNRFSd(0L, 0L, 0L, 0L, 0L, false, oZ7qYn());
    }

    @Override // gr61j.JQAVH
    /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd q1ORKN(long j10, long j11, FrameMetrics frameMetrics) {
        Intrinsics.checkNotNullParameter(frameMetrics, "frameMetrics");
        long metric = frameMetrics.getMetric(0) + frameMetrics.getMetric(1) + frameMetrics.getMetric(2) + frameMetrics.getMetric(3) + frameMetrics.getMetric(4) + frameMetrics.getMetric(5);
        rJCQt16(j10 + metric);
        U080F u080fEszJ2B0a = dUI84().eszJ2B0a();
        if (u080fEszJ2B0a != null) {
            u080fEszJ2B0a.eLbhX59K(j10, yxejkub(), oZ7qYn());
        }
        boolean z10 = metric > j11;
        long metric2 = frameMetrics.getMetric(8);
        this.jAM6dcNA.rjljd6i(j10, metric, (metric2 - frameMetrics.getMetric(12)) + frameMetrics.getMetric(7), metric2, metric2 - frameMetrics.getMetric(13), z10);
        return this.jAM6dcNA;
    }

    @Override // gr61j.JQAVH
    public long qLLw0g(FrameMetrics metrics) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        return metrics.getMetric(13);
    }
}
