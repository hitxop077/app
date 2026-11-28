package pjtlds;

import androidx.work.I1KGSb0S;
import androidx.work.impl.FsJiNjAN;
import androidx.work.impl.RkdvoZ;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w {
    public final FsJiNjAN aXYSYCVY;
    public final long eLbhX59K;
    public final I1KGSb0S eszJ2B0a;
    public final Map ivfTYNl;
    public final Object zDWsfFRp;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LNd998w(I1KGSb0S runnableScheduler, FsJiNjAN launcher) {
        this(runnableScheduler, launcher, 0L, 4, null);
        Intrinsics.checkNotNullParameter(runnableScheduler, "runnableScheduler");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
    }

    public static final void zDWsfFRp(LNd998w lNd998w, RkdvoZ rkdvoZ) {
        lNd998w.aXYSYCVY.zDWsfFRp(rkdvoZ, 3);
    }

    public final void aXYSYCVY(RkdvoZ token) {
        Runnable runnable;
        Intrinsics.checkNotNullParameter(token, "token");
        synchronized (this.zDWsfFRp) {
            runnable = (Runnable) this.ivfTYNl.remove(token);
        }
        if (runnable != null) {
            this.eszJ2B0a.eszJ2B0a(runnable);
        }
    }

    public final void eLbhX59K(final RkdvoZ token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Runnable runnable = new Runnable() { // from class: pjtlds.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                LNd998w.zDWsfFRp(this.njNibPNp, token);
            }
        };
        synchronized (this.zDWsfFRp) {
        }
        this.eszJ2B0a.aXYSYCVY(this.eLbhX59K, runnable);
    }

    public LNd998w(I1KGSb0S runnableScheduler, FsJiNjAN launcher, long j10) {
        Intrinsics.checkNotNullParameter(runnableScheduler, "runnableScheduler");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        this.eszJ2B0a = runnableScheduler;
        this.aXYSYCVY = launcher;
        this.eLbhX59K = j10;
        this.zDWsfFRp = new Object();
        this.ivfTYNl = new LinkedHashMap();
    }

    public /* synthetic */ LNd998w(I1KGSb0S i1KGSb0S, FsJiNjAN fsJiNjAN, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i1KGSb0S, fsJiNjAN, (i10 & 4) != 0 ? TimeUnit.MINUTES.toMillis(90L) : j10);
    }
}
